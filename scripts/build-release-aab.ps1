<#
.SYNOPSIS
    بناء نسخة المتجر الموقّعة (Release AAB) لتطبيق قوام مع تفعيل R8.
.DESCRIPTION
    يطلب مسار مفتاح التوقيع وكلمات السر وقت التشغيل فقط دون حفظها في أي ملف.
#>

$ErrorActionPreference = "Stop"

$projectRoot = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
$defaultKeystore = Join-Path $env:USERPROFILE "qawam-keystore\qawam-release.jks"

Write-Host "=== بناء نسخة متجر Google Play الموقّعة (AAB) ===" -ForegroundColor Cyan

$keystorePath = Read-Host "مسار ملف المفتاح Keystore (اضغط Enter للافتراضي: $defaultKeystore)"
if ([string]::IsNullOrWhiteSpace($keystorePath)) { $keystorePath = $defaultKeystore }

if (-not (Test-Path $keystorePath)) {
    Write-Error "ملف المفتاح غير موجود: $keystorePath — شغّل scripts\create-keystore.ps1 أولًا."
    exit 1
}

if ($keystorePath.StartsWith($projectRoot, [System.StringComparison]::OrdinalIgnoreCase)) {
    Write-Error "تحذير أمان: يجب حفظ ملف المفتاح خارج مجلد المشروع."
    exit 1
}

$keyAlias = Read-Host "الاسم المستعار للمفتاح Alias (اضغط Enter للافتراضي: qawam-release)"
if ([string]::IsNullOrWhiteSpace($keyAlias)) { $keyAlias = "qawam-release" }

$secureStorePass = Read-Host "أدخل كلمة سر مخزن المفاتيح (Keystore Password)" -AsSecureString
$secureKeyPass = Read-Host "أدخل كلمة سر المفتاح (Key Password - اضغط Enter إذا كانت مطابقة)" -AsSecureString

$bstrStore = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secureStorePass)
$bstrKey = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secureKeyPass)
try {
    $storePassPlain = [Runtime.InteropServices.Marshal]::PtrToStringAuto($bstrStore)
    $keyPassPlain = [Runtime.InteropServices.Marshal]::PtrToStringAuto($bstrKey)
    if ([string]::IsNullOrEmpty($keyPassPlain)) { $keyPassPlain = $storePassPlain }

    $env:QAWAM_KEYSTORE_PATH = $keystorePath
    $env:QAWAM_KEYSTORE_PASSWORD = $storePassPlain
    $env:QAWAM_KEY_ALIAS = $keyAlias
    $env:QAWAM_KEY_PASSWORD = $keyPassPlain

    if (-not $env:JAVA_HOME -and (Test-Path "C:\Users\Win 11\dev-tools\jdk21")) {
        $env:JAVA_HOME = "C:\Users\Win 11\dev-tools\jdk21"
    }
    if (-not $env:ANDROID_HOME -and (Test-Path "C:\Users\Win 11\dev-tools\android-sdk")) {
        $env:ANDROID_HOME = "C:\Users\Win 11\dev-tools\android-sdk"
    }

    Push-Location $projectRoot
    try {
        Write-Host "`nجاري البناء الموقّع مع تفعيل R8 (minify + shrinkResources)..." -ForegroundColor Yellow
        & .\gradlew.bat :app:bundleRelease
        if ($LASTEXITCODE -ne 0) {
            throw "فشل بناء النسخة الموقّعة (رمز الخروج: $LASTEXITCODE)"
        }
        $aabPath = Join-Path $projectRoot "app\build\outputs\bundle\release\app-release.aab"
        if (Test-Path $aabPath) {
            Write-Host "`nتم بناء ملف AAB الموقّع بنجاح:" -ForegroundColor Green
            Write-Host "  $aabPath" -ForegroundColor White
        }
    } finally {
        Pop-Location
    }
} finally {
    # مسح كلمات السر من الذاكرة ومتغيرات البيئة فورًا
    [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($bstrStore)
    [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($bstrKey)
    Remove-Item Env:QAWAM_KEYSTORE_PATH -ErrorAction SilentlyContinue
    Remove-Item Env:QAWAM_KEYSTORE_PASSWORD -ErrorAction SilentlyContinue
    Remove-Item Env:QAWAM_KEY_ALIAS -ErrorAction SilentlyContinue
    Remove-Item Env:QAWAM_KEY_PASSWORD -ErrorAction SilentlyContinue
}

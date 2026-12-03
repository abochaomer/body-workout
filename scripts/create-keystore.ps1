<#
.SYNOPSIS
    إنشاء مفتاح توقيع (Keystore) لإصدار Google Play خارج مجلد المشروع.
.DESCRIPTION
    يحفظ المفتاح افتراضيًا في مجلد المستخدم (%USERPROFILE%\qawam-keystore\qawam-release.jks)
    ولا يكتب أي كلمة سر داخل ملفات المشروع.
#>

$ErrorActionPreference = "Stop"

$defaultDir = Join-Path $env:USERPROFILE "qawam-keystore"
$defaultPath = Join-Path $defaultDir "qawam-release.jks"

Write-Host "=== إنشاء مفتاح توقيع تطبيق قوام (خارج مجلد المشروع) ===" -ForegroundColor Cyan
$keystorePath = Read-Host "مسار حفظ المفتاح (اضغط Enter للافتراضي: $defaultPath)"
if ([string]::IsNullOrWhiteSpace($keystorePath)) {
    $keystorePath = $defaultPath
}

$projectRoot = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
$resolvedTargetDir = Split-Path -Parent $keystorePath
if ($keystorePath.StartsWith($projectRoot, [System.StringComparison]::OrdinalIgnoreCase)) {
    Write-Error "ممنوع حفظ مفتاح التوقيع داخل مجلد المشروع! اختر مسارًا خارج: $projectRoot"
    exit 1
}

if (-not (Test-Path $resolvedTargetDir)) {
    New-Item -ItemType Directory -Path $resolvedTargetDir -Force | Out-Null
}

if (Test-Path $keystorePath) {
    Write-Error "يوجد ملف مفتاح بالفعل في هذا المسار: $keystorePath"
    exit 1
}

$alias = Read-Host "الاسم المستعار للمفتاح Alias (اضغط Enter للافتراضي: qawam-release)"
if ([string]::IsNullOrWhiteSpace($alias)) { $alias = "qawam-release" }

$keytool = if ($env:JAVA_HOME -and (Test-Path (Join-Path $env:JAVA_HOME "bin\keytool.exe"))) {
    Join-Path $env:JAVA_HOME "bin\keytool.exe"
} elseif (Test-Path "C:\Users\Win 11\dev-tools\jdk21\bin\keytool.exe") {
    "C:\Users\Win 11\dev-tools\jdk21\bin\keytool.exe"
} else {
    "keytool"
}

Write-Host "`nسيطلب منك keytool الآن إدخال كلمة السر ومعلومات المطور..." -ForegroundColor Yellow
& $keytool -genkeypair -v `
    -keystore $keystorePath `
    -storetype PKCS12 `
    -keyalg RSA `
    -keysize 2048 `
    -validity 10000 `
    -alias $alias

if ($LASTEXITCODE -eq 0) {
    Write-Host "`nتم إنشاء المفتاح بنجاح في: $keystorePath" -ForegroundColor Green
    Write-Host "احتفظ بنسخة احتياطية آمنة من هذا الملف وكلمة السر خارج المشروع." -ForegroundColor Yellow
}

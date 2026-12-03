# Keep Room entities & DAOs
-keep class com.qawam.homeworkout.data.local.** { *; }

# Keep WorkManager Worker
-keep class com.qawam.homeworkout.reminders.WorkoutReminderWorker {
    public <init>(android.content.Context, androidx.work.WorkerParameters);
}

# Remove verbose debug logs in release
-assumenosideeffects class android.util.Log {
    public static int d(...);
    public static int v(...);
}

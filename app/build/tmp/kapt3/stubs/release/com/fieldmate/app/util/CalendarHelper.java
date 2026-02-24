package com.fieldmate.app.util;

import android.Manifest;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.provider.CalendarContract;
import androidx.core.content.ContextCompat;
import java.util.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002JA\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\rH\u0002J\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0017"}, d2 = {"Lcom/fieldmate/app/util/CalendarHelper;", "", "()V", "addEventToCalendar", "", "context", "Landroid/content/Context;", "title", "", "location", "startMillis", "description", "durationMinutes", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;I)Ljava/lang/Long;", "addReminder", "", "eventId", "minutesBefore", "getCalendarId", "(Landroid/content/Context;)Ljava/lang/Long;", "hasCalendarPermission", "", "app_release"})
public final class CalendarHelper {
    @org.jetbrains.annotations.NotNull
    public static final com.fieldmate.app.util.CalendarHelper INSTANCE = null;
    
    private CalendarHelper() {
        super();
    }
    
    public final boolean hasCalendarPermission(@org.jetbrains.annotations.NotNull
    android.content.Context context) {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Long getCalendarId(@org.jetbrains.annotations.NotNull
    android.content.Context context) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Long addEventToCalendar(@org.jetbrains.annotations.NotNull
    android.content.Context context, @org.jetbrains.annotations.NotNull
    java.lang.String title, @org.jetbrains.annotations.NotNull
    java.lang.String location, long startMillis, @org.jetbrains.annotations.NotNull
    java.lang.String description, int durationMinutes) {
        return null;
    }
    
    private final void addReminder(android.content.Context context, long eventId, int minutesBefore) {
    }
}
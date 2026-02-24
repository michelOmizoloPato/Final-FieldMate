package com.fieldmate.app.data.model;

import com.google.api.client.util.DateTime;
import com.google.api.services.calendar.model.Event;
import com.google.api.services.calendar.model.EventAttendee;
import com.google.api.services.calendar.model.EventDateTime;
import com.google.api.services.calendar.model.EventReminder;
import java.util.Date;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/fieldmate/app/data/model/ReminderMethod;", "", "(Ljava/lang/String;I)V", "EMAIL", "POPUP", "app_release"})
public enum ReminderMethod {
    /*public static final*/ EMAIL /* = new EMAIL() */,
    /*public static final*/ POPUP /* = new POPUP() */;
    
    ReminderMethod() {
    }
    
    @org.jetbrains.annotations.NotNull
    public static kotlin.enums.EnumEntries<com.fieldmate.app.data.model.ReminderMethod> getEntries() {
        return null;
    }
}
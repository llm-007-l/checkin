package com.llm007.checkin;

import android.appwidget.AppWidgetManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class WidgetActionReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String date = intent.getStringExtra("date");
        int widgetId = intent.getIntExtra("widgetId", AppWidgetManager.INVALID_APPWIDGET_ID);
        if (date != null) {
            CheckinStore.toggle(context, date);
            if (widgetId != AppWidgetManager.INVALID_APPWIDGET_ID) {
                CheckinWidget.updateOne(context, AppWidgetManager.getInstance(context), widgetId);
            }
        }
    }
}

package com.llm007.checkin;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

import java.util.Calendar;

public class CheckinWidget extends AppWidgetProvider {

    static final String[] WEEK = {"一","二","三","四","五","六","日"};
    static final int[] DAY_IDS = {R.id.day0,R.id.day1,R.id.day2,R.id.day3,R.id.day4,R.id.day5,R.id.day6};
    static final int[] W_IDS = {R.id.w0,R.id.w1,R.id.w2,R.id.w3,R.id.w4,R.id.w5,R.id.w6};
    static final int[] D_IDS = {R.id.d0,R.id.d1,R.id.d2,R.id.d3,R.id.d4,R.id.d5,R.id.d6};
    static final int[] C_IDS = {R.id.c0,R.id.c1,R.id.c2,R.id.c3,R.id.c4,R.id.c5,R.id.c6};

    @Override
    public void onUpdate(Context context, AppWidgetManager manager, int[] ids) {
        for (int id : ids) updateOne(context, manager, id);
    }

    static void updateOne(Context ctx, AppWidgetManager mgr, int widgetId) {
        RemoteViews views = new RemoteViews(ctx.getPackageName(), R.layout.widget_checkin);
        views.setTextViewText(R.id.todayText, CheckinStore.today() + " · 点日期打卡");

        Calendar cal = Calendar.getInstance();
        int dow = cal.get(Calendar.DAY_OF_WEEK);
        int offset = (dow == Calendar.SUNDAY) ? 6 : dow - Calendar.MONDAY;
        cal.add(Calendar.DAY_OF_MONTH, -offset);

        for (int i = 0; i < 7; i++) {
            String dateStr = CheckinStore.fmt(cal.getTime());
            int day = cal.get(Calendar.DAY_OF_MONTH);
            views.setTextViewText(W_IDS[i], WEEK[i]);
            views.setTextViewText(D_IDS[i], String.valueOf(day));
            views.setTextViewText(C_IDS[i], CheckinStore.isChecked(ctx, dateStr) ? "✓" : "");

            Intent intent = new Intent(ctx, WidgetActionReceiver.class);
            intent.setAction("com.llm007.checkin.TOGGLE");
            intent.putExtra("date", dateStr);
            intent.putExtra("widgetId", widgetId);
            PendingIntent pi = PendingIntent.getBroadcast(
                ctx, i, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            views.setOnClickPendingIntent(DAY_IDS[i], pi);

            cal.add(Calendar.DAY_OF_MONTH, 1);
        }
        mgr.updateAppWidget(widgetId, views);
    }
}

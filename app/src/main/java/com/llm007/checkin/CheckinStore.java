package com.llm007.checkin;

import android.content.Context;
import android.content.SharedPreferences;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class CheckinStore {
    private static final String PREF = "checkin_pref";
    private static final String KEY = "dates";

    public static String fmt(Date d) {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(d);
    }

    public static String today() {
        return fmt(new Date());
    }

    public static boolean isChecked(Context ctx, String date) {
        return getSet(ctx).contains(date);
    }

    public static void toggle(Context ctx, String date) {
        Set<String> set = getSet(ctx);
        if (set.contains(date)) set.remove(date);
        else set.add(date);
        ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            .edit().putStringSet(KEY, set).apply();
    }

    public static Set<String> getSet(Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return new HashSet<>(sp.getStringSet(KEY, new HashSet<>()));
    }
}

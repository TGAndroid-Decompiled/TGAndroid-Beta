package defpackage;

import android.content.SharedPreferences;
public abstract class zyh {
    public static void a() {
        SharedPreferences.Editor edit = gg7.g1().edit();
        for (yj5 yj5Var : yj5.values()) {
            edit.remove(yj5Var.a);
        }
        edit.apply();
    }
}

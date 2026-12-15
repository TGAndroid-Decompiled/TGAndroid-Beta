package defpackage;

import android.content.SharedPreferences;
public abstract class yze {
    public static void a() {
        SharedPreferences.Editor edit = oj7.e1().edit();
        for (zm5 zm5Var : zm5.values()) {
            edit.remove(zm5Var.a);
        }
        edit.apply();
    }
}

package defpackage;

import android.content.SharedPreferences;
public abstract class wze {
    public static void a() {
        SharedPreferences.Editor edit = mj7.e1().edit();
        for (xm5 xm5Var : xm5.values()) {
            edit.remove(xm5Var.a);
        }
        edit.apply();
    }
}

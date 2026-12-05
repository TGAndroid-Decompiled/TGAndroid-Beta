package defpackage;

import android.content.SharedPreferences;
public abstract class xwe {
    public static void a() {
        SharedPreferences.Editor edit = kh7.e1().edit();
        for (qk5 qk5Var : qk5.values()) {
            edit.remove(qk5Var.a);
        }
        edit.apply();
    }
}

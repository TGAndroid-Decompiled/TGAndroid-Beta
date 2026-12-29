package defpackage;

import android.content.SharedPreferences;
public abstract class yqh {
    public static void a() {
        SharedPreferences.Editor edit = mk7.g1().edit();
        for (cn5 cn5Var : cn5.values()) {
            edit.remove(cn5Var.a);
        }
        edit.apply();
    }
}

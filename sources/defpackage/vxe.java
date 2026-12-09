package defpackage;

import android.content.SharedPreferences;
public abstract class vxe {
    public static void a() {
        SharedPreferences.Editor edit = xi7.e1().edit();
        for (am5 am5Var : am5.values()) {
            edit.remove(am5Var.a);
        }
        edit.apply();
    }
}

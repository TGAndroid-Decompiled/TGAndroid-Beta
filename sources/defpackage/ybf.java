package defpackage;

import android.content.SharedPreferences;
public abstract class ybf {
    public static void a() {
        SharedPreferences.Editor edit = cq7.g1().edit();
        for (us5 us5Var : us5.values()) {
            edit.remove(us5Var.a);
        }
        edit.apply();
    }
}

package defpackage;

import android.content.SharedPreferences;
public final class zg6 implements Runnable {
    public final byte a;
    public final jh6 b;
    public final String c;
    public final y46 d;

    public zg6(jh6 jh6Var, String str, y46 y46Var, byte b) {
        this.a = b;
        this.b = jh6Var;
        this.c = str;
        this.d = y46Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y46 y46Var = this.d;
        String str = this.c;
        jh6 jh6Var = this.b;
        switch (b) {
            case 0:
                am.f3(new zg6(jh6Var, str, y46Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = li7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                y46Var.run();
                jh6Var.Q = false;
                return;
        }
    }
}

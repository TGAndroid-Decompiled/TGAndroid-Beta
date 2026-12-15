package defpackage;

import android.content.SharedPreferences;
public final class xh6 implements Runnable {
    public final byte a;
    public final hi6 b;
    public final String c;
    public final w56 d;

    public xh6(hi6 hi6Var, String str, w56 w56Var, byte b) {
        this.a = b;
        this.b = hi6Var;
        this.c = str;
        this.d = w56Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w56 w56Var = this.d;
        String str = this.c;
        hi6 hi6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new xh6(hi6Var, str, w56Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = lj7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                w56Var.run();
                hi6Var.Q = false;
                return;
        }
    }
}

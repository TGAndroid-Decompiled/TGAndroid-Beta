package defpackage;

import android.content.SharedPreferences;
public final class yh6 implements Runnable {
    public final byte a;
    public final ii6 b;
    public final String c;
    public final x56 d;

    public yh6(ii6 ii6Var, String str, x56 x56Var, byte b) {
        this.a = b;
        this.b = ii6Var;
        this.c = str;
        this.d = x56Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x56 x56Var = this.d;
        String str = this.c;
        ii6 ii6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new yh6(ii6Var, str, x56Var, (byte) 1));
                return;
            default:
                SharedPreferences.Editor edit = mj7.e1().edit();
                edit.putBoolean("langpack_patched" + str, true).apply();
                x56Var.run();
                ii6Var.Q = false;
                return;
        }
    }
}

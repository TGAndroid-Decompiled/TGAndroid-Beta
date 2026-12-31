package defpackage;

import android.os.Looper;
public final class ze9 implements Runnable {
    public final byte a;
    public final af9 b;

    public ze9(af9 af9Var, byte b) {
        this.a = b;
        this.b = af9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        af9 af9Var = this.b;
        switch (b) {
            case 0:
                js6 js6Var = af9Var.x;
                ze9 ze9Var = af9Var.s;
                if (ze9Var != null) {
                    af9Var.cancelRunnable(ze9Var);
                    af9Var.s = null;
                }
                af9Var.cancelRunnable(js6Var);
                af9Var.postRunnable(js6Var);
                return;
            case 1:
                af9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                af9Var.s = null;
                af9Var.x.run();
                return;
        }
    }
}

package defpackage;

import android.os.Looper;
public final class wr9 implements Runnable {
    public final byte a;
    public final xr9 b;

    public wr9(xr9 xr9Var, byte b) {
        this.a = b;
        this.b = xr9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xr9 xr9Var = this.b;
        switch (b) {
            case 0:
                ak7 ak7Var = xr9Var.x;
                wr9 wr9Var = xr9Var.s;
                if (wr9Var != null) {
                    xr9Var.cancelRunnable(wr9Var);
                    xr9Var.s = null;
                }
                xr9Var.cancelRunnable(ak7Var);
                xr9Var.postRunnable(ak7Var);
                return;
            case 1:
                xr9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                xr9Var.s = null;
                xr9Var.x.run();
                return;
        }
    }
}

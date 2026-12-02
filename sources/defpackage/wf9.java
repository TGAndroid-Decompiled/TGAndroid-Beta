package defpackage;

import android.os.Looper;
public final class wf9 implements Runnable {
    public final byte a;
    public final xf9 b;

    public wf9(xf9 xf9Var, byte b) {
        this.a = b;
        this.b = xf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xf9 xf9Var = this.b;
        switch (b) {
            case 0:
                z87 z87Var = xf9Var.x;
                wf9 wf9Var = xf9Var.s;
                if (wf9Var != null) {
                    xf9Var.cancelRunnable(wf9Var);
                    xf9Var.s = null;
                }
                xf9Var.cancelRunnable(z87Var);
                xf9Var.postRunnable(z87Var);
                return;
            case 1:
                xf9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                xf9Var.s = null;
                xf9Var.x.run();
                return;
        }
    }
}

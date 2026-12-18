package defpackage;

import android.os.SystemClock;
public final class vv9 implements Runnable {
    public final byte a;
    public final yv9 b;

    public vv9(yv9 yv9Var, byte b) {
        this.a = b;
        this.b = yv9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yv9 yv9Var = this.b;
        switch (b) {
            case 0:
                if (yv9Var.D2 >= 0) {
                    long uptimeMillis = (yv9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && yv9Var.isFocused()) {
                        yv9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = yv9Var.D2;
                    yv9Var.D2 = -1;
                    yv9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (j6c.f1()) {
                    yv9Var.postDelayed(this, 100L);
                    return;
                } else {
                    yv9Var.K();
                    return;
                }
        }
    }
}

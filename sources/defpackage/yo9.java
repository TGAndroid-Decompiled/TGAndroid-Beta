package defpackage;

import android.os.SystemClock;
public final class yo9 implements Runnable {
    public final byte a;
    public final bp9 b;

    public yo9(bp9 bp9Var, byte b) {
        this.a = b;
        this.b = bp9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bp9 bp9Var = this.b;
        switch (b) {
            case 0:
                if (bp9Var.A2 >= 0) {
                    long uptimeMillis = (bp9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && bp9Var.isFocused()) {
                        bp9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = bp9Var.A2;
                    bp9Var.A2 = -1;
                    bp9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (gyb.f1()) {
                    bp9Var.postDelayed(this, 100L);
                    return;
                } else {
                    bp9Var.K();
                    return;
                }
        }
    }
}

package defpackage;

import android.os.SystemClock;
public final class wo9 implements Runnable {
    public final byte a;
    public final zo9 b;

    public wo9(zo9 zo9Var, byte b) {
        this.a = b;
        this.b = zo9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zo9 zo9Var = this.b;
        switch (b) {
            case 0:
                if (zo9Var.A2 >= 0) {
                    long uptimeMillis = (zo9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && zo9Var.isFocused()) {
                        zo9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = zo9Var.A2;
                    zo9Var.A2 = -1;
                    zo9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (eyb.f1()) {
                    zo9Var.postDelayed(this, 100L);
                    return;
                } else {
                    zo9Var.K();
                    return;
                }
        }
    }
}

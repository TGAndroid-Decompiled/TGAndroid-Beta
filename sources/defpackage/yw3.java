package defpackage;

import android.view.ViewGroup;
public final class yw3 implements Runnable {
    public final byte a;
    public final zw3 b;

    public yw3(zw3 zw3Var, byte b) {
        this.a = b;
        this.b = zw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zw3 zw3Var = this.b;
        switch (b) {
            case 0:
                if (zw3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) zw3Var.getParent()).removeView(zw3Var);
                    return;
                }
                return;
            default:
                zw3Var.a();
                return;
        }
    }
}

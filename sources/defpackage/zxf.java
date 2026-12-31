package defpackage;

import android.view.View;
public final class zxf implements Runnable {
    public final byte a;
    public final dyf b;

    public zxf(dyf dyfVar, byte b) {
        this.a = b;
        this.b = dyfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dyf dyfVar = this.b;
        switch (b) {
            case 0:
                kg2 kg2Var = dyfVar.a;
                if (kg2Var.getParent() instanceof View) {
                    ((View) kg2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                dyfVar.v();
                return;
        }
    }
}

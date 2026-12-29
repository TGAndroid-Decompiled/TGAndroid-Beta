package defpackage;

import android.view.View;
public final class wpf implements Runnable {
    public final byte a;
    public final aqf b;

    public wpf(aqf aqfVar, byte b) {
        this.a = b;
        this.b = aqfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aqf aqfVar = this.b;
        switch (b) {
            case 0:
                xh2 xh2Var = aqfVar.a;
                if (xh2Var.getParent() instanceof View) {
                    ((View) xh2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                aqfVar.v();
                return;
        }
    }
}

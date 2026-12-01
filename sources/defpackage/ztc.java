package defpackage;

import android.view.View;
public final class ztc implements Runnable {
    public final byte a;
    public final duc b;

    public ztc(duc ducVar, byte b) {
        this.a = b;
        this.b = ducVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        duc ducVar = this.b;
        switch (b) {
            case 0:
                rl1 rl1Var = ducVar.a;
                if (rl1Var.getParent() instanceof View) {
                    ((View) rl1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                ducVar.p();
                return;
        }
    }
}

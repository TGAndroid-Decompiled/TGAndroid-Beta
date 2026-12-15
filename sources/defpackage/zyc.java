package defpackage;

import android.view.View;
public final class zyc implements Runnable {
    public final byte a;
    public final dzc b;

    public zyc(dzc dzcVar, byte b) {
        this.a = b;
        this.b = dzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dzc dzcVar = this.b;
        switch (b) {
            case 0:
                li2 li2Var = dzcVar.a;
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                dzcVar.v();
                return;
        }
    }
}

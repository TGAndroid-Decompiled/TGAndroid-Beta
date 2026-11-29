package defpackage;

import android.view.View;
public final class zrc implements Runnable {
    public final byte a;
    public final dsc b;

    public zrc(dsc dscVar, byte b) {
        this.a = b;
        this.b = dscVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dsc dscVar = this.b;
        switch (b) {
            case 0:
                dm1 dm1Var = dscVar.a;
                if (dm1Var.getParent() instanceof View) {
                    ((View) dm1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                dscVar.p();
                return;
        }
    }
}

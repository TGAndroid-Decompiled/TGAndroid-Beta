package defpackage;

import android.view.View;
public final class zuc implements Runnable {
    public final byte a;
    public final dvc b;

    public zuc(dvc dvcVar, byte b) {
        this.a = b;
        this.b = dvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dvc dvcVar = this.b;
        switch (b) {
            case 0:
                em1 em1Var = dvcVar.a;
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                dvcVar.p();
                return;
        }
    }
}

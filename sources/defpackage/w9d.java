package defpackage;

import android.view.View;
public final class w9d implements Runnable {
    public final byte a;
    public final aad b;

    public w9d(aad aadVar, byte b) {
        this.a = b;
        this.b = aadVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        aad aadVar = this.b;
        switch (b) {
            case 0:
                oj2 oj2Var = aadVar.a;
                if (oj2Var.getParent() instanceof View) {
                    ((View) oj2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                aadVar.v();
                return;
        }
    }
}

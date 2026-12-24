package defpackage;

import org.telegram.ui.Components.l;
public final class yz1 implements Runnable {
    public final byte a;
    public final l b;
    public final d02 c;

    public yz1(l lVar, d02 d02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = d02Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d02 d02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(d02Var);
                return;
            case 1:
                lVar.removeView(d02Var);
                return;
            case 2:
                lVar.removeView(d02Var);
                if (lVar.a == d02Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(d02Var);
                if (lVar.b == d02Var) {
                    lVar.b = null;
                    return;
                }
                return;
        }
    }
}

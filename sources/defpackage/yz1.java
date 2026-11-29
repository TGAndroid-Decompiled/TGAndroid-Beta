package defpackage;

import org.telegram.ui.Components.l;
public final class yz1 implements Runnable {
    public final byte a;
    public final l b;
    public final c02 c;

    public yz1(l lVar, c02 c02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = c02Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c02 c02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(c02Var);
                return;
            case 1:
                lVar.removeView(c02Var);
                return;
            case 2:
                lVar.removeView(c02Var);
                if (lVar.a == c02Var) {
                    lVar.a = null;
                    return;
                }
                return;
            default:
                lVar.removeView(c02Var);
                if (lVar.b == c02Var) {
                    lVar.b = null;
                    return;
                }
                return;
        }
    }
}

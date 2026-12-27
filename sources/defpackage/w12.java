package defpackage;

import org.telegram.ui.Components.l;
public final class w12 implements Runnable {
    public final byte a;
    public final l b;
    public final ns5 c;

    public w12(l lVar, ns5 ns5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = ns5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ns5 ns5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(ns5Var);
                if (lVar.b == ns5Var) {
                    lVar.b = null;
                    return;
                }
                return;
            case 1:
                lVar.removeView(ns5Var);
                if (lVar.b == ns5Var) {
                    lVar.b = null;
                    return;
                }
                return;
            default:
                lVar.removeView(ns5Var);
                return;
        }
    }
}

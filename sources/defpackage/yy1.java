package defpackage;

import org.telegram.ui.Components.l;
public final class yy1 implements Runnable {
    public final byte a;
    public final l b;
    public final wj5 c;

    public yy1(l lVar, wj5 wj5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = wj5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wj5 wj5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(wj5Var);
                if (lVar.b == wj5Var) {
                    lVar.b = null;
                    return;
                }
                return;
            case 1:
                lVar.removeView(wj5Var);
                if (lVar.b == wj5Var) {
                    lVar.b = null;
                    return;
                }
                return;
            default:
                lVar.removeView(wj5Var);
                return;
        }
    }
}

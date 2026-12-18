package defpackage;

import org.telegram.ui.Components.s;
public final class z16 implements Runnable {
    public final byte a;
    public final s b;
    public final int c;

    public z16(s sVar, int i, byte b) {
        this.a = b;
        this.b = sVar;
        this.c = i;
    }

    @Override
    public final void run() {
        m26 m26Var;
        byte b = this.a;
        int i = this.c;
        s sVar = this.b;
        switch (b) {
            case 0:
                if (i == sVar.G1 && (m26Var = sVar.a) != null) {
                    ((jn1) m26Var).b.Hd.a(false, true);
                    return;
                }
                return;
            default:
                if (i == sVar.G1) {
                    sVar.v();
                    sVar.setVisibility(4);
                    return;
                }
                return;
        }
    }
}

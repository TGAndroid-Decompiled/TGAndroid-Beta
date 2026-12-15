package defpackage;

import java.util.ArrayList;
public final class zj6 implements Runnable {
    public final byte a;
    public final ek6 b;
    public final dk6 c;

    public zj6(ek6 ek6Var, dk6 dk6Var, byte b) {
        this.a = b;
        this.b = ek6Var;
        this.c = dk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dk6 dk6Var = this.c;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ek6Var.J;
                arrayList.remove(dk6Var);
                ek6Var.K.l(dk6Var.a);
                if (arrayList.isEmpty()) {
                    ek6.s();
                }
                uv7.e().k(286, new Object[0]);
                return;
            case 1:
                ArrayList arrayList2 = ek6Var.J;
                arrayList2.remove(dk6Var);
                ek6Var.K.l(dk6Var.a);
                if (arrayList2.isEmpty()) {
                    ek6.s();
                }
                uv7.e().k(286, new Object[0]);
                return;
            default:
                ArrayList arrayList3 = ek6Var.J;
                arrayList3.remove(dk6Var);
                ek6Var.K.l(dk6Var.a);
                if (arrayList3.isEmpty()) {
                    ek6.s();
                }
                uv7.e().k(286, new Object[0]);
                return;
        }
    }
}

package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class yp8 extends up8 {
    public final uu6 b;
    public final qga c;

    public yp8(qga qgaVar) {
        tt5 tt5Var;
        this.c = qgaVar;
        uu6 uu6Var = qgaVar.y;
        this.b = uu6Var;
        this.a.q0(bm.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = uu6Var.g;
        int i = uu6Var.C;
        if (str != null) {
            tt5Var = tt5.g(str);
        } else {
            String str2 = uu6Var.c;
            if (str2 != null) {
                tt5Var = tt5.g(str2);
            } else if (uu6Var.I != null) {
                if (uu6Var.b && !uu6Var.d()) {
                    StringBuilder l = qs9.l(i, "vthumb://", ":");
                    l.append(uu6Var.I);
                    tt5Var = tt5.g(l.toString());
                } else {
                    StringBuilder l2 = qs9.l(i, "thumb://", ":");
                    l2.append(uu6Var.I);
                    tt5Var = tt5.g(l2.toString());
                    imageReceiver.o0(uu6Var.J, uu6Var.K, true);
                }
            } else {
                imageReceiver.f();
                tt5Var = null;
            }
        }
        tt5 tt5Var2 = tt5Var;
        if (tt5Var2 != null) {
            imageReceiver.d0(tt5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}

package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class xn8 extends tn8 {
    public final ct6 b;
    public final uea c;

    public xn8(uea ueaVar) {
        sr5 sr5Var;
        this.c = ueaVar;
        ct6 ct6Var = ueaVar.y;
        this.b = ct6Var;
        this.a.q0(ul.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0(0, 0, true);
        String str = ct6Var.g;
        int i = ct6Var.C;
        if (str != null) {
            sr5Var = sr5.g(str);
        } else {
            String str2 = ct6Var.c;
            if (str2 != null) {
                sr5Var = sr5.g(str2);
            } else if (ct6Var.I != null) {
                if (ct6Var.b && !ct6Var.d()) {
                    StringBuilder m = to9.m(i, "vthumb://", ":");
                    m.append(ct6Var.I);
                    sr5Var = sr5.g(m.toString());
                } else {
                    StringBuilder m2 = to9.m(i, "thumb://", ":");
                    m2.append(ct6Var.I);
                    sr5Var = sr5.g(m2.toString());
                    imageReceiver.o0(ct6Var.J, ct6Var.K, true);
                }
            } else {
                imageReceiver.f();
                sr5Var = null;
            }
        }
        sr5 sr5Var2 = sr5Var;
        if (sr5Var2 != null) {
            imageReceiver.d0(sr5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}

package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class zx8 extends vx8 {
    public final t17 b;
    public final vpa c;

    public zx8(vpa vpaVar) {
        oz5 oz5Var;
        this.c = vpaVar;
        t17 t17Var = vpaVar.y;
        this.b = t17Var;
        this.a.p0(an.M(7.0f));
        ImageReceiver imageReceiver = this.a;
        imageReceiver.n0(0, 0, true);
        String str = t17Var.g;
        int i = t17Var.C;
        if (str != null) {
            oz5Var = oz5.g(str);
        } else {
            String str2 = t17Var.c;
            if (str2 != null) {
                oz5Var = oz5.g(str2);
            } else if (t17Var.I != null) {
                if (t17Var.b && !t17Var.d()) {
                    StringBuilder l = ayb.l(i, "vthumb://", ":");
                    l.append(t17Var.I);
                    oz5Var = oz5.g(l.toString());
                } else {
                    StringBuilder l2 = ayb.l(i, "thumb://", ":");
                    l2.append(t17Var.I);
                    oz5Var = oz5.g(l2.toString());
                    imageReceiver.n0(t17Var.J, t17Var.K, true);
                }
            } else {
                imageReceiver.f();
                oz5Var = null;
            }
        }
        oz5 oz5Var2 = oz5Var;
        if (oz5Var2 != null) {
            imageReceiver.c0(oz5Var2, null, null, null, null, 0);
        } else {
            imageReceiver.f();
        }
    }
}

package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class wc2 implements Runnable {
    public final byte a;
    public final md2 b;

    public wc2(md2 md2Var, byte b) {
        this.a = b;
        this.b = md2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        md2 md2Var = this.b;
        switch (b) {
            case 0:
                md2Var.r2();
                return;
            case 1:
                md2Var.s2();
                return;
            case 2:
                gm2 gm2Var = md2Var.x;
                gm2Var.a(md2Var.oc);
                gm2Var.a(md2Var.pc);
                md2Var.k3();
                u87 u87Var = md2Var.T5;
                if (u87Var != null) {
                    u87Var.n0(null);
                    u87 u87Var2 = md2Var.T5;
                    if (u87Var2.z != null) {
                        u87Var2.z = null;
                        u87Var2.k0();
                    }
                    gd2 gd2Var = md2Var.ib;
                    if (gd2Var != null) {
                        gd2Var.A0(md2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                if (md2Var.h8 && !md2Var.i8 && md2Var.j8) {
                    md2Var.i8 = true;
                    md2Var.ab.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 4:
                md2Var.ab.setState(new int[0]);
                md2Var.invalidate();
                return;
            case 5:
                md2Var.S5 = false;
                md2Var.getMessageObject().N0 = true;
                s87 s87Var = md2Var.t3;
                if (s87Var != null) {
                    ArrayList arrayList = s87Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((r87) obj).y.clear();
                    }
                }
                s87 s87Var2 = md2Var.p3;
                if (s87Var2 != null) {
                    ArrayList arrayList2 = s87Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((r87) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = md2Var.T5.B2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((r87) obj3).y.clear();
                        }
                    }
                }
                md2Var.invalidate();
                return;
            case 6:
                md2Var.getMessageObject().C.N0 = true;
                md2Var.jc.clear();
                md2Var.invalidate();
                return;
            case 7:
                gd2 gd2Var2 = md2Var.ib;
                if (gd2Var2 != null) {
                    gd2Var2.A0(md2Var, false);
                    return;
                }
                return;
            case 8:
                md2Var.ab.setState(new int[0]);
                md2Var.invalidate();
                return;
            case 9:
                md2Var.post(new wc2(md2Var, (byte) 5));
                return;
            case 10:
                gd2 gd2Var3 = md2Var.ib;
                if (gd2Var3 != null) {
                    gd2Var3.Z0(md2Var);
                    return;
                }
                return;
            case 11:
                md2Var.k3();
                return;
            case 12:
                int i3 = w69.v;
                if (md2Var != null) {
                    md2Var.invalidate();
                }
                if (md2Var.getParent() instanceof View) {
                    ((View) md2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = w69.v;
                if (md2Var != null) {
                    md2Var.invalidate();
                }
                if (md2Var.getParent() instanceof View) {
                    ((View) md2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

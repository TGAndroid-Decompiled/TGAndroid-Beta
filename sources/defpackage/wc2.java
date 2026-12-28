package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class wc2 implements Runnable {
    public final byte a;
    public final od2 b;

    public wc2(od2 od2Var, byte b) {
        this.a = b;
        this.b = od2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        od2 od2Var = this.b;
        switch (b) {
            case 0:
                od2Var.z2();
                return;
            case 1:
                if (od2Var.A4.a <= 0) {
                    boolean z = od2Var.R.p;
                    return;
                }
                return;
            case 2:
                od2Var.x3();
                return;
            case 3:
                mk4 mk4Var = od2Var.w;
                mk4Var.r1(od2Var.wc);
                mk4Var.r1(od2Var.xc);
                od2Var.x3();
                xa7 xa7Var = od2Var.W5;
                if (xa7Var != null) {
                    xa7Var.o0(null);
                    xa7 xa7Var2 = od2Var.W5;
                    if (xa7Var2.z != null) {
                        xa7Var2.z = null;
                        xa7Var2.l0();
                    }
                    hd2 hd2Var = od2Var.rb;
                    if (hd2Var != null) {
                        hd2Var.G0(od2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (od2Var.m8 && !od2Var.n8 && od2Var.o8) {
                    od2Var.n8 = true;
                    od2Var.jb.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 5:
                od2Var.jb.setState(new int[0]);
                od2Var.invalidate();
                return;
            case 6:
                od2Var.invalidate();
                return;
            case 7:
                od2Var.V5 = false;
                od2Var.getMessageObject().N0 = true;
                ua7 ua7Var = od2Var.w3;
                if (ua7Var != null) {
                    ArrayList arrayList = ua7Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((ta7) obj).y.clear();
                    }
                }
                ua7 ua7Var2 = od2Var.s3;
                if (ua7Var2 != null) {
                    ArrayList arrayList2 = ua7Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((ta7) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = od2Var.W5.C2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((ta7) obj3).y.clear();
                        }
                    }
                }
                od2Var.invalidate();
                return;
            case 8:
                od2Var.getMessageObject().C.N0 = true;
                od2Var.sc.clear();
                od2Var.invalidate();
                return;
            case 9:
                hd2 hd2Var2 = od2Var.rb;
                if (hd2Var2 != null) {
                    hd2Var2.G0(od2Var, false);
                    return;
                }
                return;
            case 10:
                od2Var.jb.setState(new int[0]);
                od2Var.invalidate();
                return;
            case 11:
                od2Var.post(new wc2(od2Var, (byte) 7));
                return;
            case 12:
                hd2 hd2Var3 = od2Var.rb;
                if (hd2Var3 != null) {
                    hd2Var3.f1(od2Var);
                    return;
                }
                return;
            case 13:
                int i3 = aa9.v;
                if (od2Var != null) {
                    od2Var.invalidate();
                }
                if (od2Var.getParent() instanceof View) {
                    ((View) od2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = aa9.v;
                if (od2Var != null) {
                    od2Var.invalidate();
                }
                if (od2Var.getParent() instanceof View) {
                    ((View) od2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

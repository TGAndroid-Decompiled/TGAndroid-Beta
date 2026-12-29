package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class xc2 implements Runnable {
    public final byte a;
    public final pd2 b;

    public xc2(pd2 pd2Var, byte b) {
        this.a = b;
        this.b = pd2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        pd2 pd2Var = this.b;
        switch (b) {
            case 0:
                pd2Var.B2();
                return;
            case 1:
                if (pd2Var.A4.a <= 0) {
                    boolean z = pd2Var.R.p;
                    return;
                }
                return;
            case 2:
                pd2Var.z3();
                return;
            case 3:
                nk4 nk4Var = pd2Var.w;
                nk4Var.w1(pd2Var.Kc);
                nk4Var.w1(pd2Var.Lc);
                pd2Var.z3();
                dc7 dc7Var = pd2Var.W5;
                if (dc7Var != null) {
                    dc7Var.o0(null);
                    dc7 dc7Var2 = pd2Var.W5;
                    if (dc7Var2.z != null) {
                        dc7Var2.z = null;
                        dc7Var2.l0();
                    }
                    id2 id2Var = pd2Var.Eb;
                    if (id2Var != null) {
                        id2Var.G0(pd2Var, true);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (pd2Var.m8 && !pd2Var.n8 && pd2Var.o8) {
                    pd2Var.n8 = true;
                    pd2Var.wb.setState(new int[]{16842919, 16842910});
                    return;
                }
                return;
            case 5:
                pd2Var.wb.setState(new int[0]);
                pd2Var.invalidate();
                return;
            case 6:
                pd2Var.invalidate();
                return;
            case 7:
                pd2Var.V5 = false;
                pd2Var.getMessageObject().N0 = true;
                ac7 ac7Var = pd2Var.w3;
                if (ac7Var != null) {
                    ArrayList arrayList = ac7Var.f;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((zb7) obj).y.clear();
                    }
                }
                ac7 ac7Var2 = pd2Var.s3;
                if (ac7Var2 != null) {
                    ArrayList arrayList2 = ac7Var2.f;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        ((zb7) obj2).y.clear();
                    }
                } else {
                    ArrayList arrayList3 = pd2Var.W5.C2;
                    if (arrayList3 != null) {
                        int size3 = arrayList3.size();
                        while (i < size3) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            ((zb7) obj3).y.clear();
                        }
                    }
                }
                pd2Var.invalidate();
                return;
            case 8:
                pd2Var.getMessageObject().C.N0 = true;
                pd2Var.Gc.clear();
                pd2Var.invalidate();
                return;
            case 9:
                id2 id2Var2 = pd2Var.Eb;
                if (id2Var2 != null) {
                    id2Var2.G0(pd2Var, false);
                    return;
                }
                return;
            case 10:
                pd2Var.wb.setState(new int[0]);
                pd2Var.invalidate();
                return;
            case 11:
                pd2Var.post(new xc2(pd2Var, (byte) 7));
                return;
            case 12:
                id2 id2Var3 = pd2Var.Eb;
                if (id2Var3 != null) {
                    id2Var3.f1(pd2Var);
                    return;
                }
                return;
            case 13:
                int i3 = tb9.v;
                if (pd2Var != null) {
                    pd2Var.invalidate();
                }
                if (pd2Var.getParent() instanceof View) {
                    ((View) pd2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                int i4 = tb9.v;
                if (pd2Var != null) {
                    pd2Var.invalidate();
                }
                if (pd2Var.getParent() instanceof View) {
                    ((View) pd2Var.getParent()).invalidate();
                    return;
                }
                return;
        }
    }
}

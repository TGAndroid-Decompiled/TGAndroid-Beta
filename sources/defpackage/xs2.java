package defpackage;

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xs2 implements jhe {
    public final byte a;
    public final it2 b;

    public xs2(it2 it2Var, byte b) {
        this.a = b;
        this.b = it2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String G;
        String str;
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        int i = 0;
        it2 it2Var = this.b;
        switch (b) {
            case 0:
                wde wdeVar = (wde) obj2;
                it2Var.A0((ArrayList) obj, true);
                return;
            case 1:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    g19.v((FrameLayout) it2Var.b, it2Var.K0, tL_error, false);
                    return;
                }
                return;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                it2Var.q1.setLoading(false);
                if (tL_error2 != null) {
                    g19.v((FrameLayout) it2Var.b, it2Var.K0, tL_error2, false);
                    return;
                } else if (arrayList != null) {
                    it2Var.J1 = arrayList;
                    if (arrayList.isEmpty()) {
                        sw2.v(null, 2131751828, new x51((FrameLayout) it2Var.b, it2Var.K0), 2131624084, 36);
                        return;
                    }
                    it2Var.v1.d.j3.O(false);
                    it2Var.m1.E(2);
                    return;
                } else {
                    return;
                }
            case 3:
                wde wdeVar2 = (wde) obj2;
                int i2 = it2.O1;
                it2Var.A0((ArrayList) obj, false);
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                wde wdeVar3 = (wde) obj2;
                int i3 = it2.O1;
                arrayList2.add(lce.G(99, Math.min(an.M(176.0f) + an.m, (int) (an.q.y * 0.25f))));
                arrayList2.add(lce.G(0, an.M(56.0f)));
                String M0 = qo6.M0(2131751772, null);
                lce lceVar = new lce(39);
                lceVar.d = 101;
                lceVar.m = M0;
                lceVar.A = 0;
                lceVar.N(it2Var.p1);
                arrayList2.add(lceVar);
                arrayList2.add(lce.D(2, qo6.M0(2131751771, null)));
                qt2 qt2Var = it2Var.F1;
                if (qt2Var.n && qt2Var.l == 1 && qt2Var.j.size() == 1) {
                    arrayList2.add(lce.u(3, qo6.M0(2131751827, null)));
                    qt2Var.c(arrayList2);
                    arrayList2.add(lce.G(5, an.M(14.33f)));
                } else {
                    int i4 = qt2Var.l;
                    if (i4 > 0) {
                        int i5 = qt2Var.p;
                        if (i4 == i5) {
                            G = qo6.M0(2131751818, null);
                        } else {
                            G = qo6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        }
                        if (i5 > 0) {
                            str = Integer.toString(i5);
                        } else {
                            str = null;
                        }
                        int i6 = vs2.b;
                        lce M = lce.M(vs2.class);
                        M.d = 100;
                        M.k = 2131231173;
                        M.m = G;
                        M.o = str;
                        M.C = -66560164762966547L;
                        M.r = true;
                        arrayList2.add(M);
                        arrayList2.add(lce.G(5, an.M(14.33f)));
                    }
                }
                t5f v = kq7.w1(it2Var.a).v(it2Var.n1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (!arrayList6.isEmpty()) {
                    arrayList2.add(lce.u(21, qo6.M0(2131751801, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(mt2.i((pp7) obj3, it2Var));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(lce.G(22, an.M(12.0f)));
                    }
                    arrayList2.add(lce.u(23, qo6.M0(2131751798, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(mt2.i((pp7) obj4, it2Var));
                    }
                    z = true;
                }
                if (!arrayList4.isEmpty()) {
                    if (z) {
                        arrayList2.add(lce.G(24, an.M(12.0f)));
                    }
                    arrayList2.add(lce.u(25, qo6.M0(2131751799, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(mt2.i((pp7) obj5, it2Var));
                    }
                } else {
                    z2 = z;
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(lce.G(26, an.M(12.0f)));
                    }
                    arrayList2.add(lce.u(27, qo6.M0(2131751796, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(mt2.i((pp7) obj6, it2Var));
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                wde wdeVar4 = (wde) obj2;
                int i10 = it2.O1;
                qt2 qt2Var2 = it2Var.F1;
                arrayList7.add(lce.G(99, (int) (an.q.y * 0.35f)));
                arrayList7.add(lce.G(0, an.M(48.0f)));
                if (yg2.w(2, it2Var.o1)) {
                    arrayList7.add(lce.D(1, an.I2(an.S2(qo6.M0(2131751817, null), -1, 0, new zs2(it2Var, (byte) 2), null), true)));
                } else {
                    arrayList7.add(lce.D(1, qo6.M0(2131751816, null)));
                }
                arrayList7.add(lce.j(2, it2Var.E1));
                arrayList7.add(lce.u(3, qo6.G(qt2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                qt2Var2.c(arrayList7);
                return;
        }
    }
}

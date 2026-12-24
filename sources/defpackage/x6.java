package defpackage;

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class x6 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public x6(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        fe7 fe7Var;
        boolean z;
        int i;
        int i2;
        byte b = this.a;
        boolean z2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (t7Var.y() && z2) {
                    if (!t7Var.U) {
                        t7Var.U = true;
                        t7Var.r();
                    } else {
                        return;
                    }
                }
                s6 s6Var = t7Var.c;
                if (s6Var != null) {
                    s6Var.n(((Integer) view.getTag()).intValue());
                    return;
                }
                o7 o7Var = t7Var.Q;
                if (o7Var != null) {
                    o7Var.k(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i3 = ChatActivityEnterView.V7;
                ow1 ow1Var = chatActivityEnterView.o6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView.E1();
                if (!z2 && (fe7Var = chatActivityEnterView.M0) != null) {
                    fe7Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                chatActivityEnterView.n6 = !E1;
                bm.r(ow1Var);
                bm.h3(ow1Var, 500L);
                return;
            case 2:
                u22 u22Var = (u22) obj;
                e eVar = u22Var.k1;
                if (u22Var.Z1 != 0) {
                    u22Var.d3.Q();
                    u22Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                zj8 zj8Var = new zj8(hashMap, arrayList, 0, true, (zv1) eVar);
                g22 g22Var = new g22(u22Var, hashMap, arrayList);
                rj8 rj8Var = zj8Var.a;
                rj8Var.t0 = g22Var;
                rj8 rj8Var2 = zj8Var.b;
                rj8Var2.t0 = g22Var;
                rj8Var.u0 = new pr4(zj8Var, (byte) 25);
                rj8Var2.u0 = new gm3(zj8Var, (byte) 29);
                int i4 = u22Var.W2;
                boolean z3 = u22Var.X2;
                rj8Var.k0(i4, z3);
                rj8Var2.k0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(zj8Var);
                } else {
                    eVar.presentFragment(zj8Var);
                }
                u22Var.dismiss();
                return;
            case 3:
                d1c d1cVar = (d1c) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    qc2 qc2Var = ((qc2[]) d1cVar.b)[i5];
                    pc2 pc2Var = (pc2) qc2Var.d;
                    if (qc2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pc2Var.a(z, true);
                }
                hqa.m1 = z2;
                SharedPreferences.Editor edit = pk7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", hqa.m1);
                edit.apply();
                xw7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                bd6 bd6Var = (bd6) obj;
                if (!z2) {
                    kxb kxbVar = bd6Var.n;
                    if (kxbVar != null && kxbVar.e.h) {
                        int i6 = -bd6Var.N;
                        bd6Var.N = i6;
                        bm.E3(i6, kxbVar, null);
                        return;
                    }
                    kxb kxbVar2 = (kxb) view;
                    boolean z4 = kxbVar2.e.h;
                    kxbVar2.setChecked(!z4);
                    bd6Var.e0(z4);
                    kxb kxbVar3 = bd6Var.n;
                    if (kxbVar3 != null) {
                        if (kxbVar2.e.h) {
                            kxbVar3.setChecked(false);
                            bd6Var.n.setCheckBoxIcon(2131232543);
                            bd6Var.r.setVisibility(8);
                            return;
                        } else if (bd6Var.e == null) {
                            kxbVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                vg8 vg8Var = (vg8) obj;
                boolean z5 = !z2;
                pk7 u1 = pk7.u1(vg8Var.d2);
                if (u1.T3 != z5) {
                    SharedPreferences.Editor edit2 = u1.a4.edit();
                    u1.T3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    u1.getNotificationCenter().k(216, new Object[0]);
                }
                j41 j41Var = new j41(vg8Var.D0, vg8Var.c0);
                if (!z2) {
                    i = 2131743985;
                } else {
                    i = 2131743988;
                }
                String M0 = wi6.M0(i, null);
                if (!z2) {
                    i2 = 2131743986;
                } else {
                    i2 = 2131743989;
                }
                j41Var.I(2131623982, M0, wi6.M0(i2, null)).j();
                qg8 qg8Var = vg8Var.U0;
                if (qg8Var != null) {
                    qg8Var.a();
                    return;
                }
                return;
            default:
                qg8 qg8Var2 = (qg8) obj;
                eh6 eh6Var = eh6.N;
                if (eh6Var != null) {
                    eh6Var.D(!z2);
                }
                qg8 qg8Var3 = qg8Var2.x.U0;
                if (qg8Var3 != null) {
                    qg8Var3.a();
                    return;
                }
                return;
        }
    }
}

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
        yc7 yc7Var;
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
                    o7Var.l(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i3 = ChatActivityEnterView.U7;
                uw1 uw1Var = chatActivityEnterView.o6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean D1 = chatActivityEnterView.D1();
                if (!z2 && (yc7Var = chatActivityEnterView.M0) != null) {
                    yc7Var.f(!D1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                chatActivityEnterView.n6 = !D1;
                bm.r(uw1Var);
                bm.g3(uw1Var, 500L);
                return;
            case 2:
                b32 b32Var = (b32) obj;
                e eVar = b32Var.k1;
                if (b32Var.Z1 != 0) {
                    b32Var.d3.B0();
                    b32Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                ei8 ei8Var = new ei8(hashMap, arrayList, 0, true, (gw1) eVar);
                n22 n22Var = new n22(b32Var, hashMap, arrayList);
                wh8 wh8Var = ei8Var.a;
                wh8Var.t0 = n22Var;
                wh8 wh8Var2 = ei8Var.b;
                wh8Var2.t0 = n22Var;
                wh8Var.u0 = new ul4(ei8Var, (byte) 27);
                wh8Var2.u0 = new vl4(ei8Var, (byte) 26);
                int i4 = b32Var.W2;
                boolean z3 = b32Var.X2;
                wh8Var.l0(i4, z3);
                wh8Var2.l0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(ei8Var);
                } else {
                    eVar.presentFragment(ei8Var);
                }
                b32Var.dismiss();
                return;
            case 3:
                jyb jybVar = (jyb) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    rc2 rc2Var = ((rc2[]) jybVar.b)[i5];
                    qc2 qc2Var = (qc2) rc2Var.d;
                    if (rc2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qc2Var.a(z, true);
                }
                doa.l1 = z2;
                SharedPreferences.Editor edit = ij7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", doa.l1);
                edit.apply();
                ov7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                kc6 kc6Var = (kc6) obj;
                if (!z2) {
                    tub tubVar = kc6Var.n;
                    if (tubVar != null && tubVar.e.h) {
                        int i6 = -kc6Var.N;
                        kc6Var.N = i6;
                        bm.D3(i6, tubVar, null);
                        return;
                    }
                    tub tubVar2 = (tub) view;
                    boolean z4 = tubVar2.e.h;
                    tubVar2.setChecked(!z4);
                    kc6Var.f0(z4);
                    tub tubVar3 = kc6Var.n;
                    if (tubVar3 != null) {
                        if (tubVar2.e.h) {
                            tubVar3.setChecked(false);
                            kc6Var.n.setCheckBoxIcon(2131232539);
                            kc6Var.r.setVisibility(8);
                            return;
                        } else if (kc6Var.e == null) {
                            tubVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                bf8 bf8Var = (bf8) obj;
                boolean z5 = !z2;
                ij7 s1 = ij7.s1(bf8Var.d2);
                if (s1.T3 != z5) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(213, new Object[0]);
                }
                m41 m41Var = new m41(bf8Var.D0, bf8Var.c0);
                if (!z2) {
                    i = 2131744064;
                } else {
                    i = 2131744067;
                }
                String M0 = fi6.M0(i, null);
                if (!z2) {
                    i2 = 2131744065;
                } else {
                    i2 = 2131744068;
                }
                m41Var.I(2131623982, M0, fi6.M0(i2, null)).j();
                we8 we8Var = bf8Var.U0;
                if (we8Var != null) {
                    we8Var.a();
                    return;
                }
                return;
            default:
                we8 we8Var2 = (we8) obj;
                ng6 ng6Var = ng6.N;
                if (ng6Var != null) {
                    ng6Var.D(!z2);
                }
                we8 we8Var3 = we8Var2.x.U0;
                if (we8Var3 != null) {
                    we8Var3.a();
                    return;
                }
                return;
        }
    }
}

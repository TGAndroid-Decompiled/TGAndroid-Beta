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
        bd7 bd7Var;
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
                vw1 vw1Var = chatActivityEnterView.o6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean D1 = chatActivityEnterView.D1();
                if (!z2 && (bd7Var = chatActivityEnterView.M0) != null) {
                    bd7Var.f(!D1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                chatActivityEnterView.n6 = !D1;
                bm.r(vw1Var);
                bm.g3(vw1Var, 500L);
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
                hi8 hi8Var = new hi8(hashMap, arrayList, 0, true, (gw1) eVar);
                n22 n22Var = new n22(b32Var, hashMap, arrayList);
                zh8 zh8Var = hi8Var.a;
                zh8Var.t0 = n22Var;
                zh8 zh8Var2 = hi8Var.b;
                zh8Var2.t0 = n22Var;
                zh8Var.u0 = new wl4(hi8Var, (byte) 27);
                zh8Var2.u0 = new xl4(hi8Var, (byte) 26);
                int i4 = b32Var.W2;
                boolean z3 = b32Var.X2;
                zh8Var.l0(i4, z3);
                zh8Var2.l0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(hi8Var);
                } else {
                    eVar.presentFragment(hi8Var);
                }
                b32Var.dismiss();
                return;
            case 3:
                qyb qybVar = (qyb) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    rc2 rc2Var = ((rc2[]) qybVar.b)[i5];
                    qc2 qc2Var = (qc2) rc2Var.d;
                    if (rc2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qc2Var.a(z, true);
                }
                goa.l1 = z2;
                SharedPreferences.Editor edit = lj7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", goa.l1);
                edit.apply();
                rv7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                mc6 mc6Var = (mc6) obj;
                if (!z2) {
                    avb avbVar = mc6Var.n;
                    if (avbVar != null && avbVar.e.h) {
                        int i6 = -mc6Var.N;
                        mc6Var.N = i6;
                        bm.D3(i6, avbVar, null);
                        return;
                    }
                    avb avbVar2 = (avb) view;
                    boolean z4 = avbVar2.e.h;
                    avbVar2.setChecked(!z4);
                    mc6Var.f0(z4);
                    avb avbVar3 = mc6Var.n;
                    if (avbVar3 != null) {
                        if (avbVar2.e.h) {
                            avbVar3.setChecked(false);
                            mc6Var.n.setCheckBoxIcon(2131232539);
                            mc6Var.r.setVisibility(8);
                            return;
                        } else if (mc6Var.e == null) {
                            avbVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                ef8 ef8Var = (ef8) obj;
                boolean z5 = !z2;
                lj7 s1 = lj7.s1(ef8Var.d2);
                if (s1.T3 != z5) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(213, new Object[0]);
                }
                m41 m41Var = new m41(ef8Var.D0, ef8Var.c0);
                if (!z2) {
                    i = 2131744064;
                } else {
                    i = 2131744067;
                }
                String M0 = hi6.M0(i, null);
                if (!z2) {
                    i2 = 2131744065;
                } else {
                    i2 = 2131744068;
                }
                m41Var.I(2131623982, M0, hi6.M0(i2, null)).j();
                ze8 ze8Var = ef8Var.U0;
                if (ze8Var != null) {
                    ze8Var.a();
                    return;
                }
                return;
            default:
                ze8 ze8Var2 = (ze8) obj;
                pg6 pg6Var = pg6.N;
                if (pg6Var != null) {
                    pg6Var.D(!z2);
                }
                ze8 ze8Var3 = ze8Var2.x.U0;
                if (ze8Var3 != null) {
                    ze8Var3.a();
                    return;
                }
                return;
        }
    }
}

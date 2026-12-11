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
        dc7 dc7Var;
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
                    o7Var.j(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i3 = ChatActivityEnterView.W7;
                uw1 uw1Var = chatActivityEnterView.o6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean D1 = chatActivityEnterView.D1();
                if (!z2 && (dc7Var = chatActivityEnterView.M0) != null) {
                    dc7Var.f(!D1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                chatActivityEnterView.n6 = !D1;
                am.r(uw1Var);
                am.g3(uw1Var, 500L);
                return;
            case 2:
                b32 b32Var = (b32) obj;
                e eVar = b32Var.k1;
                if (b32Var.Z1 != 0) {
                    b32Var.d3.a0();
                    b32Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                dh8 dh8Var = new dh8(hashMap, arrayList, 0, true, (hw1) eVar);
                n22 n22Var = new n22(b32Var, hashMap, arrayList);
                vg8 vg8Var = dh8Var.a;
                vg8Var.t0 = n22Var;
                vg8 vg8Var2 = dh8Var.b;
                vg8Var2.t0 = n22Var;
                vg8Var.u0 = new tf8(dh8Var, (byte) 1);
                vg8Var2.u0 = new fj4(dh8Var, (byte) 27);
                int i4 = b32Var.W2;
                boolean z3 = b32Var.X2;
                vg8Var.l0(i4, z3);
                vg8Var2.l0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(dh8Var);
                } else {
                    eVar.presentFragment(dh8Var);
                }
                b32Var.dismiss();
                return;
            case 3:
                xwb xwbVar = (xwb) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    mc2 mc2Var = ((mc2[]) xwbVar.b)[i5];
                    lc2 lc2Var = (lc2) mc2Var.d;
                    if (mc2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lc2Var.a(z, true);
                }
                uma.k1 = z2;
                SharedPreferences.Editor edit = li7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", uma.k1);
                edit.apply();
                ru7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                ob6 ob6Var = (ob6) obj;
                if (!z2) {
                    ftb ftbVar = ob6Var.n;
                    if (ftbVar != null && ftbVar.e.h) {
                        int i6 = -ob6Var.N;
                        ob6Var.N = i6;
                        am.D3(i6, ftbVar, null);
                        return;
                    }
                    ftb ftbVar2 = (ftb) view;
                    boolean z4 = ftbVar2.e.h;
                    ftbVar2.setChecked(!z4);
                    ob6Var.f0(z4);
                    ftb ftbVar3 = ob6Var.n;
                    if (ftbVar3 != null) {
                        if (ftbVar2.e.h) {
                            ftbVar3.setChecked(false);
                            ob6Var.n.setCheckBoxIcon(2131232539);
                            ob6Var.r.setVisibility(8);
                            return;
                        } else if (ob6Var.e == null) {
                            ftbVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                zd8 zd8Var = (zd8) obj;
                boolean z5 = !z2;
                li7 s1 = li7.s1(zd8Var.c2);
                if (s1.T3 != z5) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(213, new Object[0]);
                }
                m41 m41Var = new m41(zd8Var.C0, zd8Var.b0);
                if (!z2) {
                    i = 2131744080;
                } else {
                    i = 2131744083;
                }
                String M0 = jh6.M0(i, null);
                if (!z2) {
                    i2 = 2131744081;
                } else {
                    i2 = 2131744084;
                }
                m41Var.I(2131623982, M0, jh6.M0(i2, null)).j();
                ud8 ud8Var = zd8Var.T0;
                if (ud8Var != null) {
                    ud8Var.a();
                    return;
                }
                return;
            default:
                ud8 ud8Var2 = (ud8) obj;
                rf6 rf6Var = rf6.N;
                if (rf6Var != null) {
                    rf6Var.D(!z2);
                }
                ud8 ud8Var3 = ud8Var2.x.T0;
                if (ud8Var3 != null) {
                    ud8Var3.a();
                    return;
                }
                return;
        }
    }
}

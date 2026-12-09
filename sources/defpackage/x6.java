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
        pc7 pc7Var;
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
                    s6Var.o(((Integer) view.getTag()).intValue());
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
                int i3 = ChatActivityEnterView.W7;
                xw1 xw1Var = chatActivityEnterView.o6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean D1 = chatActivityEnterView.D1();
                if (!z2 && (pc7Var = chatActivityEnterView.M0) != null) {
                    pc7Var.f(!D1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                chatActivityEnterView.n6 = !D1;
                bm.r(xw1Var);
                bm.g3(xw1Var, 500L);
                return;
            case 2:
                f32 f32Var = (f32) obj;
                e eVar = f32Var.k1;
                if (f32Var.Z1 != 0) {
                    f32Var.d3.H();
                    f32Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                mh8 mh8Var = new mh8(hashMap, arrayList, 0, true, (kw1) eVar);
                r22 r22Var = new r22(f32Var, hashMap, arrayList);
                eh8 eh8Var = mh8Var.a;
                eh8Var.t0 = r22Var;
                eh8 eh8Var2 = mh8Var.b;
                eh8Var2.t0 = r22Var;
                eh8Var.u0 = new wr3(mh8Var, (byte) 28);
                eh8Var2.u0 = new so4(mh8Var, (byte) 25);
                int i4 = f32Var.W2;
                boolean z3 = f32Var.X2;
                eh8Var.k0(i4, z3);
                eh8Var2.k0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(mh8Var);
                } else {
                    eVar.presentFragment(mh8Var);
                }
                f32Var.dismiss();
                return;
            case 3:
                bxb bxbVar = (bxb) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    oc2 oc2Var = ((oc2[]) bxbVar.b)[i5];
                    nc2 nc2Var = (nc2) oc2Var.d;
                    if (oc2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nc2Var.a(z, true);
                }
                bna.k1 = z2;
                SharedPreferences.Editor edit = xi7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", bna.k1);
                edit.apply();
                dv7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                pb6 pb6Var = (pb6) obj;
                if (!z2) {
                    ktb ktbVar = pb6Var.n;
                    if (ktbVar != null && ktbVar.e.h) {
                        int i6 = -pb6Var.N;
                        pb6Var.N = i6;
                        bm.D3(i6, ktbVar, null);
                        return;
                    }
                    ktb ktbVar2 = (ktb) view;
                    boolean z4 = ktbVar2.e.h;
                    ktbVar2.setChecked(!z4);
                    pb6Var.e0(z4);
                    ktb ktbVar3 = pb6Var.n;
                    if (ktbVar3 != null) {
                        if (ktbVar2.e.h) {
                            ktbVar3.setChecked(false);
                            pb6Var.n.setCheckBoxIcon(2131232539);
                            pb6Var.r.setVisibility(8);
                            return;
                        } else if (pb6Var.e == null) {
                            ktbVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                ie8 ie8Var = (ie8) obj;
                boolean z5 = !z2;
                xi7 s1 = xi7.s1(ie8Var.c2);
                if (s1.T3 != z5) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(213, new Object[0]);
                }
                m41 m41Var = new m41(ie8Var.C0, ie8Var.b0);
                if (!z2) {
                    i = 2131744094;
                } else {
                    i = 2131744097;
                }
                String M0 = kh6.M0(i, null);
                if (!z2) {
                    i2 = 2131744095;
                } else {
                    i2 = 2131744098;
                }
                m41Var.I(2131623982, M0, kh6.M0(i2, null)).j();
                de8 de8Var = ie8Var.T0;
                if (de8Var != null) {
                    de8Var.a();
                    return;
                }
                return;
            default:
                de8 de8Var2 = (de8) obj;
                sf6 sf6Var = sf6.N;
                if (sf6Var != null) {
                    sf6Var.D(!z2);
                }
                de8 de8Var3 = de8Var2.x.T0;
                if (de8Var3 != null) {
                    de8Var3.a();
                    return;
                }
                return;
        }
    }
}

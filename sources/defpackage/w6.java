package defpackage;

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class w6 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public w6(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        be7 be7Var;
        boolean z;
        int i;
        int i2;
        byte b = this.a;
        boolean z2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                r7 r7Var = (r7) obj;
                if (r7Var.z() && z2) {
                    if (!r7Var.a0) {
                        r7Var.a0 = true;
                        r7Var.r();
                    } else {
                        return;
                    }
                }
                r6 r6Var = r7Var.c;
                if (r6Var != null) {
                    r6Var.n(((Integer) view.getTag()).intValue());
                    return;
                }
                m7 m7Var = r7Var.T;
                if (m7Var != null) {
                    m7Var.h(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.s9;
                lw1 lw1Var = chatActivityEnterView.r6;
                chatActivityEnterView.Q0 = System.currentTimeMillis();
                boolean K1 = chatActivityEnterView.K1();
                if (!z2 && (be7Var = chatActivityEnterView.P0) != null) {
                    be7Var.f(!K1);
                    chatActivityEnterView.P0 = null;
                    return;
                }
                chatActivityEnterView.q6 = !K1;
                nm.r(lw1Var);
                nm.i3(lw1Var, 500L);
                return;
            case 2:
                w22 w22Var = (w22) obj;
                e eVar = w22Var.n1;
                if (w22Var.c2 != 0) {
                    w22Var.g3.o0();
                    w22Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                sj8 sj8Var = new sj8(hashMap, arrayList, 0, true, (yv1) eVar);
                tm4 tm4Var = new tm4(w22Var, hashMap, arrayList, (byte) 5);
                kj8 kj8Var = sj8Var.a;
                kj8Var.w0 = tm4Var;
                kj8 kj8Var2 = sj8Var.b;
                kj8Var2.w0 = tm4Var;
                kj8Var.x0 = new xa8(sj8Var, (byte) 4);
                kj8Var2.x0 = new nk4(sj8Var);
                int i3 = w22Var.Z2;
                boolean z3 = w22Var.a3;
                kj8Var.s0(i3, z3);
                kj8Var2.s0(i3, z3);
                if (z2) {
                    eVar.showAsSheet(sj8Var);
                } else {
                    eVar.presentFragment(sj8Var);
                }
                w22Var.dismiss();
                return;
            case 3:
                mme mmeVar = (mme) obj;
                for (int i4 = 0; i4 < 2; i4++) {
                    gc2 gc2Var = ((gc2[]) mmeVar.b)[i4];
                    fc2 fc2Var = (fc2) gc2Var.d;
                    if (gc2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    fc2Var.a(z, true);
                }
                apa.l1 = z2;
                SharedPreferences.Editor edit = mk7.g1().edit();
                edit.putBoolean("useThreeLinesLayout", apa.l1);
                edit.apply();
                ex7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                wc6 wc6Var = (wc6) obj;
                if (!z2) {
                    tie tieVar = wc6Var.n;
                    if (tieVar != null && tieVar.e.h) {
                        int i5 = -wc6Var.Q;
                        wc6Var.Q = i5;
                        nm.F3(i5, tieVar, null);
                        return;
                    }
                    tie tieVar2 = (tie) view;
                    boolean z4 = tieVar2.e.h;
                    tieVar2.setChecked(!z4);
                    wc6Var.m0(z4);
                    tie tieVar3 = wc6Var.n;
                    if (tieVar3 != null) {
                        if (tieVar2.e.h) {
                            tieVar3.setChecked(false);
                            wc6Var.n.setCheckBoxIcon(2131232544);
                            wc6Var.r.setVisibility(8);
                            return;
                        } else if (wc6Var.e == null) {
                            tieVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                tg8 tg8Var = (tg8) obj;
                boolean z5 = !z2;
                mk7 w1 = mk7.w1(tg8Var.g2);
                if (w1.W3 != z5) {
                    SharedPreferences.Editor edit2 = w1.d4.edit();
                    w1.W3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    w1.getNotificationCenter().k(216, new Object[0]);
                }
                v41 v41Var = new v41(tg8Var.G0, tg8Var.f0);
                if (!z2) {
                    i = 2131743923;
                } else {
                    i = 2131743926;
                }
                String M0 = fj6.M0(i, null);
                if (!z2) {
                    i2 = 2131743924;
                } else {
                    i2 = 2131743927;
                }
                v41Var.I(2131623982, M0, fj6.M0(i2, null)).j();
                og8 og8Var = tg8Var.X0;
                if (og8Var != null) {
                    og8Var.a();
                    return;
                }
                return;
            default:
                og8 og8Var2 = (og8) obj;
                wg6 wg6Var = wg6.Q;
                if (wg6Var != null) {
                    wg6Var.D(!z2);
                }
                og8 og8Var3 = og8Var2.x.X0;
                if (og8Var3 != null) {
                    og8Var3.a();
                    return;
                }
                return;
        }
    }
}

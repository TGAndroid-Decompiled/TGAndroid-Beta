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
        qj7 qj7Var;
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
                    if (!t7Var.a0) {
                        t7Var.a0 = true;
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
                o7 o7Var = t7Var.T;
                if (o7Var != null) {
                    o7Var.h(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.s9;
                ky1 ky1Var = chatActivityEnterView.r6;
                chatActivityEnterView.Q0 = System.currentTimeMillis();
                boolean K1 = chatActivityEnterView.K1();
                if (!z2 && (qj7Var = chatActivityEnterView.P0) != null) {
                    qj7Var.f(!K1);
                    chatActivityEnterView.P0 = null;
                    return;
                }
                chatActivityEnterView.q6 = !K1;
                cn.r(ky1Var);
                cn.h3(ky1Var, 500L);
                return;
            case 2:
                y42 y42Var = (y42) obj;
                e eVar = y42Var.n1;
                if (y42Var.c2 != 0) {
                    y42Var.g3.g0();
                    y42Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                op8 op8Var = new op8(hashMap, arrayList, 0, true, (wx1) eVar);
                k42 k42Var = new k42(y42Var, hashMap, arrayList);
                gp8 gp8Var = op8Var.a;
                gp8Var.w0 = k42Var;
                gp8 gp8Var2 = op8Var.b;
                gp8Var2.w0 = k42Var;
                gp8Var.x0 = new mo4(op8Var, (byte) 26);
                gp8Var2.x0 = new ap8(op8Var, (byte) 1);
                int i3 = y42Var.Z2;
                boolean z3 = y42Var.a3;
                gp8Var.r0(i3, z3);
                gp8Var2.r0(i3, z3);
                if (z2) {
                    eVar.showAsSheet(op8Var);
                } else {
                    eVar.presentFragment(op8Var);
                }
                y42Var.dismiss();
                return;
            case 3:
                r7c r7cVar = (r7c) obj;
                for (int i4 = 0; i4 < 2; i4++) {
                    ue2 ue2Var = ((ue2[]) r7cVar.b)[i4];
                    te2 te2Var = (te2) ue2Var.d;
                    if (ue2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    te2Var.a(z, true);
                }
                xwa.l1 = z2;
                SharedPreferences.Editor edit = cq7.g1().edit();
                edit.putBoolean("useThreeLinesLayout", xwa.l1);
                edit.apply();
                v28.e().k(3, Boolean.TRUE);
                return;
            case 4:
                aj6 aj6Var = (aj6) obj;
                if (!z2) {
                    a4c a4cVar = aj6Var.n;
                    if (a4cVar != null && a4cVar.e.h) {
                        int i5 = -aj6Var.Q;
                        aj6Var.Q = i5;
                        cn.E3(i5, a4cVar, null);
                        return;
                    }
                    a4c a4cVar2 = (a4c) view;
                    boolean z4 = a4cVar2.e.h;
                    a4cVar2.setChecked(!z4);
                    aj6Var.l0(z4);
                    a4c a4cVar3 = aj6Var.n;
                    if (a4cVar3 != null) {
                        if (a4cVar2.e.h) {
                            a4cVar3.setChecked(false);
                            aj6Var.n.setCheckBoxIcon(2131232544);
                            aj6Var.r.setVisibility(8);
                            return;
                        } else if (aj6Var.e == null) {
                            a4cVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                jm8 jm8Var = (jm8) obj;
                boolean z5 = !z2;
                cq7 w1 = cq7.w1(jm8Var.g2);
                if (w1.W3 != z5) {
                    SharedPreferences.Editor edit2 = w1.d4.edit();
                    w1.W3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    w1.getNotificationCenter().k(216, new Object[0]);
                }
                b61 b61Var = new b61(jm8Var.G0, jm8Var.f0);
                if (!z2) {
                    i = 2131743957;
                } else {
                    i = 2131743960;
                }
                String M0 = uo6.M0(i, null);
                if (!z2) {
                    i2 = 2131743958;
                } else {
                    i2 = 2131743961;
                }
                b61Var.I(2131623982, M0, uo6.M0(i2, null)).j();
                em8 em8Var = jm8Var.X0;
                if (em8Var != null) {
                    em8Var.a();
                    return;
                }
                return;
            default:
                em8 em8Var2 = (em8) obj;
                cn6 cn6Var = cn6.Q;
                if (cn6Var != null) {
                    cn6Var.D(!z2);
                }
                em8 em8Var3 = em8Var2.x.X0;
                if (em8Var3 != null) {
                    em8Var3.a();
                    return;
                }
                return;
        }
    }
}

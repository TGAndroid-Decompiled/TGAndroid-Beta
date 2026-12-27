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
        vj7 vj7Var;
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
                    o7Var.l(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.s9;
                fy1 fy1Var = chatActivityEnterView.r6;
                chatActivityEnterView.Q0 = System.currentTimeMillis();
                boolean K1 = chatActivityEnterView.K1();
                if (!z2 && (vj7Var = chatActivityEnterView.P0) != null) {
                    vj7Var.f(!K1);
                    chatActivityEnterView.P0 = null;
                    return;
                }
                chatActivityEnterView.q6 = !K1;
                an.r(fy1Var);
                an.i3(fy1Var, 500L);
                return;
            case 2:
                t42 t42Var = (t42) obj;
                e eVar = t42Var.n1;
                if (t42Var.c2 != 0) {
                    t42Var.g3.N();
                    t42Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                jq8 jq8Var = new jq8(hashMap, arrayList, 0, true, (rx1) eVar);
                f42 f42Var = new f42(t42Var, hashMap, arrayList);
                bq8 bq8Var = jq8Var.a;
                bq8Var.w0 = f42Var;
                bq8 bq8Var2 = jq8Var.b;
                bq8Var2.w0 = f42Var;
                bq8Var.x0 = new zl8(jq8Var, (byte) 2);
                bq8Var2.x0 = new bl3(jq8Var, (byte) 29);
                int i3 = t42Var.Z2;
                boolean z3 = t42Var.a3;
                bq8Var.s0(i3, z3);
                bq8Var2.s0(i3, z3);
                if (z2) {
                    eVar.showAsSheet(jq8Var);
                } else {
                    eVar.presentFragment(jq8Var);
                }
                t42Var.dismiss();
                return;
            case 3:
                csd csdVar = (csd) obj;
                for (int i4 = 0; i4 < 2; i4++) {
                    ne2 ne2Var = ((ne2[]) csdVar.b)[i4];
                    me2 me2Var = (me2) ne2Var.d;
                    if (ne2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    me2Var.a(z, true);
                }
                pxa.l1 = z2;
                SharedPreferences.Editor edit = kq7.g1().edit();
                edit.putBoolean("useThreeLinesLayout", pxa.l1);
                edit.apply();
                e38.e().k(3, Boolean.TRUE);
                return;
            case 4:
                wi6 wi6Var = (wi6) obj;
                if (!z2) {
                    lod lodVar = wi6Var.n;
                    if (lodVar != null && lodVar.e.h) {
                        int i5 = -wi6Var.Q;
                        wi6Var.Q = i5;
                        an.F3(i5, lodVar, null);
                        return;
                    }
                    lod lodVar2 = (lod) view;
                    boolean z4 = lodVar2.e.h;
                    lodVar2.setChecked(!z4);
                    wi6Var.m0(z4);
                    lod lodVar3 = wi6Var.n;
                    if (lodVar3 != null) {
                        if (lodVar2.e.h) {
                            lodVar3.setChecked(false);
                            wi6Var.n.setCheckBoxIcon(2131232544);
                            wi6Var.r.setVisibility(8);
                            return;
                        } else if (wi6Var.e == null) {
                            lodVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                fn8 fn8Var = (fn8) obj;
                boolean z5 = !z2;
                kq7 w1 = kq7.w1(fn8Var.g2);
                if (w1.W3 != z5) {
                    SharedPreferences.Editor edit2 = w1.d4.edit();
                    w1.W3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    w1.getNotificationCenter().k(216, new Object[0]);
                }
                x51 x51Var = new x51(fn8Var.G0, fn8Var.f0);
                if (!z2) {
                    i = 2131743957;
                } else {
                    i = 2131743960;
                }
                String M0 = qo6.M0(i, null);
                if (!z2) {
                    i2 = 2131743958;
                } else {
                    i2 = 2131743961;
                }
                x51Var.I(2131623982, M0, qo6.M0(i2, null)).j();
                an8 an8Var = fn8Var.X0;
                if (an8Var != null) {
                    an8Var.a();
                    return;
                }
                return;
            default:
                an8 an8Var2 = (an8) obj;
                ym6 ym6Var = ym6.Q;
                if (ym6Var != null) {
                    ym6Var.D(!z2);
                }
                an8 an8Var3 = an8Var2.x.X0;
                if (an8Var3 != null) {
                    an8Var3.a();
                    return;
                }
                return;
        }
    }
}

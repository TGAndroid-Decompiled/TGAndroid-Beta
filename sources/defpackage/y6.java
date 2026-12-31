package defpackage;

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class y6 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public y6(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        w97 w97Var;
        boolean z;
        int i;
        int i2;
        byte b = this.a;
        boolean z2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (t7Var.z() && z2) {
                    if (!t7Var.a0) {
                        t7Var.a0 = true;
                        t7Var.r();
                    } else {
                        return;
                    }
                }
                t6 t6Var = t7Var.c;
                if (t6Var != null) {
                    t6Var.n(((Integer) view.getTag()).intValue());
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
                jv1 jv1Var = chatActivityEnterView.r6;
                chatActivityEnterView.Q0 = System.currentTimeMillis();
                boolean L1 = chatActivityEnterView.L1();
                if (!z2 && (w97Var = chatActivityEnterView.P0) != null) {
                    w97Var.f(!L1);
                    chatActivityEnterView.P0 = null;
                    return;
                }
                chatActivityEnterView.q6 = !L1;
                pm.r(jv1Var);
                pm.i3(jv1Var, 500L);
                return;
            case 2:
                s12 s12Var = (s12) obj;
                e eVar = s12Var.n1;
                if (s12Var.c2 != 0) {
                    s12Var.g3.n0();
                    s12Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                xe8 xe8Var = new xe8(hashMap, arrayList, 0, true, (wu1) eVar);
                gk4 gk4Var = new gk4(s12Var, hashMap, arrayList, (byte) 5);
                pe8 pe8Var = xe8Var.a;
                pe8Var.w0 = gk4Var;
                pe8 pe8Var2 = xe8Var.b;
                pe8Var2.w0 = gk4Var;
                pe8Var.x0 = new je8(xe8Var, (byte) 1);
                pe8Var2.x0 = new g88(xe8Var, (byte) 4);
                int i3 = s12Var.Z2;
                boolean z3 = s12Var.a3;
                pe8Var.r0(i3, z3);
                pe8Var2.r0(i3, z3);
                if (z2) {
                    eVar.showAsSheet(xe8Var);
                } else {
                    eVar.presentFragment(xe8Var);
                }
                s12Var.dismiss();
                return;
            case 3:
                nve nveVar = (nve) obj;
                for (int i4 = 0; i4 < 2; i4++) {
                    ya2 ya2Var = ((ya2[]) nveVar.b)[i4];
                    xa2 xa2Var = (xa2) ya2Var.d;
                    if (ya2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xa2Var.a(z, true);
                }
                oia.l1 = z2;
                SharedPreferences.Editor edit = gg7.g1().edit();
                edit.putBoolean("useThreeLinesLayout", oia.l1);
                edit.apply();
                ws7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                i96 i96Var = (i96) obj;
                if (!z2) {
                    vre vreVar = i96Var.n;
                    if (vreVar != null && vreVar.e.h) {
                        int i5 = -i96Var.Q;
                        i96Var.Q = i5;
                        pm.F3(i5, vreVar, null);
                        return;
                    }
                    vre vreVar2 = (vre) view;
                    boolean z4 = vreVar2.e.h;
                    vreVar2.setChecked(!z4);
                    i96Var.l0(z4);
                    vre vreVar3 = i96Var.n;
                    if (vreVar3 != null) {
                        if (vreVar2.e.h) {
                            vreVar3.setChecked(false);
                            i96Var.n.setCheckBoxIcon(2131232544);
                            i96Var.r.setVisibility(8);
                            return;
                        } else if (i96Var.e == null) {
                            vreVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                xb8 xb8Var = (xb8) obj;
                boolean z5 = !z2;
                gg7 w1 = gg7.w1(xb8Var.g2);
                if (w1.W3 != z5) {
                    SharedPreferences.Editor edit2 = w1.d4.edit();
                    w1.W3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    w1.getNotificationCenter().k(216, new Object[0]);
                }
                j41 j41Var = new j41(xb8Var.G0, xb8Var.f0);
                if (!z2) {
                    i = 2131743921;
                } else {
                    i = 2131743924;
                }
                String M0 = rf6.M0(i, null);
                if (!z2) {
                    i2 = 2131743922;
                } else {
                    i2 = 2131743925;
                }
                j41Var.I(2131623982, M0, rf6.M0(i2, null)).j();
                sb8 sb8Var = xb8Var.X0;
                if (sb8Var != null) {
                    sb8Var.a();
                    return;
                }
                return;
            default:
                sb8 sb8Var2 = (sb8) obj;
                id6 id6Var = id6.Q;
                if (id6Var != null) {
                    id6Var.D(!z2);
                }
                sb8 sb8Var3 = sb8Var2.x.X0;
                if (sb8Var3 != null) {
                    sb8Var3.a();
                    return;
                }
                return;
        }
    }
}

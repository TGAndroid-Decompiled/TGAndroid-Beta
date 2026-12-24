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
        fk7 fk7Var;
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
                my1 my1Var = chatActivityEnterView.r6;
                chatActivityEnterView.Q0 = System.currentTimeMillis();
                boolean K1 = chatActivityEnterView.K1();
                if (!z2 && (fk7Var = chatActivityEnterView.P0) != null) {
                    fk7Var.f(!K1);
                    chatActivityEnterView.P0 = null;
                    return;
                }
                chatActivityEnterView.q6 = !K1;
                cn.r(my1Var);
                cn.h3(my1Var, 500L);
                return;
            case 2:
                a52 a52Var = (a52) obj;
                e eVar = a52Var.n1;
                if (a52Var.c2 != 0) {
                    a52Var.g3.h0();
                    a52Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                oq8 oq8Var = new oq8(hashMap, arrayList, 0, true, (yx1) eVar);
                m42 m42Var = new m42(a52Var, hashMap, arrayList);
                gq8 gq8Var = oq8Var.a;
                gq8Var.w0 = m42Var;
                gq8 gq8Var2 = oq8Var.b;
                gq8Var2.w0 = m42Var;
                gq8Var.x0 = new oo4(oq8Var, (byte) 26);
                gq8Var2.x0 = new zp8(oq8Var, (byte) 1);
                int i3 = a52Var.Z2;
                boolean z3 = a52Var.a3;
                gq8Var.r0(i3, z3);
                gq8Var2.r0(i3, z3);
                if (z2) {
                    eVar.showAsSheet(oq8Var);
                } else {
                    eVar.presentFragment(oq8Var);
                }
                a52Var.dismiss();
                return;
            case 3:
                z8c z8cVar = (z8c) obj;
                for (int i4 = 0; i4 < 2; i4++) {
                    ve2 ve2Var = ((ve2[]) z8cVar.b)[i4];
                    ue2 ue2Var = (ue2) ve2Var.d;
                    if (ve2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ue2Var.a(z, true);
                }
                yxa.l1 = z2;
                SharedPreferences.Editor edit = pq7.f1().edit();
                edit.putBoolean("useThreeLinesLayout", yxa.l1);
                edit.apply();
                j38.e().k(3, Boolean.TRUE);
                return;
            case 4:
                cj6 cj6Var = (cj6) obj;
                if (!z2) {
                    g5c g5cVar = cj6Var.n;
                    if (g5cVar != null && g5cVar.e.h) {
                        int i5 = -cj6Var.Q;
                        cj6Var.Q = i5;
                        cn.E3(i5, g5cVar, null);
                        return;
                    }
                    g5c g5cVar2 = (g5c) view;
                    boolean z4 = g5cVar2.e.h;
                    g5cVar2.setChecked(!z4);
                    cj6Var.l0(z4);
                    g5c g5cVar3 = cj6Var.n;
                    if (g5cVar3 != null) {
                        if (g5cVar2.e.h) {
                            g5cVar3.setChecked(false);
                            cj6Var.n.setCheckBoxIcon(2131232544);
                            cj6Var.r.setVisibility(8);
                            return;
                        } else if (cj6Var.e == null) {
                            g5cVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                jn8 jn8Var = (jn8) obj;
                boolean z5 = !z2;
                pq7 v1 = pq7.v1(jn8Var.g2);
                if (v1.W3 != z5) {
                    SharedPreferences.Editor edit2 = v1.d4.edit();
                    v1.W3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    v1.getNotificationCenter().k(216, new Object[0]);
                }
                d61 d61Var = new d61(jn8Var.G0, jn8Var.f0);
                if (!z2) {
                    i = 2131743954;
                } else {
                    i = 2131743957;
                }
                String M0 = xo6.M0(i, null);
                if (!z2) {
                    i2 = 2131743955;
                } else {
                    i2 = 2131743958;
                }
                d61Var.I(2131623982, M0, xo6.M0(i2, null)).j();
                en8 en8Var = jn8Var.X0;
                if (en8Var != null) {
                    en8Var.a();
                    return;
                }
                return;
            default:
                en8 en8Var2 = (en8) obj;
                fn6 fn6Var = fn6.Q;
                if (fn6Var != null) {
                    fn6Var.D(!z2);
                }
                en8 en8Var3 = en8Var2.x.X0;
                if (en8Var3 != null) {
                    en8Var3.a();
                    return;
                }
                return;
        }
    }
}

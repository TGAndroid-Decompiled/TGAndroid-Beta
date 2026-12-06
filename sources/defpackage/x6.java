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
        kb7 kb7Var;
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
                    o7Var.g(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i3 = ChatActivityEnterView.W7;
                tw1 tw1Var = chatActivityEnterView.o6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean D1 = chatActivityEnterView.D1();
                if (!z2 && (kb7Var = chatActivityEnterView.M0) != null) {
                    kb7Var.f(!D1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                chatActivityEnterView.n6 = !D1;
                ul.r(tw1Var);
                ul.f3(tw1Var, 500L);
                return;
            case 2:
                b32 b32Var = (b32) obj;
                e eVar = b32Var.k1;
                if (b32Var.Z1 != 0) {
                    b32Var.d3.Q();
                    b32Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                hg8 hg8Var = new hg8(hashMap, arrayList, 0, true, (gw1) eVar);
                n22 n22Var = new n22(b32Var, hashMap, arrayList);
                zf8 zf8Var = hg8Var.a;
                zf8Var.t0 = n22Var;
                zf8 zf8Var2 = hg8Var.b;
                zf8Var2.t0 = n22Var;
                zf8Var.u0 = new kt4(hg8Var, (byte) 23);
                zf8Var2.u0 = new xu4(hg8Var, (byte) 22);
                int i4 = b32Var.W2;
                boolean z3 = b32Var.X2;
                zf8Var.k0(i4, z3);
                zf8Var2.k0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(hg8Var);
                } else {
                    eVar.presentFragment(hg8Var);
                }
                b32Var.dismiss();
                return;
            case 3:
                gwb gwbVar = (gwb) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    jc2 jc2Var = ((jc2[]) gwbVar.b)[i5];
                    ic2 ic2Var = (ic2) jc2Var.d;
                    if (jc2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ic2Var.a(z, true);
                }
                fma.k1 = z2;
                SharedPreferences.Editor edit = qh7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", fma.k1);
                edit.apply();
                yt7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                ja6 ja6Var = (ja6) obj;
                if (!z2) {
                    osb osbVar = ja6Var.n;
                    if (osbVar != null && osbVar.e.h) {
                        int i6 = -ja6Var.N;
                        ja6Var.N = i6;
                        ul.C3(i6, osbVar, null);
                        return;
                    }
                    osb osbVar2 = (osb) view;
                    boolean z4 = osbVar2.e.h;
                    osbVar2.setChecked(!z4);
                    ja6Var.e0(z4);
                    osb osbVar3 = ja6Var.n;
                    if (osbVar3 != null) {
                        if (osbVar2.e.h) {
                            osbVar3.setChecked(false);
                            ja6Var.n.setCheckBoxIcon(2131232537);
                            ja6Var.r.setVisibility(8);
                            return;
                        } else if (ja6Var.e == null) {
                            osbVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                dd8 dd8Var = (dd8) obj;
                boolean z5 = !z2;
                qh7 s1 = qh7.s1(dd8Var.c2);
                if (s1.T3 != z5) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(213, new Object[0]);
                }
                h41 h41Var = new h41(dd8Var.C0, dd8Var.b0);
                if (!z2) {
                    i = 2131744103;
                } else {
                    i = 2131744106;
                }
                String M0 = fg6.M0(i, null);
                if (!z2) {
                    i2 = 2131744104;
                } else {
                    i2 = 2131744107;
                }
                h41Var.I(2131623982, M0, fg6.M0(i2, null)).j();
                yc8 yc8Var = dd8Var.T0;
                if (yc8Var != null) {
                    yc8Var.a();
                    return;
                }
                return;
            default:
                yc8 yc8Var2 = (yc8) obj;
                ne6 ne6Var = ne6.N;
                if (ne6Var != null) {
                    ne6Var.D(!z2);
                }
                yc8 yc8Var3 = yc8Var2.x.T0;
                if (yc8Var3 != null) {
                    yc8Var3.a();
                    return;
                }
                return;
        }
    }
}

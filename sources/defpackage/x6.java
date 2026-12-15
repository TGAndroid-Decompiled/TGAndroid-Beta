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
        ed7 ed7Var;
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
                if (!z2 && (ed7Var = chatActivityEnterView.M0) != null) {
                    ed7Var.f(!D1);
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
                ki8 ki8Var = new ki8(hashMap, arrayList, 0, true, (gw1) eVar);
                n22 n22Var = new n22(b32Var, hashMap, arrayList);
                ci8 ci8Var = ki8Var.a;
                ci8Var.t0 = n22Var;
                ci8 ci8Var2 = ki8Var.b;
                ci8Var2.t0 = n22Var;
                ci8Var.u0 = new xl4(ki8Var, (byte) 27);
                ci8Var2.u0 = new yl4(ki8Var, (byte) 26);
                int i4 = b32Var.W2;
                boolean z3 = b32Var.X2;
                ci8Var.l0(i4, z3);
                ci8Var2.l0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(ki8Var);
                } else {
                    eVar.presentFragment(ki8Var);
                }
                b32Var.dismiss();
                return;
            case 3:
                uyb uybVar = (uyb) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    rc2 rc2Var = ((rc2[]) uybVar.b)[i5];
                    qc2 qc2Var = (qc2) rc2Var.d;
                    if (rc2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qc2Var.a(z, true);
                }
                joa.l1 = z2;
                SharedPreferences.Editor edit = oj7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", joa.l1);
                edit.apply();
                uv7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                pc6 pc6Var = (pc6) obj;
                if (!z2) {
                    evb evbVar = pc6Var.n;
                    if (evbVar != null && evbVar.e.h) {
                        int i6 = -pc6Var.N;
                        pc6Var.N = i6;
                        bm.D3(i6, evbVar, null);
                        return;
                    }
                    evb evbVar2 = (evb) view;
                    boolean z4 = evbVar2.e.h;
                    evbVar2.setChecked(!z4);
                    pc6Var.f0(z4);
                    evb evbVar3 = pc6Var.n;
                    if (evbVar3 != null) {
                        if (evbVar2.e.h) {
                            evbVar3.setChecked(false);
                            pc6Var.n.setCheckBoxIcon(2131232539);
                            pc6Var.r.setVisibility(8);
                            return;
                        } else if (pc6Var.e == null) {
                            evbVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                hf8 hf8Var = (hf8) obj;
                boolean z5 = !z2;
                oj7 s1 = oj7.s1(hf8Var.d2);
                if (s1.T3 != z5) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(213, new Object[0]);
                }
                m41 m41Var = new m41(hf8Var.D0, hf8Var.c0);
                if (!z2) {
                    i = 2131744064;
                } else {
                    i = 2131744067;
                }
                String M0 = ki6.M0(i, null);
                if (!z2) {
                    i2 = 2131744065;
                } else {
                    i2 = 2131744068;
                }
                m41Var.I(2131623982, M0, ki6.M0(i2, null)).j();
                cf8 cf8Var = hf8Var.U0;
                if (cf8Var != null) {
                    cf8Var.a();
                    return;
                }
                return;
            default:
                cf8 cf8Var2 = (cf8) obj;
                sg6 sg6Var = sg6.N;
                if (sg6Var != null) {
                    sg6Var.D(!z2);
                }
                cf8 cf8Var3 = cf8Var2.x.U0;
                if (cf8Var3 != null) {
                    cf8Var3.a();
                    return;
                }
                return;
        }
    }
}

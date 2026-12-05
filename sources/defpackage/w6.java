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

    public w6(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onClick(View view) {
        eb7 eb7Var;
        boolean z;
        int i;
        int i2;
        byte b = this.a;
        boolean z2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                s7 s7Var = (s7) obj;
                if (s7Var.y() && z2) {
                    if (!s7Var.U) {
                        s7Var.U = true;
                        s7Var.r();
                    } else {
                        return;
                    }
                }
                r6 r6Var = s7Var.c;
                if (r6Var != null) {
                    r6Var.o(((Integer) view.getTag()).intValue());
                    return;
                }
                n7 n7Var = s7Var.Q;
                if (n7Var != null) {
                    n7Var.h(((Integer) view.getTag()).intValue());
                    return;
                }
                return;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i3 = ChatActivityEnterView.Y7;
                ow1 ow1Var = chatActivityEnterView.q6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean D1 = chatActivityEnterView.D1();
                if (!z2 && (eb7Var = chatActivityEnterView.M0) != null) {
                    eb7Var.f(!D1);
                    chatActivityEnterView.M0 = null;
                    return;
                }
                chatActivityEnterView.p6 = !D1;
                pl.r(ow1Var);
                pl.f3(ow1Var, 500L);
                return;
            case 2:
                w22 w22Var = (w22) obj;
                e eVar = w22Var.k1;
                if (w22Var.Z1 != 0) {
                    w22Var.d3.L();
                    w22Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                ag8 ag8Var = new ag8(hashMap, arrayList, 0, true, (bw1) eVar);
                i22 i22Var = new i22(w22Var, hashMap, arrayList);
                sf8 sf8Var = ag8Var.a;
                sf8Var.t0 = i22Var;
                sf8 sf8Var2 = ag8Var.b;
                sf8Var2.t0 = i22Var;
                sf8Var.u0 = new yi4(ag8Var, (byte) 27);
                sf8Var2.u0 = new qj4(ag8Var, (byte) 25);
                int i4 = w22Var.W2;
                boolean z3 = w22Var.X2;
                sf8Var.k0(i4, z3);
                sf8Var2.k0(i4, z3);
                if (z2) {
                    eVar.showAsSheet(ag8Var);
                } else {
                    eVar.presentFragment(ag8Var);
                }
                w22Var.dismiss();
                return;
            case 3:
                zvb zvbVar = (zvb) obj;
                for (int i5 = 0; i5 < 2; i5++) {
                    ec2 ec2Var = ((ec2[]) zvbVar.b)[i5];
                    dc2 dc2Var = (dc2) ec2Var.d;
                    if (ec2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dc2Var.a(z, true);
                }
                tla.k1 = z2;
                SharedPreferences.Editor edit = kh7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", tla.k1);
                edit.apply();
                rt7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                ea6 ea6Var = (ea6) obj;
                if (!z2) {
                    hsb hsbVar = ea6Var.n;
                    if (hsbVar != null && hsbVar.e.h) {
                        int i6 = -ea6Var.N;
                        ea6Var.N = i6;
                        pl.C3(i6, hsbVar, null);
                        return;
                    }
                    hsb hsbVar2 = (hsb) view;
                    boolean z4 = hsbVar2.e.h;
                    hsbVar2.setChecked(!z4);
                    ea6Var.e0(z4);
                    hsb hsbVar3 = ea6Var.n;
                    if (hsbVar3 != null) {
                        if (hsbVar2.e.h) {
                            hsbVar3.setChecked(false);
                            ea6Var.n.setCheckBoxIcon(2131232537);
                            ea6Var.r.setVisibility(8);
                            return;
                        } else if (ea6Var.e == null) {
                            hsbVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                wc8 wc8Var = (wc8) obj;
                boolean z5 = !z2;
                kh7 s1 = kh7.s1(wc8Var.w2);
                if (s1.T3 != z5) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    s1.getNotificationCenter().k(213, new Object[0]);
                }
                c41 c41Var = new c41(wc8Var.W0, wc8Var.v0);
                if (!z2) {
                    i = 2131744102;
                } else {
                    i = 2131744105;
                }
                String M0 = ag6.M0(i, null);
                if (!z2) {
                    i2 = 2131744103;
                } else {
                    i2 = 2131744106;
                }
                c41Var.I(2131623982, M0, ag6.M0(i2, null)).j();
                rc8 rc8Var = wc8Var.n1;
                if (rc8Var != null) {
                    rc8Var.a();
                    return;
                }
                return;
            default:
                rc8 rc8Var2 = (rc8) obj;
                ie6 ie6Var = ie6.N;
                if (ie6Var != null) {
                    ie6Var.D(!z2);
                }
                rc8 rc8Var3 = rc8Var2.x.n1;
                if (rc8Var3 != null) {
                    rc8Var3.a();
                    return;
                }
                return;
        }
    }
}

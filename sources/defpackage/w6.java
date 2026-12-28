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
        vc7 vc7Var;
        boolean z;
        int i;
        int i2;
        byte b = this.a;
        boolean z2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                r7 r7Var = (r7) obj;
                if (r7Var.y() && z2) {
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
                if (!z2 && (vc7Var = chatActivityEnterView.P0) != null) {
                    vc7Var.f(!K1);
                    chatActivityEnterView.P0 = null;
                    return;
                }
                chatActivityEnterView.q6 = !K1;
                nm.r(lw1Var);
                nm.i3(lw1Var, 500L);
                return;
            case 2:
                v22 v22Var = (v22) obj;
                e eVar = v22Var.n1;
                if (v22Var.c2 != 0) {
                    v22Var.g3.p0();
                    v22Var.dismiss();
                    return;
                }
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                ai8 ai8Var = new ai8(hashMap, arrayList, 0, true, (yv1) eVar);
                sm4 sm4Var = new sm4(v22Var, hashMap, arrayList, (byte) 5);
                sh8 sh8Var = ai8Var.a;
                sh8Var.w0 = sm4Var;
                sh8 sh8Var2 = ai8Var.b;
                sh8Var2.w0 = sm4Var;
                sh8Var.x0 = new f98(ai8Var, (byte) 4);
                sh8Var2.x0 = new mk4(ai8Var);
                int i3 = v22Var.Z2;
                boolean z3 = v22Var.a3;
                sh8Var.s0(i3, z3);
                sh8Var2.s0(i3, z3);
                if (z2) {
                    eVar.showAsSheet(ai8Var);
                } else {
                    eVar.presentFragment(ai8Var);
                }
                v22Var.dismiss();
                return;
            case 3:
                oje ojeVar = (oje) obj;
                for (int i4 = 0; i4 < 2; i4++) {
                    fc2 fc2Var = ((fc2[]) ojeVar.b)[i4];
                    ec2 ec2Var = (ec2) fc2Var.d;
                    if (fc2Var == view) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ec2Var.a(z, true);
                }
                fna.l1 = z2;
                SharedPreferences.Editor edit = gj7.g1().edit();
                edit.putBoolean("useThreeLinesLayout", fna.l1);
                edit.apply();
                yv7.e().k(3, Boolean.TRUE);
                return;
            case 4:
                sc6 sc6Var = (sc6) obj;
                if (!z2) {
                    xfe xfeVar = sc6Var.n;
                    if (xfeVar != null && xfeVar.e.h) {
                        int i5 = -sc6Var.Q;
                        sc6Var.Q = i5;
                        nm.F3(i5, xfeVar, null);
                        return;
                    }
                    xfe xfeVar2 = (xfe) view;
                    boolean z4 = xfeVar2.e.h;
                    xfeVar2.setChecked(!z4);
                    sc6Var.m0(z4);
                    xfe xfeVar3 = sc6Var.n;
                    if (xfeVar3 != null) {
                        if (xfeVar2.e.h) {
                            xfeVar3.setChecked(false);
                            sc6Var.n.setCheckBoxIcon(2131232544);
                            sc6Var.r.setVisibility(8);
                            return;
                        } else if (sc6Var.e == null) {
                            xfeVar3.setCheckBoxIcon(0);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 5:
                bf8 bf8Var = (bf8) obj;
                boolean z5 = !z2;
                gj7 w1 = gj7.w1(bf8Var.g2);
                if (w1.W3 != z5) {
                    SharedPreferences.Editor edit2 = w1.d4.edit();
                    w1.W3 = z5;
                    edit2.putBoolean("storyQualityFull", z5).apply();
                    w1.getNotificationCenter().k(216, new Object[0]);
                }
                u41 u41Var = new u41(bf8Var.G0, bf8Var.f0);
                if (!z2) {
                    i = 2131743957;
                } else {
                    i = 2131743960;
                }
                String M0 = ki6.M0(i, null);
                if (!z2) {
                    i2 = 2131743958;
                } else {
                    i2 = 2131743961;
                }
                u41Var.I(2131623982, M0, ki6.M0(i2, null)).j();
                we8 we8Var = bf8Var.X0;
                if (we8Var != null) {
                    we8Var.a();
                    return;
                }
                return;
            default:
                we8 we8Var2 = (we8) obj;
                sg6 sg6Var = sg6.Q;
                if (sg6Var != null) {
                    sg6Var.D(!z2);
                }
                we8 we8Var3 = we8Var2.x.X0;
                if (we8Var3 != null) {
                    we8Var3.a();
                    return;
                }
                return;
        }
    }
}

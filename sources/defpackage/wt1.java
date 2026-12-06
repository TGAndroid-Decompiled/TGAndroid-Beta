package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class wt1 implements qu1 {
    public final gw1 a;
    public final gw1 b;

    public wt1(gw1 gw1Var, gw1 gw1Var2) {
        this.b = gw1Var;
        this.a = gw1Var2;
    }

    @Override
    public final void g(boolean z, boolean z2) {
        int b7;
        g31 g31Var;
        int i;
        gw1 gw1Var = this.b;
        if (z) {
            ArrayList arrayList = new ArrayList(gw1Var.V4);
            ArrayList arrayList2 = new ArrayList(gw1Var.X4.values());
            z31 z31Var = null;
            if (z2) {
                i = ((e) gw1Var).currentAccount;
                SharedPreferences sharedPreferences = qh7.s1(i).Z3;
                if (gw1Var.V4.isEmpty()) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("pin_" + gw1Var.l6).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putInt("pin_" + gw1Var.l6, ((Integer) gw1Var.V4.get(0)).intValue()).commit();
                }
                gw1Var.id(0, true);
            } else {
                gw1Var.getNotificationCenter().k(yt7.v0, Long.valueOf(gw1Var.l6), arrayList, Boolean.FALSE, 0, 0, 0, 0, Boolean.TRUE);
            }
            z31 z31Var2 = gw1Var.P3;
            if (z31Var2 != null) {
                z31Var2.b();
            }
            gw1Var.Q3 = true;
            int i2 = gw1Var.R3 + 1;
            gw1Var.R3 = i2;
            boolean z3 = gw1Var.x4;
            gw1 gw1Var2 = this.a;
            if (z3) {
                b7 = gw1Var2.b7();
            } else {
                b7 = gw1Var.b7();
            }
            int i3 = b7;
            if (!gw1Var.x4) {
                gw1Var2 = gw1Var;
            }
            ArrayList arrayList3 = new ArrayList(gw1Var2.V4);
            pca pcaVar = new pca(this, z2, arrayList, arrayList2, i3, i2);
            vt1 vt1Var = new vt1(this, z2, arrayList3, i2);
            ew1 ew1Var = gw1Var.Da;
            if (gw1Var.getParentActivity() == null) {
                vt1Var.run();
            } else {
                if (z2) {
                    w31 w31Var = new w31(gw1Var.getParentActivity(), ew1Var);
                    w31Var.g(2131624062, 28, 28, "Pin", "Line");
                    w31Var.b.setText(fg6.M0(2131746899, null));
                    w31Var.c.setText(fg6.M0(2131746898, null));
                    g31Var = w31Var;
                } else {
                    g31 g31Var2 = new g31(gw1Var.getParentActivity(), ew1Var);
                    g31Var2.g(2131624062, 28, 28, "Pin", "Line");
                    g31Var2.b.setText(fg6.G(i3, "MessagesUnpinned", new Object[0]));
                    g31Var = g31Var2;
                }
                x31 x31Var = new x31(ew1Var, gw1Var.getParentActivity(), true);
                x31Var.b = pcaVar;
                x31Var.c = vt1Var;
                g31Var.setButton(x31Var);
                z31Var = z31.g(gw1Var, g31Var, 5000);
            }
            gw1Var.P3 = z31Var;
            return;
        }
        k97 k97Var = (k97) gw1Var.X4.get(Integer.valueOf(gw1Var.Z4));
        if (k97Var == null) {
            k97Var = (k97) gw1Var.G6[0].get(gw1Var.Z4);
        }
        gw1Var.Kc(k97Var);
    }

    @Override
    public final void j(String str) {
        this.b.sa(str, false);
    }

    @Override
    public final void o(int i) {
        this.b.k(i, 0, true, 0, true, 0);
    }
}

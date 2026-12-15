package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class xt1 implements qu1 {
    public final gw1 a;
    public final gw1 b;

    public xt1(gw1 gw1Var, gw1 gw1Var2) {
        this.b = gw1Var;
        this.a = gw1Var2;
    }

    @Override
    public final void l(boolean z, boolean z2) {
        int a7;
        l31 l31Var;
        int i;
        gw1 gw1Var = this.b;
        if (z) {
            ArrayList arrayList = new ArrayList(gw1Var.V4);
            ArrayList arrayList2 = new ArrayList(gw1Var.X4.values());
            e41 e41Var = null;
            if (z2) {
                i = ((e) gw1Var).currentAccount;
                SharedPreferences sharedPreferences = mj7.s1(i).Z3;
                if (gw1Var.V4.isEmpty()) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("pin_" + gw1Var.l6).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putInt("pin_" + gw1Var.l6, ((Integer) gw1Var.V4.get(0)).intValue()).commit();
                }
                gw1Var.hd(0, true);
            } else {
                gw1Var.getNotificationCenter().k(sv7.v0, Long.valueOf(gw1Var.l6), arrayList, Boolean.FALSE, 0, 0, 0, 0, Boolean.TRUE);
            }
            e41 e41Var2 = gw1Var.P3;
            if (e41Var2 != null) {
                e41Var2.b();
            }
            gw1Var.Q3 = true;
            int i2 = gw1Var.R3 + 1;
            gw1Var.R3 = i2;
            boolean z3 = gw1Var.x4;
            gw1 gw1Var2 = this.a;
            if (z3) {
                a7 = gw1Var2.a7();
            } else {
                a7 = gw1Var.a7();
            }
            int i3 = a7;
            if (!gw1Var.x4) {
                gw1Var2 = gw1Var;
            }
            ArrayList arrayList3 = new ArrayList(gw1Var2.V4);
            kea keaVar = new kea(this, z2, arrayList, arrayList2, i3, i2);
            wt1 wt1Var = new wt1(this, z2, arrayList3, i2);
            ew1 ew1Var = gw1Var.Ga;
            if (gw1Var.getParentActivity() == null) {
                wt1Var.run();
            } else {
                if (z2) {
                    b41 b41Var = new b41(gw1Var.getParentActivity(), ew1Var);
                    b41Var.g(2131624062, 28, 28, "Pin", "Line");
                    b41Var.b.setText(ii6.M0(2131746866, null));
                    b41Var.c.setText(ii6.M0(2131746865, null));
                    l31Var = b41Var;
                } else {
                    l31 l31Var2 = new l31(gw1Var.getParentActivity(), ew1Var);
                    l31Var2.g(2131624062, 28, 28, "Pin", "Line");
                    l31Var2.b.setText(ii6.G(i3, "MessagesUnpinned", new Object[0]));
                    l31Var = l31Var2;
                }
                c41 c41Var = new c41(ew1Var, gw1Var.getParentActivity(), true);
                c41Var.b = keaVar;
                c41Var.c = wt1Var;
                l31Var.setButton(c41Var);
                e41Var = e41.g(gw1Var, l31Var, 5000);
            }
            gw1Var.P3 = e41Var;
            return;
        }
        bb7 bb7Var = (bb7) gw1Var.X4.get(Integer.valueOf(gw1Var.Z4));
        if (bb7Var == null) {
            bb7Var = (bb7) gw1Var.G6[0].get(gw1Var.Z4);
        }
        gw1Var.Ic(bb7Var);
    }

    @Override
    public final void o(String str) {
        this.b.pa(str, false);
    }

    @Override
    public final void r(int i) {
        this.b.k(i, 0, true, 0, true, 0);
    }
}

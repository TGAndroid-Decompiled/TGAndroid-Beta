package defpackage;

import android.os.SystemClock;
import android.view.View;
import org.telegram.ui.ActionBar.e;
public final class zn1 implements Runnable {
    public final byte a;
    public final wu1 b;

    public zn1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void run() {
        c8 c8Var;
        wj5 wj5Var;
        byte b = this.a;
        boolean z = true;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.Za = null;
                wu1Var.Ya = -1;
                View view = wu1Var.fragmentView;
                if (view != null) {
                    view.requestLayout();
                    return;
                }
                return;
            case 1:
                wu1Var.getClass();
                bf bfVar = new bf(3, wu1Var.Na, wu1Var.getParentActivity());
                wu1Var.zc = bfVar;
                bfVar.setOnShowListener(new km1(wu1Var, (byte) 1));
                wu1Var.zc.setOnCancelListener(wu1Var.Va);
                wu1Var.zc.r(500L);
                return;
            case 2:
                wu1Var.K9();
                return;
            case 3:
                wu1Var.C1.d(true);
                return;
            case 4:
                wu1Var.g5();
                return;
            case 5:
                wu1Var.d6 = null;
                wu1Var.L6();
                return;
            case 6:
                wu1Var.d6 = null;
                wu1Var.L6();
                return;
            case 7:
                wu1Var.hd(false);
                return;
            case 8:
                wu1Var.a = (wu1Var.a + 1) % 3;
                return;
            case 9:
                wu1Var.b = !wu1Var.b;
                return;
            case 10:
                wu1Var.Zc(true);
                wu1Var.Td(true);
                j41.z(wu1Var, 4, 0, wu1Var.Na).j();
                return;
            case 11:
                wu1Var.pc = null;
                return;
            case 12:
                xr1 xr1Var = wu1Var.e0;
                if (xr1Var != null && wu1Var.Wd != null) {
                    boolean a1 = xr1Var.a1();
                    xr1 xr1Var2 = wu1Var.e0;
                    if (a1) {
                        xr1Var2.R0(false);
                        pm.J3(wu1Var.Wd.a);
                        ((zn0) wu1Var.Wd.b.b).a(false, true);
                        return;
                    }
                    xr1Var2.N1(false, false, false);
                    wu1Var.e0.o2();
                    ((zn0) wu1Var.Wd.b.b).a(true, true);
                    return;
                }
                return;
            case 13:
                wu1Var.Ua();
                return;
            case 14:
                wu1Var.T5(true);
                return;
            case 15:
                wu1Var.T5(true);
                return;
            case 16:
                wu1Var.T5(false);
                gq8 gq8Var = new gq8((e) wu1Var, 24, true);
                gq8Var.q0 = false;
                gq8Var.J0 = new bm1(wu1Var, (byte) 8);
                gq8Var.show();
                return;
            case 17:
                c8[] c8VarArr = wu1Var.t9;
                if (c8VarArr != null && c8VarArr.length > 0 && (c8Var = c8VarArr[0]) != null) {
                    c8Var.requestFocus();
                    wu1Var.t9[0].performAccessibilityAction(64, null);
                    wu1Var.t9[0].sendAccessibilityEvent(8);
                    return;
                }
                return;
            case 18:
                wu1Var.F6(false, true, 0.0f);
                return;
            case 19:
                wu1Var.F6(false, true, 0.0f);
                return;
            case 20:
                wu1Var.W7();
                wu1Var.Y7();
                wu1Var.K5();
                wu1Var.M5();
                return;
            case 21:
                wu1Var.hb = false;
                wu1Var.xd();
                return;
            case 22:
                wu1Var.H0.Q.clear();
                nt1 nt1Var = wu1Var.H0;
                nt1Var.P = false;
                nt1Var.J(true);
                wu1Var.Jc(false);
                return;
            case 23:
                wu1Var.F6(false, true, 0.0f);
                return;
            case 24:
                wu1Var.T5(true);
                os2.v(null, 2131743383, j41.b0(wu1Var), 2131623982, 36);
                return;
            case 25:
                wu1Var.H0.Q.clear();
                nt1 nt1Var2 = wu1Var.H0;
                nt1Var2.P = false;
                nt1Var2.J(true);
                wu1Var.Jc(false);
                return;
            case 26:
                wu1Var.yd = 0;
                wu1Var.zd = false;
                wu1Var.E0.n1();
                return;
            case 27:
                xq1 xq1Var = wu1Var.k3;
                if ((xq1Var == null || xq1Var.getVisibility() != 0) && (wj5Var = wu1Var.P1) != null) {
                    wj5Var.y();
                    return;
                }
                return;
            case 28:
                wu1Var.D5();
                return;
            default:
                if (wu1Var.m6 == 0 || SystemClock.elapsedRealtime() < wu1Var.m6 + 150) {
                    z = false;
                }
                wu1Var.Bd(0, z);
                return;
        }
    }
}

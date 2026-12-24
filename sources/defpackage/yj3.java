package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class yj3 implements Runnable {
    public final byte a;
    public final om3 b;

    public yj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override
    public final void run() {
        scc sccVar;
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.fragmentView.dispatchTouchEvent(bm.S());
                return;
            case 1:
                om3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                om3Var.getMessagesController().Z4(om3Var.x3(), false);
                return;
            case 3:
                if (LaunchActivity.R() != null) {
                    om3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                nm3[] nm3VarArr = om3Var.f0;
                if (nm3VarArr != null) {
                    for (nm3 nm3Var : nm3VarArr) {
                        nm3Var.a.requestLayout();
                    }
                }
                om3Var.p5();
                View view = om3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                ul3 ul3Var = om3Var.D0;
                if (ul3Var != null && ul3Var.B0) {
                    ul3Var.R(false);
                    return;
                }
                om3Var.Y.r.getText().clear();
                bm.x1(om3Var.Y.r);
                om3Var.Y.r.clearFocus();
                om3Var.Z.b(false);
                return;
            case 6:
                if (om3Var.T0 != 10) {
                    om3Var.B3(false);
                }
                if (om3Var.M && om3Var.v3().H()) {
                    om3Var.F0.h();
                    return;
                } else {
                    om3Var.S4(true, true);
                    return;
                }
            case 7:
                zb2 zb2Var = om3Var.A1;
                if (zb2Var != null) {
                    zb2Var.d();
                }
                om3Var.O2();
                om3Var.P2();
                xk3 xk3Var = om3Var.E1;
                if (xk3Var != null) {
                    xk3Var.setTranslationY(-om3Var.w.d());
                    return;
                }
                return;
            case 8:
                om3Var.x4();
                return;
            case 9:
                om3Var.V3();
                return;
            case 10:
                om3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                om3Var.i3();
                return;
            case 12:
                om3Var.r5();
                return;
            case 13:
                om3Var.R3();
                return;
            case 14:
                om3Var.M3();
                return;
            case 15:
                om3Var.getMessagesController().y4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                in5 in5Var = om3Var.r0;
                if (in5Var != null) {
                    in5Var.f(true);
                }
                om3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                om3Var.f0[0].a.requestLayout();
                fl3 fl3Var = om3Var.H3;
                if (fl3Var != null && (fl3Var.getFragment() instanceof scc)) {
                    sccVar = (scc) om3Var.H3.getFragment();
                } else {
                    sccVar = null;
                }
                if (sccVar != null) {
                    sccVar.D0();
                }
                om3Var.c3(false);
                om3Var.p5();
                ul3 ul3Var2 = om3Var.D0;
                if (ul3Var2 != null) {
                    ul3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                om3Var.z5();
                return;
            default:
                b41.e();
                om3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

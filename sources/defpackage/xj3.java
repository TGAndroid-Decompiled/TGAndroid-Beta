package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class xj3 implements Runnable {
    public final byte a;
    public final nm3 b;

    public xj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override
    public final void run() {
        s9c s9cVar;
        byte b = this.a;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                nm3Var.fragmentView.dispatchTouchEvent(bm.S());
                return;
            case 1:
                nm3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                nm3Var.getMessagesController().X4(nm3Var.x3(), false);
                return;
            case 3:
                if (LaunchActivity.Q() != null) {
                    nm3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                mm3[] mm3VarArr = nm3Var.f0;
                if (mm3VarArr != null) {
                    for (mm3 mm3Var : mm3VarArr) {
                        mm3Var.a.requestLayout();
                    }
                }
                nm3Var.p5();
                View view = nm3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                ul3 ul3Var = nm3Var.D0;
                if (ul3Var != null && ul3Var.B0) {
                    ul3Var.R(false);
                    return;
                }
                nm3Var.Y.r.getText().clear();
                bm.w1(nm3Var.Y.r);
                nm3Var.Y.r.clearFocus();
                nm3Var.Z.b(false);
                return;
            case 6:
                if (nm3Var.T0 != 10) {
                    nm3Var.B3(false);
                }
                if (nm3Var.M && nm3Var.v3().H()) {
                    nm3Var.F0.h();
                    return;
                } else {
                    nm3Var.S4(true, true);
                    return;
                }
            case 7:
                ac2 ac2Var = nm3Var.A1;
                if (ac2Var != null) {
                    ac2Var.d();
                }
                nm3Var.O2();
                nm3Var.P2();
                xk3 xk3Var = nm3Var.E1;
                if (xk3Var != null) {
                    xk3Var.setTranslationY(-nm3Var.w.d());
                    return;
                }
                return;
            case 8:
                nm3Var.x4();
                return;
            case 9:
                nm3Var.V3();
                return;
            case 10:
                nm3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                nm3Var.i3();
                return;
            case 12:
                nm3Var.r5();
                return;
            case 13:
                nm3Var.R3();
                return;
            case 14:
                nm3Var.M3();
                return;
            case 15:
                nm3Var.getMessagesController().w4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                sm5 sm5Var = nm3Var.r0;
                if (sm5Var != null) {
                    sm5Var.f(true);
                }
                nm3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                nm3Var.f0[0].a.requestLayout();
                fl3 fl3Var = nm3Var.H3;
                if (fl3Var != null && (fl3Var.getFragment() instanceof s9c)) {
                    s9cVar = (s9c) nm3Var.H3.getFragment();
                } else {
                    s9cVar = null;
                }
                if (s9cVar != null) {
                    s9cVar.D0();
                }
                nm3Var.c3(false);
                nm3Var.p5();
                ul3 ul3Var2 = nm3Var.D0;
                if (ul3Var2 != null) {
                    ul3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                nm3Var.z5();
                return;
            default:
                e41.e();
                nm3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

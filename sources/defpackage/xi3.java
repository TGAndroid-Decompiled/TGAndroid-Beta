package defpackage;

import android.view.View;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
public final class xi3 implements Runnable {
    public final byte a;
    public final jl3 b;

    public xi3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override
    public final void run() {
        l6f l6fVar;
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                jl3Var.fragmentView.dispatchTouchEvent(pm.S());
                return;
            case 1:
                jl3Var.presentFragment(new ThemeActivity(1));
                return;
            case 2:
                jl3Var.getMessagesController().b5(jl3Var.E3(), false);
                return;
            case 3:
                if (LaunchActivity.R() != null) {
                    jl3Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                    return;
                }
                return;
            case 4:
                il3[] il3VarArr = jl3Var.i0;
                if (il3VarArr != null) {
                    for (il3 il3Var : il3VarArr) {
                        il3Var.a.requestLayout();
                    }
                }
                jl3Var.y5();
                View view = jl3Var.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                sk3 sk3Var = jl3Var.G0;
                if (sk3Var != null && sk3Var.E0) {
                    sk3Var.Q(false);
                    return;
                }
                jl3Var.b0.r.getText().clear();
                pm.x1(jl3Var.b0.r);
                jl3Var.b0.r.clearFocus();
                jl3Var.c0.b(false);
                return;
            case 6:
                if (jl3Var.W0 != 10) {
                    jl3Var.I3(false);
                }
                if (jl3Var.P && jl3Var.C3().H()) {
                    jl3Var.I0.h();
                    return;
                } else {
                    jl3Var.Z4(true, true);
                    return;
                }
            case 7:
                ma2 ma2Var = jl3Var.D1;
                if (ma2Var != null) {
                    ma2Var.d();
                }
                jl3Var.V2();
                jl3Var.W2();
                wj3 wj3Var = jl3Var.H1;
                if (wj3Var != null) {
                    wj3Var.setTranslationY(-jl3Var.w.d());
                    return;
                }
                return;
            case 8:
                jl3Var.E4();
                return;
            case 9:
                jl3Var.c4();
                return;
            case 10:
                jl3Var.getNotificationCenter().k(24, new Object[0]);
                return;
            case 11:
                jl3Var.p3();
                return;
            case 12:
                jl3Var.A5();
                return;
            case 13:
                jl3Var.Y3();
                return;
            case 14:
                jl3Var.T3();
                return;
            case 15:
                jl3Var.getMessagesController().A4(0L, "SETUP_LOGIN_EMAIL");
                return;
            case 16:
                wj5 wj5Var = jl3Var.u0;
                if (wj5Var != null) {
                    wj5Var.f(true);
                }
                jl3Var.presentFragment(new PremiumPreviewFragment(0, "stories"));
                return;
            case 17:
                jl3Var.i0[0].a.requestLayout();
                ek3 ek3Var = jl3Var.K3;
                if (ek3Var != null && (ek3Var.getFragment() instanceof l6f)) {
                    l6fVar = (l6f) jl3Var.K3.getFragment();
                } else {
                    l6fVar = null;
                }
                if (l6fVar != null) {
                    l6fVar.K0();
                }
                jl3Var.j3(false);
                jl3Var.y5();
                sk3 sk3Var2 = jl3Var.G0;
                if (sk3Var2 != null) {
                    sk3Var2.invalidate();
                    return;
                }
                return;
            case 18:
                jl3Var.I5();
                return;
            default:
                c41.e();
                jl3Var.presentFragment(new SessionsActivity(0));
                return;
        }
    }
}

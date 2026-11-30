package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;
public final class z75 implements Runnable {
    public final byte a;
    public final lb5 b;

    public z75(lb5 lb5Var, byte b) {
        this.a = b;
        this.b = lb5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lb5 lb5Var = this.b;
        switch (b) {
            case 0:
                if (!lb5Var.j1()) {
                    LaunchActivity launchActivity = lb5Var.b2;
                    Typeface typeface = hl.a;
                    if (Settings.canDrawOverlays(launchActivity)) {
                        tc5.g0 = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                lb5Var.P0();
                return;
            case 2:
                if (lb5Var.T2 != null && lb5Var.K3 && VoIPService.getSharedInstance() != null) {
                    try {
                        lb5Var.v1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    lb5Var.I1(1, true);
                    hl.e3(lb5Var.p4, 80L);
                    lb5Var.K3 = false;
                    lb5Var.L3 = true;
                    return;
                }
                return;
            case 3:
                int i = lb5Var.M3;
                if (i == 1 || i == 2 || i == 6 || i == 5) {
                    lb5Var.M1(true, false);
                    return;
                }
                return;
            case 4:
                lb5Var.P0();
                lb5Var.M0();
                lb5Var.L0();
                lb5Var.y1.setTranslationY((-lb5Var.w3.d()) + lb5Var.b.getPaddingBottom());
                lb5Var.z1.invalidate();
                lb5Var.Q0();
                lb5Var.b.invalidate();
                return;
            case 5:
                lb5Var.dismiss();
                return;
            case 6:
                lb5Var.J1();
                hl.e3(lb5Var.x3, 1000L);
                return;
            case 7:
                ma5 ma5Var = lb5Var.k2;
                if (ma5Var != null) {
                    ma5Var.show();
                    return;
                }
                return;
            case 8:
                lb5Var.m5 = null;
                lb5Var.E1(true);
                return;
            case 9:
                lb5Var.q1();
                return;
            default:
                ef7.s1(lb5Var.n1.a).j0(null);
                return;
        }
    }
}

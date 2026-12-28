package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class wgf implements re, tgf, c08, ekf {
    public final byte a;
    public final lhf b;

    public wgf(lhf lhfVar, byte b) {
        this.a = b;
        this.b = lhfVar;
    }

    @Override
    public final void b(fkf fkfVar) {
        int i;
        byte b = this.a;
        lhf lhfVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    nm.r(lhfVar.V0);
                    lhfVar.U0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (lhfVar.z0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        fkfVar.announceForAccessibility(ki6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    lhfVar.t0 = lhfVar.s0;
                    lhfVar.y();
                    return;
                }
                return;
            default:
                nm.r(lhfVar.V0);
                lhfVar.U0 = false;
                if (lhfVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    lhfVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    lhfVar.t();
                    return;
                }
        }
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        WindowInsets g = g0gVar.g();
        lhf lhfVar = this.b;
        lhfVar.u0 = g;
        ((FrameLayout.LayoutParams) lhfVar.m0.getLayoutParams()).bottomMargin = lhfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) lhfVar.i0.getLayoutParams()).bottomMargin = lhfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) lhfVar.L.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) lhfVar.M.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) lhfVar.O.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop() + nm.M(56.0f);
        ((FrameLayout.LayoutParams) lhfVar.b0.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop() + nm.M(135.0f);
        ((FrameLayout.LayoutParams) lhfVar.R.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop() + nm.M(17.0f);
        ((FrameLayout.LayoutParams) lhfVar.H.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop() + nm.M(93.0f);
        ((FrameLayout.LayoutParams) lhfVar.S.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) lhfVar.V.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop() + nm.M(118.0f);
        ((FrameLayout.LayoutParams) lhfVar.U.getLayoutParams()).topMargin = lhfVar.u0.getSystemWindowInsetTop() + nm.M(380.0f);
        ((FrameLayout.LayoutParams) lhfVar.d0.getLayoutParams()).bottomMargin = lhfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) lhfVar.P0.getLayoutParams()).bottomMargin = lhfVar.u0.getSystemWindowInsetBottom();
        lhfVar.c0.setInsets(lhfVar.u0);
        lhfVar.d0.setInsets(lhfVar.u0);
        lhfVar.s.requestLayout();
        hhf hhfVar = lhfVar.r0;
        if (hhfVar != null) {
            hhfVar.setBottomPadding(lhfVar.u0.getSystemWindowInsetBottom());
        }
        return g0g.b;
    }

    @Override
    public final void u(ze zeVar, int i) {
        this.b.x0.b();
    }
}

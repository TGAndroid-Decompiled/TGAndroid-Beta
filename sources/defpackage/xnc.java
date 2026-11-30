package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class xnc implements fd, unc, qu7, frc {
    public final byte a;
    public final noc b;

    public xnc(noc nocVar, byte b) {
        this.a = b;
        this.b = nocVar;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        WindowInsets g = a7dVar.g();
        noc nocVar = this.b;
        nocVar.r0 = g;
        ((FrameLayout.LayoutParams) nocVar.j0.getLayoutParams()).bottomMargin = nocVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) nocVar.f0.getLayoutParams()).bottomMargin = nocVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) nocVar.I.getLayoutParams()).topMargin = nocVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) nocVar.J.getLayoutParams()).topMargin = nocVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) nocVar.L.getLayoutParams()).topMargin = nocVar.r0.getSystemWindowInsetTop() + hl.M(56.0f);
        ((FrameLayout.LayoutParams) nocVar.Y.getLayoutParams()).topMargin = nocVar.r0.getSystemWindowInsetTop() + hl.M(135.0f);
        ((FrameLayout.LayoutParams) nocVar.O.getLayoutParams()).topMargin = nocVar.r0.getSystemWindowInsetTop() + hl.M(17.0f);
        ((FrameLayout.LayoutParams) nocVar.E.getLayoutParams()).topMargin = nocVar.r0.getSystemWindowInsetTop() + hl.M(93.0f);
        ((FrameLayout.LayoutParams) nocVar.P.getLayoutParams()).topMargin = nocVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) nocVar.S.getLayoutParams()).topMargin = nocVar.r0.getSystemWindowInsetTop() + hl.M(118.0f);
        ((FrameLayout.LayoutParams) nocVar.R.getLayoutParams()).topMargin = nocVar.r0.getSystemWindowInsetTop() + hl.M(380.0f);
        ((FrameLayout.LayoutParams) nocVar.a0.getLayoutParams()).bottomMargin = nocVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) nocVar.M0.getLayoutParams()).bottomMargin = nocVar.r0.getSystemWindowInsetBottom();
        nocVar.Z.setInsets(nocVar.r0);
        nocVar.a0.setInsets(nocVar.r0);
        nocVar.s.requestLayout();
        hoc hocVar = nocVar.o0;
        if (hocVar != null) {
            hocVar.setBottomPadding(nocVar.r0.getSystemWindowInsetBottom());
        }
        return a7d.b;
    }

    @Override
    public final void c(grc grcVar) {
        int i;
        byte b = this.a;
        noc nocVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    hl.r(nocVar.S0);
                    nocVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (nocVar.w0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        grcVar.announceForAccessibility(xd6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    nocVar.q0 = nocVar.p0;
                    nocVar.y();
                    return;
                }
                return;
            default:
                hl.r(nocVar.S0);
                nocVar.R0 = false;
                if (nocVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    nocVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    nocVar.t();
                    return;
                }
        }
    }

    @Override
    public final void u(id idVar, int i) {
        this.b.u0.b();
    }
}

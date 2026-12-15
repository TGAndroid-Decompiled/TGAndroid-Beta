package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class ytc implements vd, vtc, sz7, exc {
    public final byte a;
    public final ouc b;

    public ytc(ouc oucVar, byte b) {
        this.a = b;
        this.b = oucVar;
    }

    @Override
    public final void c(fxc fxcVar) {
        int i;
        byte b = this.a;
        ouc oucVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    bm.r(oucVar.S0);
                    oucVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (oucVar.w0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        fxcVar.announceForAccessibility(fi6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    oucVar.q0 = oucVar.p0;
                    oucVar.y();
                    return;
                }
                return;
            default:
                bm.r(oucVar.S0);
                oucVar.R0 = false;
                if (oucVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    oucVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    oucVar.t();
                    return;
                }
        }
    }

    @Override
    public final void o(de deVar, int i) {
        this.b.u0.b();
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        WindowInsets g = eddVar.g();
        ouc oucVar = this.b;
        oucVar.r0 = g;
        ((FrameLayout.LayoutParams) oucVar.j0.getLayoutParams()).bottomMargin = oucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) oucVar.f0.getLayoutParams()).bottomMargin = oucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) oucVar.I.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) oucVar.J.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) oucVar.L.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop() + bm.M(56.0f);
        ((FrameLayout.LayoutParams) oucVar.Y.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop() + bm.M(135.0f);
        ((FrameLayout.LayoutParams) oucVar.O.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop() + bm.M(17.0f);
        ((FrameLayout.LayoutParams) oucVar.E.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop() + bm.M(93.0f);
        ((FrameLayout.LayoutParams) oucVar.P.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) oucVar.S.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop() + bm.M(118.0f);
        ((FrameLayout.LayoutParams) oucVar.R.getLayoutParams()).topMargin = oucVar.r0.getSystemWindowInsetTop() + bm.M(380.0f);
        ((FrameLayout.LayoutParams) oucVar.a0.getLayoutParams()).bottomMargin = oucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) oucVar.M0.getLayoutParams()).bottomMargin = oucVar.r0.getSystemWindowInsetBottom();
        oucVar.Z.setInsets(oucVar.r0);
        oucVar.a0.setInsets(oucVar.r0);
        oucVar.s.requestLayout();
        iuc iucVar = oucVar.o0;
        if (iucVar != null) {
            iucVar.setBottomPadding(oucVar.r0.getSystemWindowInsetBottom());
        }
        return edd.b;
    }
}

package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class yoc implements ed, voc, rv7, fsc {
    public final byte a;
    public final ppc b;

    public yoc(ppc ppcVar, byte b) {
        this.a = b;
        this.b = ppcVar;
    }

    @Override
    public final void c(gsc gscVar) {
        int i;
        byte b = this.a;
        ppc ppcVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    gl.r(ppcVar.S0);
                    ppcVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (ppcVar.w0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        gscVar.announceForAccessibility(ue6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    ppcVar.q0 = ppcVar.p0;
                    ppcVar.y();
                    return;
                }
                return;
            default:
                gl.r(ppcVar.S0);
                ppcVar.R0 = false;
                if (ppcVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    ppcVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    ppcVar.t();
                    return;
                }
        }
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        WindowInsets g = b8dVar.g();
        ppc ppcVar = this.b;
        ppcVar.r0 = g;
        ((FrameLayout.LayoutParams) ppcVar.j0.getLayoutParams()).bottomMargin = ppcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) ppcVar.f0.getLayoutParams()).bottomMargin = ppcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) ppcVar.I.getLayoutParams()).topMargin = ppcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) ppcVar.J.getLayoutParams()).topMargin = ppcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) ppcVar.L.getLayoutParams()).topMargin = ppcVar.r0.getSystemWindowInsetTop() + gl.M(56.0f);
        ((FrameLayout.LayoutParams) ppcVar.Y.getLayoutParams()).topMargin = ppcVar.r0.getSystemWindowInsetTop() + gl.M(135.0f);
        ((FrameLayout.LayoutParams) ppcVar.O.getLayoutParams()).topMargin = ppcVar.r0.getSystemWindowInsetTop() + gl.M(17.0f);
        ((FrameLayout.LayoutParams) ppcVar.E.getLayoutParams()).topMargin = ppcVar.r0.getSystemWindowInsetTop() + gl.M(93.0f);
        ((FrameLayout.LayoutParams) ppcVar.P.getLayoutParams()).topMargin = ppcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) ppcVar.S.getLayoutParams()).topMargin = ppcVar.r0.getSystemWindowInsetTop() + gl.M(118.0f);
        ((FrameLayout.LayoutParams) ppcVar.R.getLayoutParams()).topMargin = ppcVar.r0.getSystemWindowInsetTop() + gl.M(380.0f);
        ((FrameLayout.LayoutParams) ppcVar.a0.getLayoutParams()).bottomMargin = ppcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) ppcVar.M0.getLayoutParams()).bottomMargin = ppcVar.r0.getSystemWindowInsetBottom();
        ppcVar.Z.setInsets(ppcVar.r0);
        ppcVar.a0.setInsets(ppcVar.r0);
        ppcVar.s.requestLayout();
        jpc jpcVar = ppcVar.o0;
        if (jpcVar != null) {
            jpcVar.setBottomPadding(ppcVar.r0.getSystemWindowInsetBottom());
        }
        return b8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        this.b.u0.b();
    }
}

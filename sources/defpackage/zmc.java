package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class zmc implements fe, vmc, st7, fqc {
    public final byte a;
    public final pnc b;

    public zmc(pnc pncVar, byte b) {
        this.a = b;
        this.b = pncVar;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        WindowInsets g = t5dVar.g();
        pnc pncVar = this.b;
        pncVar.r0 = g;
        ((FrameLayout.LayoutParams) pncVar.j0.getLayoutParams()).bottomMargin = pncVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) pncVar.f0.getLayoutParams()).bottomMargin = pncVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) pncVar.I.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) pncVar.J.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) pncVar.L.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop() + hm.L(56.0f);
        ((FrameLayout.LayoutParams) pncVar.Y.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop() + hm.L(135.0f);
        ((FrameLayout.LayoutParams) pncVar.O.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop() + hm.L(17.0f);
        ((FrameLayout.LayoutParams) pncVar.E.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop() + hm.L(93.0f);
        ((FrameLayout.LayoutParams) pncVar.P.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) pncVar.S.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop() + hm.L(118.0f);
        ((FrameLayout.LayoutParams) pncVar.R.getLayoutParams()).topMargin = pncVar.r0.getSystemWindowInsetTop() + hm.L(380.0f);
        ((FrameLayout.LayoutParams) pncVar.a0.getLayoutParams()).bottomMargin = pncVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) pncVar.M0.getLayoutParams()).bottomMargin = pncVar.r0.getSystemWindowInsetBottom();
        pncVar.Z.setInsets(pncVar.r0);
        pncVar.a0.setInsets(pncVar.r0);
        pncVar.s.requestLayout();
        jnc jncVar = pncVar.o0;
        if (jncVar != null) {
            jncVar.setBottomPadding(pncVar.r0.getSystemWindowInsetBottom());
        }
        return t5d.b;
    }

    @Override
    public final void c(gqc gqcVar) {
        int i;
        byte b = this.a;
        pnc pncVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    hm.r(pncVar.S0);
                    pncVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (pncVar.w0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        gqcVar.announceForAccessibility(nd6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    pncVar.q0 = pncVar.p0;
                    pncVar.y();
                    return;
                }
                return;
            default:
                hm.r(pncVar.S0);
                pncVar.R0 = false;
                if (pncVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    pncVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    pncVar.t();
                    return;
                }
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        this.b.u0.b();
    }
}

package defpackage;

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;
public final class ysf implements te, vsf, lx7, cwf {
    public final byte a;
    public final mtf b;

    public ysf(mtf mtfVar, byte b) {
        this.a = b;
        this.b = mtfVar;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        WindowInsets g = qbgVar.g();
        mtf mtfVar = this.b;
        mtfVar.u0 = g;
        ((FrameLayout.LayoutParams) mtfVar.m0.getLayoutParams()).bottomMargin = mtfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) mtfVar.i0.getLayoutParams()).bottomMargin = mtfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) mtfVar.L.getLayoutParams()).topMargin = mtfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) mtfVar.M.getLayoutParams()).topMargin = mtfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) mtfVar.O.getLayoutParams()).topMargin = mtfVar.u0.getSystemWindowInsetTop() + pm.M(56.0f);
        ((FrameLayout.LayoutParams) mtfVar.b0.getLayoutParams()).topMargin = mtfVar.u0.getSystemWindowInsetTop() + pm.M(135.0f);
        ((FrameLayout.LayoutParams) mtfVar.R.getLayoutParams()).topMargin = mtfVar.u0.getSystemWindowInsetTop() + pm.M(17.0f);
        ((FrameLayout.LayoutParams) mtfVar.H.getLayoutParams()).topMargin = mtfVar.u0.getSystemWindowInsetTop() + pm.M(93.0f);
        ((FrameLayout.LayoutParams) mtfVar.S.getLayoutParams()).topMargin = mtfVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) mtfVar.V.getLayoutParams()).topMargin = mtfVar.u0.getSystemWindowInsetTop() + pm.M(118.0f);
        ((FrameLayout.LayoutParams) mtfVar.U.getLayoutParams()).topMargin = mtfVar.u0.getSystemWindowInsetTop() + pm.M(380.0f);
        ((FrameLayout.LayoutParams) mtfVar.d0.getLayoutParams()).bottomMargin = mtfVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) mtfVar.P0.getLayoutParams()).bottomMargin = mtfVar.u0.getSystemWindowInsetBottom();
        mtfVar.c0.setInsets(mtfVar.u0);
        mtfVar.d0.setInsets(mtfVar.u0);
        mtfVar.s.requestLayout();
        itf itfVar = mtfVar.r0;
        if (itfVar != null) {
            itfVar.setBottomPadding(mtfVar.u0.getSystemWindowInsetBottom());
        }
        return qbg.b;
    }

    @Override
    public final void b(dwf dwfVar) {
        int i;
        byte b = this.a;
        mtf mtfVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    pm.r(mtfVar.V0);
                    mtfVar.U0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (mtfVar.z0.isTouchExplorationEnabled()) {
                        if (!isMicMute) {
                            i = 2131754724;
                        } else {
                            i = 2131754723;
                        }
                        dwfVar.announceForAccessibility(rf6.M0(i, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    mtfVar.t0 = mtfVar.s0;
                    mtfVar.y();
                    return;
                }
                return;
            default:
                pm.r(mtfVar.V0);
                mtfVar.U0 = false;
                if (mtfVar.b.checkSelfPermission("android.permission.CAMERA") != 0) {
                    mtfVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, 102);
                    return;
                } else {
                    mtfVar.t();
                    return;
                }
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        this.b.x0.b();
    }
}

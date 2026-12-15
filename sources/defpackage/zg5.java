package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class zg5 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final View b;
    public final ViewGroup c;
    public final FrameLayout d;
    public final Object e;
    public final Object f;

    public zg5(svb svbVar, fa7 fa7Var, yd2 yd2Var, ws1 ws1Var, gw1 gw1Var) {
        this.f = svbVar;
        this.b = fa7Var;
        this.c = yd2Var;
        this.d = ws1Var;
        this.e = gw1Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.e;
        FrameLayout frameLayout = this.d;
        ViewGroup viewGroup = this.c;
        View view = this.b;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                kd kdVar = (kd) viewGroup;
                WindowManager windowManager = (WindowManager) obj;
                dh5 dh5Var = (dh5) view;
                if (dh5Var.getParent() != null) {
                    dh5Var.setVisibility(8);
                    kdVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(dh5Var);
                    windowManager.removeView(kdVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((m91) obj2);
                    return;
                }
                return;
            default:
                svb svbVar = (svb) obj2;
                svbVar.E.e();
                fa7 fa7Var = (fa7) view;
                fa7Var.a.remove(svbVar);
                fa7Var.a();
                fa7Var.c.invalidate();
                yd2 yd2Var = (yd2) viewGroup;
                yd2Var.setEnterTransitionInProgress(false);
                yd2Var.getTransitionParams().E0.set(yd2Var.getBackgroundDrawableLeft(), yd2Var.getBackgroundDrawableTop(), yd2Var.getBackgroundDrawableRight(), yd2Var.getBackgroundDrawableBottom());
                ws1 ws1Var = (ws1) frameLayout;
                ws1Var.setTextTransitionIsRunning(false);
                ws1Var.getEditField().setAlpha(1.0f);
                gw1 gw1Var = (gw1) obj;
                ((nf2[]) gw1Var.c0.b)[0].c.setAlpha(1.0f);
                ((nf2[]) gw1Var.c0.b)[0].d.setAlpha(1.0f);
                bn.release((View) null, svbVar.I);
                return;
        }
    }

    public zg5(dh5 dh5Var, kd kdVar, FrameLayout frameLayout, WindowManager windowManager, m91 m91Var) {
        this.b = dh5Var;
        this.c = kdVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = m91Var;
    }
}

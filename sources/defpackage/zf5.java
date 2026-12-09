package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
public final class zf5 extends AnimatorListenerAdapter {
    public final byte a = 0;
    public final View b;
    public final ViewGroup c;
    public final FrameLayout d;
    public final Object e;
    public final Object f;

    public zf5(ytb ytbVar, q97 q97Var, vd2 vd2Var, ys1 ys1Var, kw1 kw1Var) {
        this.f = ytbVar;
        this.b = q97Var;
        this.c = vd2Var;
        this.d = ys1Var;
        this.e = kw1Var;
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
                dg5 dg5Var = (dg5) view;
                if (dg5Var.getParent() != null) {
                    dg5Var.setVisibility(8);
                    kdVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(dg5Var);
                    windowManager.removeView(kdVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((j91) obj2);
                    return;
                }
                return;
            default:
                ytb ytbVar = (ytb) obj2;
                ytbVar.E.e();
                q97 q97Var = (q97) view;
                q97Var.a.remove(ytbVar);
                q97Var.a();
                q97Var.c.invalidate();
                vd2 vd2Var = (vd2) viewGroup;
                vd2Var.setEnterTransitionInProgress(false);
                vd2Var.getTransitionParams().E0.set(vd2Var.getBackgroundDrawableLeft(), vd2Var.getBackgroundDrawableTop(), vd2Var.getBackgroundDrawableRight(), vd2Var.getBackgroundDrawableBottom());
                ys1 ys1Var = (ys1) frameLayout;
                ys1Var.setTextTransitionIsRunning(false);
                ys1Var.getEditField().setAlpha(1.0f);
                kw1 kw1Var = (kw1) obj;
                ((ff2[]) kw1Var.c0.b)[0].c.setAlpha(1.0f);
                ((ff2[]) kw1Var.c0.b)[0].d.setAlpha(1.0f);
                bn.release((View) null, ytbVar.I);
                return;
        }
    }

    public zf5(dg5 dg5Var, kd kdVar, FrameLayout frameLayout, WindowManager windowManager, j91 j91Var) {
        this.b = dg5Var;
        this.c = kdVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = j91Var;
    }
}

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

    public zf5(ttb ttbVar, d97 d97Var, td2 td2Var, ws1 ws1Var, hw1 hw1Var) {
        this.f = ttbVar;
        this.b = d97Var;
        this.c = td2Var;
        this.d = ws1Var;
        this.e = hw1Var;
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
                jd jdVar = (jd) viewGroup;
                WindowManager windowManager = (WindowManager) obj;
                dg5 dg5Var = (dg5) view;
                if (dg5Var.getParent() != null) {
                    dg5Var.setVisibility(8);
                    jdVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(dg5Var);
                    windowManager.removeView(jdVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((j91) obj2);
                    return;
                }
                return;
            default:
                ttb ttbVar = (ttb) obj2;
                ttbVar.E.e();
                d97 d97Var = (d97) view;
                d97Var.a.remove(ttbVar);
                d97Var.a();
                d97Var.c.invalidate();
                td2 td2Var = (td2) viewGroup;
                td2Var.setEnterTransitionInProgress(false);
                td2Var.getTransitionParams().E0.set(td2Var.getBackgroundDrawableLeft(), td2Var.getBackgroundDrawableTop(), td2Var.getBackgroundDrawableRight(), td2Var.getBackgroundDrawableBottom());
                ws1 ws1Var = (ws1) frameLayout;
                ws1Var.setTextTransitionIsRunning(false);
                ws1Var.getEditField().setAlpha(1.0f);
                hw1 hw1Var = (hw1) obj;
                ((ef2[]) hw1Var.c0.b)[0].c.setAlpha(1.0f);
                ((ef2[]) hw1Var.c0.b)[0].d.setAlpha(1.0f);
                an.release((View) null, ttbVar.I);
                return;
        }
    }

    public zf5(dg5 dg5Var, jd jdVar, FrameLayout frameLayout, WindowManager windowManager, j91 j91Var) {
        this.b = dg5Var;
        this.c = jdVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = j91Var;
    }
}

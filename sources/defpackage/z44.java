package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class z44 extends FrameLayout {
    public final y44 a;
    public final TransitionSet b;
    public boolean c;

    public z44(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        y44 y44Var = new y44(activity);
        this.a = y44Var;
        addView(y44Var, vxe.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) q53.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        y44 y44Var = this.a;
        y44Var.w = 255;
        y44Var.n = -1;
        y44Var.s = 0;
        y44Var.r = gl.M(8.0f);
        ViewGroup.LayoutParams layoutParams = y44Var.getLayoutParams();
        layoutParams.width = -1;
        y44Var.setLayoutParams(layoutParams);
        gl.e3(new h14(this, onClickListener, (byte) 7), 500L);
    }

    public y44 getEndCloseView() {
        return this.a;
    }
}

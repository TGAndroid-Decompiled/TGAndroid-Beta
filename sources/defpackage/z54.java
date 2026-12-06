package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class z54 extends FrameLayout {
    public final y54 a;
    public final TransitionSet b;
    public boolean c;

    public z54(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        y54 y54Var = new y54(activity);
        this.a = y54Var;
        addView(y54Var, n0f.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) n63.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        y54 y54Var = this.a;
        y54Var.w = 255;
        y54Var.n = -1;
        y54Var.s = 0;
        y54Var.r = ul.M(8.0f);
        ViewGroup.LayoutParams layoutParams = y54Var.getLayoutParams();
        layoutParams.width = -1;
        y54Var.setLayoutParams(layoutParams);
        ul.f3(new h24(this, onClickListener, (byte) 7), 500L);
    }

    public y54 getEndCloseView() {
        return this.a;
    }
}

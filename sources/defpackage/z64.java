package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class z64 extends FrameLayout {
    public final y64 a;
    public final TransitionSet b;
    public boolean c;

    public z64(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        y64 y64Var = new y64(activity);
        this.a = y64Var;
        addView(y64Var, nqh.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new z5((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) h63.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        y64 y64Var = this.a;
        y64Var.w = 255;
        y64Var.n = -1;
        y64Var.s = 0;
        y64Var.r = nm.M(8.0f);
        ViewGroup.LayoutParams layoutParams = y64Var.getLayoutParams();
        layoutParams.width = -1;
        y64Var.setLayoutParams(layoutParams);
        nm.i3(new b04(this, onClickListener, (byte) 9), 500L);
    }

    public y64 getEndCloseView() {
        return this.a;
    }
}

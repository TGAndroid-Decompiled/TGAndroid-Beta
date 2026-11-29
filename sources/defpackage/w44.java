package defpackage;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class w44 extends FrameLayout {
    public final v44 a;
    public final TransitionSet b;
    public boolean c;

    public w44(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        v44 v44Var = new v44(activity);
        this.a = v44Var;
        addView(v44Var, dve.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) r53.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        v44 v44Var = this.a;
        v44Var.w = 255;
        v44Var.n = -1;
        v44Var.s = 0;
        v44Var.r = hm.L(8.0f);
        ViewGroup.LayoutParams layoutParams = v44Var.getLayoutParams();
        layoutParams.width = -1;
        v44Var.setLayoutParams(layoutParams);
        hm.d3(new lx3(this, onClickListener, (byte) 9), 500L);
    }

    public v44 getEndCloseView() {
        return this.a;
    }
}

package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class wa7 extends mrc {
    public final rb7 W;

    public wa7(rb7 rb7Var, Context context, nb7 nb7Var) {
        super(context, nb7Var);
        this.W = rb7Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i = 0;
        while (true) {
            View[] viewArr = this.W.f.e;
            if (i < viewArr.length) {
                View view = viewArr[i];
                if (view != null) {
                    lb7 lb7Var = (lb7) view;
                    if (lb7Var.a == 0) {
                        z = lb7Var.e.i;
                        break;
                    }
                }
                i++;
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            return false;
        }
        return B(motionEvent);
    }

    @Override
    public final void t() {
        View view = this.e[0];
        if (view instanceof lb7) {
            ((lb7) view).e.U();
        }
    }

    @Override
    public final void v(boolean z) {
        rb7 rb7Var = this.W;
        rb7Var.e.setSelectedTab(rb7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof lb7) {
            ((lb7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof lb7) {
            ((lb7) view2).e.F();
        }
    }
}

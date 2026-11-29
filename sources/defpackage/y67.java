package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class y67 extends xlc {
    public final t77 W;

    public y67(t77 t77Var, Context context, p77 p77Var) {
        super(context, p77Var);
        this.W = t77Var;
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
                    n77 n77Var = (n77) view;
                    if (n77Var.a == 0) {
                        z = n77Var.e.i;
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
        return C(motionEvent);
    }

    @Override
    public final void v() {
        View view = this.e[0];
        if (view instanceof n77) {
            ((n77) view).e.U();
        }
    }

    @Override
    public final void x(boolean z) {
        t77 t77Var = this.W;
        t77Var.e.setSelectedTab(t77Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof n77) {
            ((n77) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof n77) {
            ((n77) view2).e.F();
        }
    }
}

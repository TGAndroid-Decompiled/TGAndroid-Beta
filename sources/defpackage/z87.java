package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class z87 extends voc {
    public final u97 W;

    public z87(u97 u97Var, Context context, q97 q97Var) {
        super(context, q97Var);
        this.W = u97Var;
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
                    o97 o97Var = (o97) view;
                    if (o97Var.a == 0) {
                        z = o97Var.e.i;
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
        return A(motionEvent);
    }

    @Override
    public final void t() {
        View view = this.e[0];
        if (view instanceof o97) {
            ((o97) view).e.U();
        }
    }

    @Override
    public final void v(boolean z) {
        u97 u97Var = this.W;
        u97Var.e.setSelectedTab(u97Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof o97) {
            ((o97) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof o97) {
            ((o97) view2).e.F();
        }
    }
}

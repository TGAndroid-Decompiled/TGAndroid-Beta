package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class wh7 extends o4d {
    public final si7 c0;

    public wh7(si7 si7Var, Context context, oi7 oi7Var) {
        super(context, oi7Var);
        this.c0 = si7Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i = 0;
        while (true) {
            View[] viewArr = this.c0.f.e;
            if (i < viewArr.length) {
                View view = viewArr[i];
                if (view != null) {
                    mi7 mi7Var = (mi7) view;
                    if (mi7Var.a == 0) {
                        z = mi7Var.e.i;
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
    public final void u() {
        View view = this.e[0];
        if (view instanceof mi7) {
            ((mi7) view).e.U();
        }
    }

    @Override
    public final void w(boolean z) {
        si7 si7Var = this.c0;
        si7Var.e.setSelectedTab(si7Var.f.getPositionAnimated());
        View[] viewArr = this.e;
        View view = viewArr[0];
        if (view instanceof mi7) {
            ((mi7) view).e.F();
        }
        View view2 = viewArr[1];
        if (view2 instanceof mi7) {
            ((mi7) view2).e.F();
        }
    }
}

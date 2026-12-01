package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
public final class vy0 extends a {
    public final sra I1;
    public final zy0 J1;

    public vy0(zy0 zy0Var, Context context, sra sraVar) {
        super(context, null);
        this.J1 = zy0Var;
        this.I1 = sraVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zy0 zy0Var = this.J1;
        if (zy0Var.B1 && zy0Var.C1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.I1.invalidate();
        }
    }

    @Override
    public final void setTag(Object obj) {
        super.setTag(obj);
        this.J1.Q0();
    }
}

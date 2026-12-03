package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class z04 extends y04 {
    public final a14 P;

    public z04(a14 a14Var, Context context, int i) {
        super(a14Var.s, context, i);
        this.P = a14Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}

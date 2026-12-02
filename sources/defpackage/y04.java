package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class y04 extends x04 {
    public final z04 P;

    public y04(z04 z04Var, Context context, int i) {
        super(z04Var.s, context, i);
        this.P = z04Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}

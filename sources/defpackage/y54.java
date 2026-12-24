package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class y54 extends x54 {
    public final z54 S;

    public y54(z54 z54Var, Context context, int i) {
        super(z54Var.s, context, i);
        this.S = z54Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}

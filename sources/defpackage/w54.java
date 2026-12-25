package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class w54 extends v54 {
    public final x54 S;

    public w54(x54 x54Var, Context context, int i) {
        super(x54Var.s, context, i);
        this.S = x54Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}

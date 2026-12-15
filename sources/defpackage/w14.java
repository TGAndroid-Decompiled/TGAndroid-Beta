package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class w14 extends v14 {
    public final x14 P;

    public w14(x14 x14Var, Context context, int i) {
        super(x14Var.s, context, i);
        this.P = x14Var;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}

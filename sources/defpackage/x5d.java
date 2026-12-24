package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class x5d extends so3 {
    public final y5d M;

    public x5d(y5d y5dVar, Context context) {
        super(context);
        this.M = y5dVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.M.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}

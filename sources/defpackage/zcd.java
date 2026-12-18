package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class zcd extends gr3 {
    public final add P;

    public zcd(add addVar, Context context) {
        super(context);
        this.P = addVar;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.P.y && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}

package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class w00 extends x15 {
    public final byte B0;

    public w00(Context context, int i, wue wueVar, byte b) {
        super(i, wueVar, context);
        this.B0 = b;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.B0;
        return false;
    }
}

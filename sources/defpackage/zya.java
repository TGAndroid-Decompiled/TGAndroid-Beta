package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public final class zya extends LinearLayout {
    public final byte a;
    public final p0b b;

    public zya(p0b p0bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = p0bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                if (!p0bVar.S2.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
                if (!p0bVar.S2.c(1)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!p0bVar.S2.c(2)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (!p0bVar.S2.c(3)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}

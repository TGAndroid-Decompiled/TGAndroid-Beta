package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public final class w0b extends LinearLayout {
    public final byte a;
    public final m2b b;

    public w0b(m2b m2bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = m2bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        m2b m2bVar = this.b;
        switch (b) {
            case 0:
                if (!m2bVar.S2.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
                if (!m2bVar.S2.c(1)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!m2bVar.S2.c(2)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (!m2bVar.S2.c(3)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}

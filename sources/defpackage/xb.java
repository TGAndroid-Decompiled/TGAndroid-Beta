package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class xb extends f81 {
    public final byte p0;

    public xb(Context context, boolean z, h8c h8cVar, byte b) {
        super(h8cVar, context, z);
        this.p0 = b;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.p0) {
            case 1:
                if (!this.h0) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                return super.dispatchTouchEvent(motionEvent);
        }
    }

    @Override
    public final boolean j() {
        switch (this.p0) {
            case 0:
            case 3:
                return false;
            default:
                return super.j();
        }
    }
}

package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class y11 extends dga {
    public final byte q0;

    public y11(Context context, z8c z8cVar) {
        super(z8cVar, context, false);
        this.q0 = (byte) 3;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.q0) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return d(motionEvent);
            case 1:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return d(motionEvent);
            case 2:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return d(motionEvent);
            default:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                return d(motionEvent);
        }
    }

    public y11(Context context, boolean z, z6c z6cVar, byte b) {
        super(z6cVar, context, z);
        this.q0 = b;
    }

    public y11(Context context) {
        super(context);
        this.q0 = (byte) 1;
    }
}

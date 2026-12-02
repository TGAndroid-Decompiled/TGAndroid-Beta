package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class zz0 extends f4a {
    public final byte n0;

    public zz0(Context context, ovb ovbVar) {
        super(ovbVar, context, false);
        this.n0 = (byte) 3;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.n0) {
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

    public zz0(Context context, boolean z, stb stbVar, byte b) {
        super(stbVar, context, z);
        this.n0 = b;
    }

    public zz0(Context context) {
        super(context);
        this.n0 = (byte) 1;
    }
}

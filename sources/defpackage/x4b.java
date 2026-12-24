package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public final class x4b extends LinearLayout {
    public final byte a;
    public final o6b b;

    public x4b(o6b o6bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = o6bVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        o6b o6bVar = this.b;
        switch (b) {
            case 0:
                if (!o6bVar.Z2.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
                if (!o6bVar.Z2.c(1)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!o6bVar.Z2.c(2)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (!o6bVar.Z2.c(3)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}

package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
public final class xab extends LinearLayout {
    public final byte a;
    public final pcb b;

    public xab(pcb pcbVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pcbVar;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b = this.a;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                if (!pcbVar.a3.c(0)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 1:
                if (!pcbVar.a3.c(1)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            case 2:
                if (!pcbVar.a3.c(2)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
            default:
                if (!pcbVar.a3.c(3)) {
                    return false;
                }
                return super.dispatchTouchEvent(motionEvent);
        }
    }
}

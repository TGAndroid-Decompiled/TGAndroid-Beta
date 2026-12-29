package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class yda extends ajf {
    public boolean A0;
    public final dea B0;
    public final dea C0;

    public yda(dea deaVar, Context context) {
        super(context);
        this.C0 = deaVar;
        this.B0 = deaVar;
    }

    public final boolean A(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.A0 = true;
        }
        if (this.A0 && this.B0.y <= 0) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final boolean B(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.A0 = true;
        }
        if (this.A0 && this.B0.y <= 0) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float y = motionEvent.getY();
        currentTopOffset = this.C0.getCurrentTopOffset();
        if (y < currentTopOffset && motionEvent.getAction() == 0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        dea deaVar = this.C0;
        currentTopOffset = deaVar.getCurrentTopOffset();
        if (y >= currentTopOffset) {
            currentTopOffset2 = deaVar.getCurrentTopOffset();
            if (Math.abs(currentTopOffset2 - deaVar.d) > nm.M(1.0f)) {
                return false;
            }
            return A(motionEvent);
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float currentTopOffset2;
        float y = motionEvent.getY();
        dea deaVar = this.C0;
        currentTopOffset = deaVar.getCurrentTopOffset();
        if (y >= currentTopOffset) {
            currentTopOffset2 = deaVar.getCurrentTopOffset();
            if (Math.abs(currentTopOffset2 - deaVar.d) > nm.M(1.0f)) {
                return false;
            }
            return B(motionEvent);
        }
        return false;
    }
}

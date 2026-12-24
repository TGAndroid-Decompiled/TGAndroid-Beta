package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class yea extends yvc {
    public boolean x0;
    public final dfa y0;
    public final dfa z0;

    public yea(dfa dfaVar, Context context) {
        super(context);
        this.z0 = dfaVar;
        this.y0 = dfaVar;
    }

    public final boolean A(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.x0 = true;
        }
        if (this.x0 && this.y0.y <= 0) {
            try {
                return super.onInterceptTouchEvent(motionEvent);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final boolean B(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.x0 = true;
        }
        if (this.x0 && this.y0.y <= 0) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float currentTopOffset;
        float y = motionEvent.getY();
        currentTopOffset = this.z0.getCurrentTopOffset();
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
        dfa dfaVar = this.z0;
        currentTopOffset = dfaVar.getCurrentTopOffset();
        if (y >= currentTopOffset) {
            currentTopOffset2 = dfaVar.getCurrentTopOffset();
            if (Math.abs(currentTopOffset2 - dfaVar.d) > bm.M(1.0f)) {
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
        dfa dfaVar = this.z0;
        currentTopOffset = dfaVar.getCurrentTopOffset();
        if (y >= currentTopOffset) {
            currentTopOffset2 = dfaVar.getCurrentTopOffset();
            if (Math.abs(currentTopOffset2 - dfaVar.d) > bm.M(1.0f)) {
                return false;
            }
            return B(motionEvent);
        }
        return false;
    }
}

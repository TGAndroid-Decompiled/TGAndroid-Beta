package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class xhb extends u99 {
    public boolean f3;
    public boolean g3;
    public final aib h3;

    public xhb(aib aibVar, Context context) {
        super(context, null);
        this.h3 = aibVar;
    }

    @Override
    public final void n0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        ebb ebbVar = this.h3.d;
        if (ebbVar != null) {
            ebbVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vx2 previewDelegate;
        xx2 e = xx2.e();
        aib aibVar = this.h3;
        xhb xhbVar = aibVar.e;
        previewDelegate = aibVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, xhbVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }
}

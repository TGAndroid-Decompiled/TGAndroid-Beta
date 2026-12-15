package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class yob extends dg9 {
    public boolean g3;
    public boolean h3;
    public final bpb i3;

    public yob(bpb bpbVar, Context context) {
        super(context, null);
        this.i3 = bpbVar;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        gz2 previewDelegate;
        iz2 e = iz2.e();
        bpb bpbVar = this.i3;
        yob yobVar = bpbVar.e;
        previewDelegate = bpbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, yobVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void p0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.g3 == canScrollHorizontally && this.h3 == canScrollHorizontally2) {
            return;
        }
        iib iibVar = this.i3.d;
        if (iibVar != null) {
            iibVar.invalidate();
        }
        this.g3 = canScrollHorizontally;
        this.h3 = canScrollHorizontally2;
    }
}

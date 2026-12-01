package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class wjb extends qb9 {
    public boolean f3;
    public boolean g3;
    public final zjb h3;

    public wjb(zjb zjbVar, Context context) {
        super(context, null);
        this.h3 = zjbVar;
    }

    @Override
    public final void o0(int i) {
        boolean canScrollHorizontally = canScrollHorizontally(-1);
        boolean canScrollHorizontally2 = canScrollHorizontally(1);
        if (this.f3 == canScrollHorizontally && this.g3 == canScrollHorizontally2) {
            return;
        }
        edb edbVar = this.h3.d;
        if (edbVar != null) {
            edbVar.invalidate();
        }
        this.f3 = canScrollHorizontally;
        this.g3 = canScrollHorizontally2;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        tx2 previewDelegate;
        vx2 e = vx2.e();
        zjb zjbVar = this.h3;
        wjb wjbVar = zjbVar.e;
        previewDelegate = zjbVar.getPreviewDelegate();
        boolean h = e.h(motionEvent, wjbVar, previewDelegate, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }
}

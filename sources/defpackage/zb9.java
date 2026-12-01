package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public class zb9 extends boc {
    public final xpa W;
    public boolean a0;
    public View b0;
    public View c0;

    public zb9(Context context, atb atbVar, xpa xpaVar) {
        super(context, atbVar);
        this.W = xpaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void A(int i) {
        xpa xpaVar = this.W;
        xpaVar.g("PAGER_TAB_END");
        xpaVar.s();
    }

    @Override
    public final boolean B(MotionEvent motionEvent) {
        boolean z = this.I;
        boolean B = super.B(motionEvent);
        if (z && !this.I && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.b0 = view;
                this.c0 = view2;
                xpa xpaVar = this.W;
                xpaVar.g("PAGER_DRAG_ABORTED");
                xpaVar.s();
            }
        }
        return B;
    }

    @Override
    public final void F(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.F(view, f);
        invalidate();
    }

    public final void L(View view) {
        this.b0 = null;
        this.c0 = null;
        xpa xpaVar = this.W;
        xpaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (xpaVar.P == null) {
            return;
        }
        if (xpaVar.e0) {
            xpaVar.i("page_bound");
        }
        RecyclerView i = xpaVar.P.i(view);
        xpaVar.b(i);
        xpaVar.P.p(i);
        xpaVar.s();
    }

    public final void M(MotionEvent motionEvent) {
        String str;
        if (motionEvent != null && motionEvent.getActionMasked() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            xpa xpaVar = this.W;
            boolean o = xpaVar.o(x, y);
            this.a0 = o;
            if (o) {
                str = "PAGER_DOWN_COMMON";
            } else {
                str = "PAGER_DOWN_PAGE";
            }
            xpaVar.g(str);
        }
    }

    @Override
    public final boolean c(MotionEvent motionEvent) {
        if (!this.a0 && this.W.c()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        xpa xpaVar = this.W;
        canvas.clipRect(x, -xpaVar.getTopBleed(), view.getX() + view.getWidth(), xpaVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        M(motionEvent);
        if (!this.a0 && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        xpa xpaVar = this.W;
        if (motionEvent == null) {
            xpaVar.g("PAGER_CANCEL_NULL");
            this.a0 = false;
            return B(null);
        }
        M(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            if (motionEvent.getActionMasked() == 1) {
                str = "PAGER_UP";
            } else {
                str = "PAGER_CANCEL";
            }
            xpaVar.g(str);
        }
        if (this.a0 || !B(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void t() {
        xpa xpaVar = this.W;
        xpaVar.g("PAGER_SCROLL_END");
        xpaVar.s();
    }

    @Override
    public final void u() {
        this.b0 = null;
        this.c0 = null;
    }

    @Override
    public final void v(boolean z) {
        this.W.s();
    }
}

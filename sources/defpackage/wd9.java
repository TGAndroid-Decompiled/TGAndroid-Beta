package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public class wd9 extends mqc {
    public final tra W;
    public boolean a0;
    public View b0;
    public View c0;

    public wd9(Context context, hvb hvbVar, tra traVar) {
        super(context, hvbVar);
        this.W = traVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final boolean A(MotionEvent motionEvent) {
        boolean z = this.I;
        boolean A = super.A(motionEvent);
        if (z && !this.I && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.b0 = view;
                this.c0 = view2;
                tra traVar = this.W;
                traVar.g("PAGER_DRAG_ABORTED");
                traVar.s();
            }
        }
        return A;
    }

    @Override
    public final void E(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.E(view, f);
        invalidate();
    }

    public final void K(View view) {
        this.b0 = null;
        this.c0 = null;
        tra traVar = this.W;
        traVar.f("PAGE_BOUND", view, 0, 0, true);
        if (traVar.P == null) {
            return;
        }
        if (traVar.e0) {
            traVar.i("page_bound");
        }
        RecyclerView h = traVar.P.h(view);
        traVar.b(h);
        traVar.P.q(h);
        traVar.s();
    }

    public final void L(MotionEvent motionEvent) {
        String str;
        if (motionEvent != null && motionEvent.getActionMasked() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            tra traVar = this.W;
            boolean o = traVar.o(x, y);
            this.a0 = o;
            if (o) {
                str = "PAGER_DOWN_COMMON";
            } else {
                str = "PAGER_DOWN_PAGE";
            }
            traVar.g(str);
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
        tra traVar = this.W;
        canvas.clipRect(x, -traVar.getTopBleed(), view.getX() + view.getWidth(), traVar.getBottomBleed() + getHeight());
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
        L(motionEvent);
        if (!this.a0 && super.onInterceptTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        tra traVar = this.W;
        if (motionEvent == null) {
            traVar.g("PAGER_CANCEL_NULL");
            this.a0 = false;
            return A(null);
        }
        L(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            if (motionEvent.getActionMasked() == 1) {
                str = "PAGER_UP";
            } else {
                str = "PAGER_CANCEL";
            }
            traVar.g(str);
        }
        if (this.a0 || !A(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void t() {
        tra traVar = this.W;
        traVar.g("PAGER_SCROLL_END");
        traVar.s();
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

    @Override
    public final void z(int i) {
        tra traVar = this.W;
        traVar.g("PAGER_TAB_END");
        traVar.s();
    }
}

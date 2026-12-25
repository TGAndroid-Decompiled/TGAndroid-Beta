package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
public final class we7 extends un9 {
    public boolean i3;
    public boolean j3;
    public int k3;
    public int l3;
    public final xe7 m3;

    public we7(xe7 xe7Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.m3 = xe7Var;
        setOnScrollListener(new zs2(this, (byte) 27));
        i(new ve7(this));
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        xe7 xe7Var = this.m3;
        ne7 ne7Var = xe7Var.f;
        ma8 ma8Var = xe7Var.e;
        boolean z2 = xe7Var.c.t;
        boolean z3 = this.j3;
        if (!z2 ? z3 || ma8Var == null || ma8Var.e == null || !ma8Var.f || motionEvent.getY() >= ma8Var.e.getBottom() : z3 || ma8Var == null || ma8Var.e == null || !ma8Var.f || motionEvent.getY() <= ma8Var.e.getTop()) {
            if (!this.i3 && n13.e().h(motionEvent, xe7Var.b, null, this.r2)) {
                z = true;
            } else {
                z = false;
            }
            if (((ne7Var.N() && motionEvent.getAction() == 0) || motionEvent.getAction() == 2) && ne7Var.N()) {
                if (ne7Var.r0 == null) {
                    h74 h74Var = new h74(ne7Var, ne7Var.f, ne7Var.n, ne7Var.r, (byte) 1);
                    ne7Var.r0 = h74Var;
                    h74Var.a();
                }
                ne7Var.r0.b();
            }
            if (super.onInterceptTouchEvent(motionEvent) || z) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M0;
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        xe7 xe7Var = this.m3;
        boolean g = xe7Var.g();
        bi6 currentLayoutManager = xe7Var.getCurrentLayoutManager();
        if (g) {
            M0 = currentLayoutManager.K0();
        } else {
            M0 = currentLayoutManager.M0();
        }
        View m = currentLayoutManager.m(M0);
        if (m != null) {
            int top = m.getTop();
            if (g) {
                i6 = 0;
            } else {
                i6 = this.l3 - i8;
            }
            i5 = top - i6;
        } else {
            i5 = 0;
        }
        super.onLayout(z, i, i2, i3, i4);
        if (xe7Var.M) {
            xe7Var.L = true;
            currentLayoutManager.g1(0, 100000);
            super.onLayout(false, i, i2, i3, i4);
            xe7Var.L = false;
            xe7Var.M = false;
        } else if (M0 != -1 && i7 == this.k3 && i8 - this.l3 != 0) {
            xe7Var.L = true;
            currentLayoutManager.h1(M0, i5, false);
            super.onLayout(false, i, i2, i3, i4);
            xe7Var.L = false;
        }
        this.l3 = i8;
        this.k3 = i7;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        xe7 xe7Var = this.m3;
        ma8 ma8Var = xe7Var.e;
        if (ma8Var != null) {
            ma8Var.d = Integer.valueOf(size);
            wb wbVar = ma8Var.e;
            if (wbVar != null) {
                wbVar.requestLayout();
            }
        }
        float min = (int) Math.min(cn.M(126.0f), cn.q.y * 0.22f);
        xe7Var.w = min;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size + ((int) min), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xe7 xe7Var = this.m3;
        ma8 ma8Var = xe7Var.e;
        boolean z = xe7Var.c.t;
        boolean z2 = this.j3;
        if (z) {
            if (!z2 && ma8Var != null && ma8Var.e != null && ma8Var.f && motionEvent.getY() > ma8Var.e.getTop()) {
                return false;
            }
        } else if (!z2 && ma8Var != null && ma8Var.e != null && ma8Var.f && motionEvent.getY() < ma8Var.e.getBottom()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void q0(int i) {
        xe7 xe7Var = this.m3;
        xe7Var.invalidate();
        xe7Var.b();
    }

    @Override
    public final void requestLayout() {
        if (this.m3.L) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        xe7 xe7Var = this.m3;
        xe7Var.invalidate();
        xe7Var.b();
    }
}

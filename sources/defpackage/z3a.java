package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
public abstract class z3a extends HorizontalScrollView {
    public boolean a;
    public LinearLayout b;
    public ValueAnimator c;
    public boolean d;
    public int e;
    public ValueAnimator f;

    public z3a(Context context) {
        super(context);
        this.e = -1;
    }

    public final void a(int i) {
        if (this.e != i) {
            this.e = i;
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (getScrollX() == i) {
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(getScrollX(), i);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new e29(this, (byte) 22));
            this.f.setInterpolator(f73.h);
            this.f.setDuration(250L);
            this.f.addListener(new z09(this, (byte) 11));
            this.f.start();
        }
    }

    public final void b(int i, int i2) {
        int measuredWidth;
        if (getChildCount() > 0) {
            int M = bm.M(50.0f);
            if (i < getScrollX() + M) {
                measuredWidth = i - M;
            } else {
                if (i2 > (getMeasuredWidth() - M) + getScrollX()) {
                    measuredWidth = (i2 - getMeasuredWidth()) + M;
                } else {
                    return;
                }
            }
            a(m4f.b(measuredWidth, 0, getChildAt(0).getMeasuredWidth() - getMeasuredWidth()));
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        qm qmVar;
        hm hmVar;
        db9 db9Var;
        ValueAnimator valueAnimator;
        int childCount = this.b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.b.getChildAt(i);
            if (childAt instanceof u14) {
                u14 u14Var = (u14) childAt;
                if (childAt.getRight() - getScrollX() > 0 && childAt.getLeft() - getScrollX() < getMeasuredWidth()) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.d && ((valueAnimator = this.c) == null || !valueAnimator.isRunning())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!u14Var.E && z && (db9Var = u14Var.e) != null && !db9Var.l0 && !z2) {
                    u14Var.e.P(true, 0.0f);
                    u14Var.e.start();
                }
                if (u14Var.E != z) {
                    u14Var.E = z;
                    if (z) {
                        u14Var.invalidate();
                        wt8 wt8Var = u14Var.f;
                        if (wt8Var != null) {
                            wt8Var.invalidate();
                        }
                        wt8 wt8Var2 = u14Var.f;
                        if (wt8Var2 != null && (qmVar = u14Var.x) != null && (hmVar = qmVar.k) != null) {
                            wt8Var2.setImageReceiver(hmVar);
                        }
                        mf0 mf0Var = u14Var.d;
                        if (mf0Var != null) {
                            mf0Var.invalidate();
                        }
                    } else {
                        u14Var.b();
                    }
                    u14Var.c();
                }
            }
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        c();
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if ((Math.abs(i2 - i4) < 2 || i2 >= getMeasuredHeight() || i2 == 0) && !this.a) {
            requestDisallowInterceptTouchEvent(false);
        }
        c();
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 1) {
            motionEvent.getAction();
        }
        return super.onTouchEvent(motionEvent);
    }
}

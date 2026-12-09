package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
public abstract class z2a extends HorizontalScrollView {
    public boolean a;
    public LinearLayout b;
    public ValueAnimator c;
    public boolean d;
    public int e;
    public ValueAnimator f;

    public z2a(Context context) {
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
            ofFloat.addUpdateListener(new f09(this, (byte) 23));
            this.f.setInterpolator(t63.h);
            this.f.setDuration(250L);
            this.f.addListener(new h39(this, (byte) 10));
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
            a(r2f.b(measuredWidth, 0, getChildAt(0).getMeasuredWidth() - getMeasuredWidth()));
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        qm qmVar;
        hm hmVar;
        ia9 ia9Var;
        ValueAnimator valueAnimator;
        int childCount = this.b.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.b.getChildAt(i);
            if (childAt instanceof h14) {
                h14 h14Var = (h14) childAt;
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
                if (!h14Var.E && z && (ia9Var = h14Var.e) != null && !ia9Var.l0 && !z2) {
                    h14Var.e.P(true, 0.0f);
                    h14Var.e.start();
                }
                if (h14Var.E != z) {
                    h14Var.E = z;
                    if (z) {
                        h14Var.invalidate();
                        dt8 dt8Var = h14Var.f;
                        if (dt8Var != null) {
                            dt8Var.invalidate();
                        }
                        dt8 dt8Var2 = h14Var.f;
                        if (dt8Var2 != null && (qmVar = h14Var.x) != null && (hmVar = qmVar.k) != null) {
                            dt8Var2.setImageReceiver(hmVar);
                        }
                        lf0 lf0Var = h14Var.d;
                        if (lf0Var != null) {
                            lf0Var.invalidate();
                        }
                    } else {
                        h14Var.b();
                    }
                    h14Var.c();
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

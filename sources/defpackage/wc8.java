package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Property;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class wc8 extends rqa {
    public int m0;
    public boolean n0;
    public boolean o0;
    public int p0;
    public int q0;
    public VelocityTracker r0;
    public boolean s0;
    public final yc8 t0;

    public wc8(yc8 yc8Var, Context context) {
        super(context, null);
        this.t0 = yc8Var;
    }

    public final boolean X() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc8.X():boolean");
    }

    public final boolean Y(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        yc8 yc8Var = this.t0;
        xc8[] xc8VarArr = yc8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = yc8Var.h;
        SparseIntArray sparseIntArray = scrollSlidingTextTabStrip.P;
        int i2 = scrollSlidingTextTabStrip.n;
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        int i3 = sparseIntArray.get(i2 + i, -1);
        if (i3 < 0) {
            return false;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        this.o0 = false;
        this.n0 = true;
        this.p0 = (int) motionEvent.getX();
        aVar = ((e) yc8Var).actionBar;
        aVar.setEnabled(false);
        yc8Var.h.setEnabled(false);
        xc8 xc8Var = xc8VarArr[1];
        xc8Var.b = i3;
        xc8Var.setVisibility(0);
        yc8Var.w = z;
        yc8Var.n0(true);
        if (z) {
            xc8VarArr[1].setTranslationX(xc8VarArr[0].getMeasuredWidth());
            return true;
        }
        xc8VarArr[1].setTranslationX(-xc8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        yc8 yc8Var = this.t0;
        aVar = ((e) yc8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) yc8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, xrb.j0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        yc8 yc8Var = this.t0;
        Paint paint = yc8Var.f;
        paint.setColor(xrb.w0(null, xrb.a7, false));
        aVar = ((e) yc8Var).actionBar;
        aVar2 = ((e) yc8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + aVar.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!X() && !this.t0.h.I && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r15, int r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc8.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zm5 zm5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        xc8 xc8Var;
        xc8 xc8Var2;
        int measuredWidth2;
        xc8 xc8Var3;
        xc8 xc8Var4;
        boolean z2;
        boolean z3;
        int i;
        yc8 yc8Var = this.t0;
        xc8[] xc8VarArr = yc8Var.n;
        zm5Var = ((e) yc8Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) zm5Var).h() || X()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.r0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.r0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.n0 && !this.o0) {
            this.m0 = motionEvent.getPointerId(0);
            this.o0 = true;
            this.p0 = (int) motionEvent.getX();
            this.q0 = (int) motionEvent.getY();
            this.r0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.m0) {
            int x = (int) (motionEvent.getX() - this.p0);
            int abs = Math.abs(((int) motionEvent.getY()) - this.q0);
            if (this.n0 && (!yc8Var.w ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!Y(motionEvent, z3)) {
                    this.o0 = true;
                    this.n0 = false;
                    xc8VarArr[0].setTranslationX(0.0f);
                    xc8 xc8Var5 = xc8VarArr[1];
                    if (yc8Var.w) {
                        i = xc8VarArr[0].getMeasuredWidth();
                    } else {
                        i = -xc8VarArr[0].getMeasuredWidth();
                    }
                    xc8Var5.setTranslationX(i);
                    yc8Var.h.i(0.0f, xc8VarArr[1].b);
                }
            }
            if (this.o0 && !this.n0) {
                if (Math.abs(x) >= hl.a1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    Y(motionEvent, z4);
                }
            } else if (this.n0) {
                xc8VarArr[0].setTranslationX(x);
                if (yc8Var.w) {
                    xc8VarArr[1].setTranslationX(xc8VarArr[0].getMeasuredWidth() + x);
                } else {
                    xc8VarArr[1].setTranslationX(x - xc8VarArr[0].getMeasuredWidth());
                }
                yc8Var.h.i(Math.abs(x) / xc8VarArr[0].getMeasuredWidth(), xc8VarArr[1].b);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.m0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.r0.computeCurrentVelocity(1000, yc8Var.y);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.r0.getXVelocity();
                f2 = this.r0.getYVelocity();
                if (!this.n0 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    if (f < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Y(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.n0) {
                float x2 = xc8VarArr[0].getX();
                yc8Var.r = new AnimatorSet();
                if (Math.abs(x2) < xc8VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                yc8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = yc8Var.w;
                    AnimatorSet animatorSet = yc8Var.r;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(xc8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(xc8VarArr[1], property, xc8Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(xc8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(xc8VarArr[1], property, -xc8Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = xc8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = yc8Var.w;
                    AnimatorSet animatorSet2 = yc8Var.r;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(xc8VarArr[0], property, -xc8Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(xc8VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(xc8VarArr[0], property, xc8Var.getMeasuredWidth()), ObjectAnimator.ofFloat(xc8VarArr[1], property, 0.0f));
                    }
                }
                yc8Var.r.setInterpolator(yc8.E);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (hl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                yc8Var.r.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                yc8Var.r.addListener(new sb8(this, (byte) 2));
                yc8Var.r.start();
                yc8Var.s = true;
                this.n0 = false;
            } else {
                this.o0 = false;
                aVar = ((e) yc8Var).actionBar;
                aVar.setEnabled(true);
                yc8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.r0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.r0 = null;
            }
        }
        return this.n0;
    }

    @Override
    public final void requestLayout() {
        if (this.s0) {
            return;
        }
        super.requestLayout();
    }
}

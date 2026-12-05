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
public final class yf8 extends bua {
    public int q0;
    public boolean r0;
    public boolean s0;
    public int t0;
    public int u0;
    public VelocityTracker v0;
    public boolean w0;
    public final ag8 x0;

    public yf8(ag8 ag8Var, Context context) {
        super(context, null);
        this.x0 = ag8Var;
    }

    public final boolean Z() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf8.Z():boolean");
    }

    public final boolean a0(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        ag8 ag8Var = this.x0;
        zf8[] zf8VarArr = ag8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ag8Var.h;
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
        this.s0 = false;
        this.r0 = true;
        this.t0 = (int) motionEvent.getX();
        aVar = ((e) ag8Var).actionBar;
        aVar.setEnabled(false);
        ag8Var.h.setEnabled(false);
        zf8 zf8Var = zf8VarArr[1];
        zf8Var.e = i3;
        zf8Var.setVisibility(0);
        ag8Var.w = z;
        ag8Var.o0(true);
        if (z) {
            zf8VarArr[1].setTranslationX(zf8VarArr[0].getMeasuredWidth());
            return true;
        }
        zf8VarArr[1].setTranslationX(-zf8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        ag8 ag8Var = this.x0;
        aVar = ((e) ag8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) ag8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, lvb.j0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        ag8 ag8Var = this.x0;
        Paint paint = ag8Var.f;
        paint.setColor(lvb.w0(null, lvb.a7, false));
        aVar = ((e) ag8Var).actionBar;
        aVar2 = ((e) ag8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + aVar.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!Z() && !this.x0.h.I && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r15, int r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf8.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zo5 zo5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        zf8 zf8Var;
        zf8 zf8Var2;
        int measuredWidth2;
        zf8 zf8Var3;
        zf8 zf8Var4;
        boolean z2;
        boolean z3;
        int i;
        ag8 ag8Var = this.x0;
        zf8[] zf8VarArr = ag8Var.n;
        zo5Var = ((e) ag8Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) zo5Var).h() || Z()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.v0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.v0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.r0 && !this.s0) {
            this.q0 = motionEvent.getPointerId(0);
            this.s0 = true;
            this.t0 = (int) motionEvent.getX();
            this.u0 = (int) motionEvent.getY();
            this.v0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.q0) {
            int x = (int) (motionEvent.getX() - this.t0);
            int abs = Math.abs(((int) motionEvent.getY()) - this.u0);
            if (this.r0 && (!ag8Var.w ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!a0(motionEvent, z3)) {
                    this.s0 = true;
                    this.r0 = false;
                    zf8VarArr[0].setTranslationX(0.0f);
                    zf8 zf8Var5 = zf8VarArr[1];
                    if (ag8Var.w) {
                        i = zf8VarArr[0].getMeasuredWidth();
                    } else {
                        i = -zf8VarArr[0].getMeasuredWidth();
                    }
                    zf8Var5.setTranslationX(i);
                    ag8Var.h.i(0.0f, zf8VarArr[1].e);
                }
            }
            if (this.s0 && !this.r0) {
                if (Math.abs(x) >= pl.b1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    a0(motionEvent, z4);
                }
            } else if (this.r0) {
                zf8VarArr[0].setTranslationX(x);
                if (ag8Var.w) {
                    zf8VarArr[1].setTranslationX(zf8VarArr[0].getMeasuredWidth() + x);
                } else {
                    zf8VarArr[1].setTranslationX(x - zf8VarArr[0].getMeasuredWidth());
                }
                ag8Var.h.i(Math.abs(x) / zf8VarArr[0].getMeasuredWidth(), zf8VarArr[1].e);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.q0 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.v0.computeCurrentVelocity(1000, ag8Var.y);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.v0.getXVelocity();
                f2 = this.v0.getYVelocity();
                if (!this.r0 && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    if (f < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    a0(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.r0) {
                float x2 = zf8VarArr[0].getX();
                ag8Var.r = new AnimatorSet();
                if (Math.abs(x2) < zf8VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                ag8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = ag8Var.w;
                    AnimatorSet animatorSet = ag8Var.r;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zf8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(zf8VarArr[1], property, zf8Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zf8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(zf8VarArr[1], property, -zf8Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = zf8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = ag8Var.w;
                    AnimatorSet animatorSet2 = ag8Var.r;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zf8VarArr[0], property, -zf8Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(zf8VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zf8VarArr[0], property, zf8Var.getMeasuredWidth()), ObjectAnimator.ofFloat(zf8VarArr[1], property, 0.0f));
                    }
                }
                ag8Var.r.setInterpolator(ag8.E);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (pl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                ag8Var.r.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                ag8Var.r.addListener(new e58(this, (byte) 8));
                ag8Var.r.start();
                ag8Var.s = true;
                this.r0 = false;
            } else {
                this.s0 = false;
                aVar = ((e) ag8Var).actionBar;
                aVar.setEnabled(true);
                ag8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.v0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.v0 = null;
            }
        }
        return this.r0;
    }

    @Override
    public final void requestLayout() {
        if (this.w0) {
            return;
        }
        super.requestLayout();
    }
}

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
public final class xj8 extends oya {
    public int U;
    public boolean V;
    public boolean W;
    public int a0;
    public int b0;
    public VelocityTracker c0;
    public boolean d0;
    public final zj8 e0;

    public xj8(zj8 zj8Var, Context context) {
        super(context, null);
        this.e0 = zj8Var;
    }

    public final boolean R() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj8.R():boolean");
    }

    public final boolean S(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        zj8 zj8Var = this.e0;
        yj8[] yj8VarArr = zj8Var.n;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = zj8Var.h;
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
        this.W = false;
        this.V = true;
        this.a0 = (int) motionEvent.getX();
        aVar = ((e) zj8Var).actionBar;
        aVar.setEnabled(false);
        zj8Var.h.setEnabled(false);
        yj8 yj8Var = yj8VarArr[1];
        yj8Var.e = i3;
        yj8Var.setVisibility(0);
        zj8Var.w = z;
        zj8Var.p0(true);
        if (z) {
            yj8VarArr[1].setTranslationX(yj8VarArr[0].getMeasuredWidth());
            return true;
        }
        yj8VarArr[1].setTranslationX(-yj8VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        zj8 zj8Var = this.e0;
        aVar = ((e) zj8Var).actionBar;
        int measuredHeight = aVar.getMeasuredHeight();
        aVar2 = ((e) zj8Var).actionBar;
        float translationY = measuredHeight + ((int) aVar2.getTranslationY());
        canvas.drawLine(0.0f, translationY, getWidth(), translationY, p0c.h0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        zj8 zj8Var = this.e0;
        Paint paint = zj8Var.f;
        paint.setColor(p0c.v0(null, p0c.U6, false));
        aVar = ((e) zj8Var).actionBar;
        aVar2 = ((e) zj8Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + aVar.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!R() && !this.e0.h.I && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj8.onLayout(boolean, int, int, int, int):void");
    }

    @Override
    public final void onMeasure(int r15, int r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj8.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tr5 tr5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        yj8 yj8Var;
        yj8 yj8Var2;
        int measuredWidth2;
        yj8 yj8Var3;
        yj8 yj8Var4;
        boolean z2;
        boolean z3;
        int i;
        zj8 zj8Var = this.e0;
        yj8[] yj8VarArr = zj8Var.n;
        tr5Var = ((e) zj8Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) tr5Var).h() || R()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.c0;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.c0 = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.V && !this.W) {
            this.U = motionEvent.getPointerId(0);
            this.W = true;
            this.a0 = (int) motionEvent.getX();
            this.b0 = (int) motionEvent.getY();
            this.c0.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.U) {
            int x = (int) (motionEvent.getX() - this.a0);
            int abs = Math.abs(((int) motionEvent.getY()) - this.b0);
            if (this.V && (!zj8Var.w ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!S(motionEvent, z3)) {
                    this.W = true;
                    this.V = false;
                    yj8VarArr[0].setTranslationX(0.0f);
                    yj8 yj8Var5 = yj8VarArr[1];
                    if (zj8Var.w) {
                        i = yj8VarArr[0].getMeasuredWidth();
                    } else {
                        i = -yj8VarArr[0].getMeasuredWidth();
                    }
                    yj8Var5.setTranslationX(i);
                    zj8Var.h.j(0.0f, yj8VarArr[1].e);
                }
            }
            if (this.W && !this.V) {
                if (Math.abs(x) >= bm.d1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    S(motionEvent, z4);
                }
            } else if (this.V) {
                yj8VarArr[0].setTranslationX(x);
                if (zj8Var.w) {
                    yj8VarArr[1].setTranslationX(yj8VarArr[0].getMeasuredWidth() + x);
                } else {
                    yj8VarArr[1].setTranslationX(x - yj8VarArr[0].getMeasuredWidth());
                }
                zj8Var.h.j(Math.abs(x) / yj8VarArr[0].getMeasuredWidth(), yj8VarArr[1].e);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.U && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.c0.computeCurrentVelocity(1000, zj8Var.y);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.c0.getXVelocity();
                f2 = this.c0.getYVelocity();
                if (!this.V && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    if (f < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    S(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.V) {
                float x2 = yj8VarArr[0].getX();
                zj8Var.r = new AnimatorSet();
                if (Math.abs(x2) < yj8VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                zj8Var.x = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = zj8Var.w;
                    AnimatorSet animatorSet = zj8Var.r;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(yj8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(yj8VarArr[1], property, yj8Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(yj8VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(yj8VarArr[1], property, -yj8Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = yj8VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = zj8Var.w;
                    AnimatorSet animatorSet2 = zj8Var.r;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(yj8VarArr[0], property, -yj8Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(yj8VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(yj8VarArr[0], property, yj8Var.getMeasuredWidth()), ObjectAnimator.ofFloat(yj8VarArr[1], property, 0.0f));
                    }
                }
                zj8Var.r.setInterpolator(zj8.E);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (bm.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                zj8Var.r.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                zj8Var.r.addListener(new t58(this, (byte) 11));
                zj8Var.r.start();
                zj8Var.s = true;
                this.V = false;
            } else {
                this.W = false;
                aVar = ((e) zj8Var).actionBar;
                aVar.setEnabled(true);
                zj8Var.h.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.c0;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.c0 = null;
            }
        }
        return this.V;
    }

    @Override
    public final void requestLayout() {
        if (this.d0) {
            return;
        }
        super.requestLayout();
    }
}

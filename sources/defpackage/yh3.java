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
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class yh3 extends FrameLayout {
    public int a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public VelocityTracker f;
    public boolean h;
    public final ai3 n;

    public yh3(ai3 ai3Var, Context context) {
        super(context);
        this.n = ai3Var;
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh3.a():boolean");
    }

    public final boolean b(MotionEvent motionEvent, boolean z) {
        int i;
        a aVar;
        ai3 ai3Var = this.n;
        zh3[] zh3VarArr = ai3Var.f;
        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = ai3Var.e;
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
        this.c = false;
        this.b = true;
        this.d = (int) motionEvent.getX();
        aVar = ((e) ai3Var).actionBar;
        aVar.setEnabled(false);
        ai3Var.e.setEnabled(false);
        zh3 zh3Var = zh3VarArr[1];
        zh3Var.f = i3;
        zh3Var.setVisibility(0);
        ai3Var.r = z;
        ai3Var.r0(true);
        if (z) {
            zh3VarArr[1].setTranslationX(zh3VarArr[0].getMeasuredWidth());
            return true;
        }
        zh3VarArr[1].setTranslationX(-zh3VarArr[0].getMeasuredWidth());
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        so5 so5Var;
        so5 so5Var2;
        a aVar;
        a aVar2;
        super.dispatchDraw(canvas);
        ai3 ai3Var = this.n;
        so5Var = ((e) ai3Var).parentLayout;
        if (so5Var != null) {
            so5Var2 = ((e) ai3Var).parentLayout;
            aVar = ((e) ai3Var).actionBar;
            int measuredHeight = aVar.getMeasuredHeight();
            aVar2 = ((e) ai3Var).actionBar;
            ((ActionBarLayout) so5Var2).o(canvas, measuredHeight + ((int) aVar2.getTranslationY()));
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        a aVar;
        a aVar2;
        ai3 ai3Var = this.n;
        Paint paint = ai3Var.d;
        paint.setColor(wtb.w0(null, wtb.d6, false));
        aVar = ((e) ai3Var).actionBar;
        aVar2 = ((e) ai3Var).actionBar;
        canvas.drawRect(0.0f, aVar2.getTranslationY() + aVar.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!a() && !this.n.e.I && !onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        ai3 ai3Var = this.n;
        zh3[] zh3VarArr = ai3Var.f;
        aVar = ((e) ai3Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) ai3Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        this.h = true;
        for (int i3 = 0; i3 < zh3VarArr.length; i3++) {
            zh3 zh3Var = zh3VarArr[i3];
            if (zh3Var != null) {
                mc9 mc9Var = zh3Var.d;
                if (mc9Var != null) {
                    zh3VarArr[i3].d.setPadding(0, measuredHeight - ((ViewGroup.MarginLayoutParams) mc9Var.getLayoutParams()).topMargin, 0, 0);
                }
                s1a s1aVar = zh3VarArr[i3].e;
                if (s1aVar != null) {
                    s1aVar.setPadding(0, measuredHeight, 0, 0);
                }
            }
        }
        sl3 sl3Var = ai3Var.a;
        sl3Var.q4 = measuredHeight;
        sl3Var.c3(true);
        this.h = false;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar3 = ((e) ai3Var).actionBar;
                if (childAt != aVar3) {
                    measureChildWithMargins(childAt, i, 0, i2, 0);
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        so5 so5Var;
        float f;
        float f2;
        a aVar;
        boolean z;
        float measuredWidth;
        zh3 zh3Var;
        zh3 zh3Var2;
        int measuredWidth2;
        zh3 zh3Var3;
        zh3 zh3Var4;
        boolean z2;
        boolean z3;
        int i;
        ai3 ai3Var = this.n;
        zh3[] zh3VarArr = ai3Var.f;
        so5Var = ((e) ai3Var).parentLayout;
        boolean z4 = false;
        if (((ActionBarLayout) so5Var).h() || a()) {
            return false;
        }
        if (motionEvent != null) {
            VelocityTracker velocityTracker = this.f;
            if (velocityTracker == null) {
                velocityTracker = VelocityTracker.obtain();
                this.f = velocityTracker;
            }
            velocityTracker.addMovement(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && !this.b && !this.c) {
            this.a = motionEvent.getPointerId(0);
            this.c = true;
            this.d = (int) motionEvent.getX();
            this.e = (int) motionEvent.getY();
            this.f.clear();
        } else if (motionEvent != null && motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.a) {
            int x = (int) (motionEvent.getX() - this.d);
            int abs = Math.abs(((int) motionEvent.getY()) - this.e);
            if (this.b && (!ai3Var.r ? x < 0 : x > 0)) {
                if (x < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!b(motionEvent, z3)) {
                    this.c = true;
                    this.b = false;
                    zh3VarArr[0].setTranslationX(0.0f);
                    zh3 zh3Var5 = zh3VarArr[1];
                    if (ai3Var.r) {
                        i = zh3VarArr[0].getMeasuredWidth();
                    } else {
                        i = -zh3VarArr[0].getMeasuredWidth();
                    }
                    zh3Var5.setTranslationX(i);
                    ai3Var.e.i(0.0f, zh3VarArr[1].f);
                }
            }
            if (this.c && !this.b) {
                if (Math.abs(x) >= pl.b1(true, 0.3f) && Math.abs(x) > abs) {
                    if (x < 0) {
                        z4 = true;
                    }
                    b(motionEvent, z4);
                }
            } else if (this.b) {
                zh3VarArr[0].setTranslationX(x);
                if (ai3Var.r) {
                    zh3VarArr[1].setTranslationX(zh3VarArr[0].getMeasuredWidth() + x);
                } else {
                    zh3VarArr[1].setTranslationX(x - zh3VarArr[0].getMeasuredWidth());
                }
                ai3Var.e.i(Math.abs(x) / zh3VarArr[0].getMeasuredWidth(), zh3VarArr[1].f);
            }
        } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.a && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
            this.f.computeCurrentVelocity(1000, ai3Var.w);
            if (motionEvent != null && motionEvent.getAction() != 3) {
                f = this.f.getXVelocity();
                f2 = this.f.getYVelocity();
                if (!this.b && Math.abs(f) >= 3000.0f && Math.abs(f) > Math.abs(f2)) {
                    if (f < 0.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    b(motionEvent, z2);
                }
            } else {
                f = 0.0f;
                f2 = 0.0f;
            }
            if (this.b) {
                float x2 = zh3VarArr[0].getX();
                ai3Var.h = new AnimatorSet();
                if (Math.abs(x2) < zh3VarArr[0].getMeasuredWidth() / 3.0f && (Math.abs(f) < 3500.0f || Math.abs(f) < Math.abs(f2))) {
                    z = true;
                } else {
                    z = false;
                }
                ai3Var.s = z;
                Property property = View.TRANSLATION_X;
                if (z) {
                    measuredWidth = Math.abs(x2);
                    boolean z5 = ai3Var.r;
                    AnimatorSet animatorSet = ai3Var.h;
                    if (z5) {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zh3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(zh3VarArr[1], property, zh3Var4.getMeasuredWidth()));
                    } else {
                        animatorSet.playTogether(ObjectAnimator.ofFloat(zh3VarArr[0], property, 0.0f), ObjectAnimator.ofFloat(zh3VarArr[1], property, -zh3Var3.getMeasuredWidth()));
                    }
                } else {
                    measuredWidth = zh3VarArr[0].getMeasuredWidth() - Math.abs(x2);
                    boolean z6 = ai3Var.r;
                    AnimatorSet animatorSet2 = ai3Var.h;
                    if (z6) {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zh3VarArr[0], property, -zh3Var2.getMeasuredWidth()), ObjectAnimator.ofFloat(zh3VarArr[1], property, 0.0f));
                    } else {
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(zh3VarArr[0], property, zh3Var.getMeasuredWidth()), ObjectAnimator.ofFloat(zh3VarArr[1], property, 0.0f));
                    }
                }
                ai3Var.h.setInterpolator(ai3.y);
                int measuredWidth3 = getMeasuredWidth();
                float f3 = measuredWidth3 / 2;
                float J = (pl.J(Math.min(1.0f, (measuredWidth * 1.0f) / measuredWidth3)) * f3) + f3;
                float abs2 = Math.abs(f);
                if (abs2 > 0.0f) {
                    measuredWidth2 = Math.round(Math.abs(J / abs2) * 1000.0f) << 2;
                } else {
                    measuredWidth2 = (int) (((measuredWidth / getMeasuredWidth()) + 1.0f) * 100.0f);
                }
                ai3Var.h.setDuration(Math.max(150, Math.min(measuredWidth2, 600)));
                ai3Var.h.addListener(new fi2(this, (byte) 7));
                ai3Var.h.start();
                ai3Var.n = true;
                this.b = false;
            } else {
                this.c = false;
                aVar = ((e) ai3Var).actionBar;
                aVar.setEnabled(true);
                ai3Var.e.setEnabled(true);
            }
            VelocityTracker velocityTracker2 = this.f;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f = null;
            }
        }
        return this.b;
    }

    @Override
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }
}

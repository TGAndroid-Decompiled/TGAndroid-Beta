package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import java.lang.reflect.Field;
import org.telegram.messenger.Utilities;
public class zob extends NestedScrollView implements x56 {
    public final t4c c0;
    public final j7b d0;
    public final yob e0;
    public boolean f0;
    public float g0;
    public float h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public final OverScroller n0;
    public boolean o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public final FrameLayout u0;
    public boolean v0;
    public boolean w0;
    public int x0;
    public boolean y0;
    public boolean z0;

    public zob(Context context, y93 y93Var) {
        super(context);
        Paint paint = new Paint(1);
        this.t0 = -1;
        new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, lq2.o(-16777216, 51)});
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        setClipChildren(false);
        setOverScrollMode(2);
        v18.i(this);
        yob yobVar = new yob(this, getContext());
        this.e0 = yobVar;
        t4c t4cVar = new t4c(yobVar, y93Var);
        this.c0 = t4cVar;
        t4cVar.h0 = false;
        frameLayout.addView(yobVar, -1, -2);
        addView(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        paint.setColor(-16777216);
        setFadingEdgeLength(cm.M(12.0f));
        setVerticalFadingEdgeEnabled(true);
        setWillNotDraw(false);
        j7b j7bVar = new j7b((Object) yobVar, (ls4) j7b.p, 0.0f);
        this.d0 = j7bVar;
        j7bVar.m.b(100.0f);
        j7bVar.f(1.0f);
        j7bVar.b(new z20(this, (byte) 17));
        j7bVar.m.a(1.0f);
        try {
            NestedScrollView.class.getDeclaredMethod("a", null).setAccessible(true);
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            Field declaredField = NestedScrollView.class.getDeclaredField("d");
            declaredField.setAccessible(true);
            this.n0 = (OverScroller) declaredField.get(this);
        } catch (Exception e2) {
            this.n0 = null;
            pj4.g(e2, true);
        }
    }

    @Override
    public final boolean A(int i, int i2) {
        if (i2 == 0) {
            this.d0.d();
            this.f0 = true;
            this.g0 = this.e0.getTranslationY();
        }
        return true;
    }

    @Override
    public final void C(int i) {
        OverScroller overScroller;
        if (this.f0 && i == 0) {
            this.f0 = false;
            if (this.g0 != 0.0f && (overScroller = this.n0) != null && overScroller.isFinished()) {
                K(this.i0);
            }
        }
    }

    public final void D() {
        if (!this.y0) {
            return;
        }
        this.y0 = false;
        float f = this.e0.x;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new sob(this, getScrollY(), f, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(i83.f);
        ofFloat.start();
    }

    public final void E(boolean z) {
        if (this.y0 && !z) {
            return;
        }
        this.y0 = true;
        float f = this.e0.x;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new sob(this, getScrollY(), f, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(i83.f);
        ofFloat.start();
    }

    public final void J() {
        scrollTo(0, 0);
        this.y0 = false;
        yob yobVar = this.e0;
        yobVar.x = 0.0f;
        yobVar.invalidate();
    }

    public final void K(float f) {
        j7b j7bVar = this.d0;
        if (!j7bVar.f) {
            j7bVar.a = f;
            j7bVar.h();
        }
        if (getScrollY() < cm.M(2.0f)) {
            D();
        }
    }

    public final void L(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zob.L(int, int):void");
    }

    @Override
    public final void computeScroll() {
        OverScroller overScroller;
        super.computeScroll();
        if (!this.f0 && this.g0 != 0.0f && (overScroller = this.n0) != null && overScroller.isFinished()) {
            K(0.0f);
        }
    }

    @Override
    public final void d(RectF rectF) {
        xob xobVar;
        yob yobVar = this.e0;
        xob[] xobVarArr = yobVar.r;
        if (xobVarArr != null && (xobVar = xobVarArr[0]) != null && xobVar.p != null) {
            int i = yobVar.K;
            int i2 = xobVar.m;
            int i3 = xobVar.l;
            int i4 = yobVar.K;
            xob xobVar2 = yobVar.r[0];
            rectF.set(yobVar.J, (cm.X1(yobVar.x, i2, i3) + i) - yobVar.r[0].p.b(), getWidth() - yobVar.J, cm.X1(yobVar.x, xobVar2.m, xobVar2.l) + i4);
            float x = yobVar.getX() - getScrollX();
            FrameLayout frameLayout = this.u0;
            rectF.offset(frameLayout.getX() + x, frameLayout.getY() + (yobVar.getY() - getScrollY()));
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.w0) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        int scrollY = getScrollY();
        int save = canvas.save();
        int i = height + scrollY;
        canvas.clipRect(0, scrollY, width, this.x0 + i);
        canvas.clipRect(0, scrollY, width, i);
        super.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override
    public final boolean e(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        iArr[1] = 0;
        if (this.f0) {
            float f = this.g0;
            float f2 = 0.0f;
            int i4 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if ((i4 > 0 && i2 > 0) || (f < 0.0f && i2 < 0)) {
                float f3 = i2;
                float f4 = f - f3;
                if (i4 > 0) {
                    if (f4 < 0.0f) {
                        this.g0 = 0.0f;
                        iArr[1] = (int) (f3 + f4 + 0.0f);
                    } else {
                        this.g0 = f4;
                        iArr[1] = i2;
                        f2 = f4;
                    }
                } else if (f4 > 0.0f) {
                    this.g0 = 0.0f;
                    iArr[1] = (int) (f3 + f4 + 0.0f);
                } else {
                    this.g0 = f4;
                    iArr[1] = i2;
                    f2 = f4;
                }
                this.e0.setTranslationY(f2);
                this.c0.v();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void f(Canvas canvas, float f) {
        xob xobVar;
        yob yobVar = this.e0;
        xob[] xobVarArr = yobVar.r;
        xob[] xobVarArr2 = yobVar.r;
        if (xobVarArr != null && (xobVar = xobVarArr[0]) != null && xobVar.p != null) {
            canvas.save();
            float x = yobVar.getX() - getScrollX();
            FrameLayout frameLayout = this.u0;
            float x2 = frameLayout.getX() + x + yobVar.J;
            float y = frameLayout.getY() + (yobVar.getY() - getScrollY()) + yobVar.K;
            xob xobVar2 = xobVarArr2[0];
            canvas.translate(x2, (y + cm.X1(yobVar.x, xobVar2.m, xobVar2.l)) - xobVarArr2[0].p.b());
            uob uobVar = xobVarArr2[0].p;
            int width = getWidth();
            int i = yobVar.J;
            uobVar.a(canvas, (width - i) - i);
            canvas.restore();
            return;
        }
        draw(canvas);
    }

    @Override
    public final void g(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        float f;
        float f2;
        float f3;
        if (i4 != 0) {
            int round = Math.round((1.0f - Math.abs((-this.g0) / this.u0.getTop())) * i4);
            if (round != 0) {
                boolean z = this.f0;
                yob yobVar = this.e0;
                if (!z) {
                    if (!this.d0.f) {
                        OverScroller overScroller = this.n0;
                        if (overScroller != null) {
                            f = overScroller.getCurrVelocity();
                        } else {
                            f = Float.NaN;
                        }
                        if (!Float.isNaN(f)) {
                            Point point = cm.q;
                            if (point.x > point.y) {
                                f3 = 3000.0f;
                            } else {
                                f3 = 5000.0f;
                            }
                            float min = Math.min(f3, f);
                            round = (int) ((round * min) / f);
                            f2 = min * (-this.h0);
                        } else {
                            f2 = 0.0f;
                        }
                        if (round != 0) {
                            float f4 = this.g0 - round;
                            this.g0 = f4;
                            yobVar.setTranslationY(f4);
                        }
                        K(f2);
                    }
                } else {
                    float f5 = this.g0 - round;
                    this.g0 = f5;
                    yobVar.setTranslationY(f5);
                }
            }
        }
        this.c0.v();
    }

    @Override
    public float getBottomFadingEdgeStrength() {
        return 1.0f;
    }

    public float getMaxTop() {
        FrameLayout frameLayout = this.u0;
        return frameLayout.getTop() - (frameLayout.getBottom() - getMeasuredHeight());
    }

    public int getPendingMarginTopDiff() {
        int i = this.t0;
        if (i >= 0) {
            return i - ((ViewGroup.MarginLayoutParams) this.u0.getLayoutParams()).topMargin;
        }
        return 0;
    }

    public float getProgressToBlackout() {
        return Utilities.i((getScrollY() - this.e0.getTranslationY()) / Math.min(this.s0, cm.M(40.0f)), 1.0f, 0.0f);
    }

    public float getTextTop() {
        return (this.e0.getTranslationY() + this.u0.getTop()) - getScrollY();
    }

    @Override
    public float getTopFadingEdgeStrength() {
        return 1.0f;
    }

    @Override
    public final void i(int i) {
        super.i(i);
        this.h0 = Math.signum(i);
        this.i0 = 0.0f;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        if (getParent() != null) {
            ((View) getParent()).invalidate();
        }
        this.c0.v();
    }

    @Override
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zob.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        L(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zob.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void scrollBy(int i, int i2) {
        super.scrollBy(i, i2);
        invalidate();
    }

    @Override
    public void setScrimHidden(boolean z) {
        nk4.b(this, z);
    }

    public void F(cn cnVar) {
    }

    public void I(uob uobVar) {
    }

    public void G(CharacterStyle characterStyle, View view) {
    }

    public void H(URLSpan uRLSpan, View view, ibb ibbVar) {
    }
}

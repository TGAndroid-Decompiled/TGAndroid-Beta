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
public class zgb extends NestedScrollView implements g16 {
    public final hke c0;
    public final sza d0;
    public final ygb e0;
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

    public zgb(Context context, y73 y73Var) {
        super(context);
        Paint paint = new Paint(1);
        this.t0 = -1;
        new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, so2.p(-16777216, 51)});
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        setClipChildren(false);
        setOverScrollMode(2);
        ex7.i(this);
        ygb ygbVar = new ygb(this, getContext());
        this.e0 = ygbVar;
        hke hkeVar = new hke(ygbVar, y73Var);
        this.c0 = hkeVar;
        hkeVar.h0 = false;
        frameLayout.addView(ygbVar, -1, -2);
        addView(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        paint.setColor(-16777216);
        setFadingEdgeLength(nm.M(12.0f));
        setVerticalFadingEdgeEnabled(true);
        setWillNotDraw(false);
        sza szaVar = new sza((Object) ygbVar, (np4) sza.p, 0.0f);
        this.d0 = szaVar;
        szaVar.m.b(100.0f);
        szaVar.f(1.0f);
        szaVar.b(new j30(this, (byte) 17));
        szaVar.m.a(1.0f);
        try {
            NestedScrollView.class.getDeclaredMethod("a", null).setAccessible(true);
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            Field declaredField = NestedScrollView.class.getDeclaredField("d");
            declaredField.setAccessible(true);
            this.n0 = (OverScroller) declaredField.get(this);
        } catch (Exception e2) {
            this.n0 = null;
            ug4.g(e2, true);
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
        ofFloat.addUpdateListener(new sgb(this, getScrollY(), f, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(i63.f);
        ofFloat.start();
    }

    public final void E(boolean z) {
        if (this.y0 && !z) {
            return;
        }
        this.y0 = true;
        float f = this.e0.x;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new sgb(this, getScrollY(), f, (byte) 1));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(i63.f);
        ofFloat.start();
    }

    public final void J() {
        scrollTo(0, 0);
        this.y0 = false;
        ygb ygbVar = this.e0;
        ygbVar.x = 0.0f;
        ygbVar.invalidate();
    }

    public final void K(float f) {
        sza szaVar = this.d0;
        if (!szaVar.f) {
            szaVar.a = f;
            szaVar.h();
        }
        if (getScrollY() < nm.M(2.0f)) {
            D();
        }
    }

    public final void L(int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgb.L(int, int):void");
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
        xgb xgbVar;
        ygb ygbVar = this.e0;
        xgb[] xgbVarArr = ygbVar.r;
        if (xgbVarArr != null && (xgbVar = xgbVarArr[0]) != null && xgbVar.p != null) {
            int i = ygbVar.K;
            int i2 = xgbVar.m;
            int i3 = xgbVar.l;
            int i4 = ygbVar.K;
            xgb xgbVar2 = ygbVar.r[0];
            rectF.set(ygbVar.J, (nm.Y1(ygbVar.x, i2, i3) + i) - ygbVar.r[0].p.b(), getWidth() - ygbVar.J, nm.Y1(ygbVar.x, xgbVar2.m, xgbVar2.l) + i4);
            float x = ygbVar.getX() - getScrollX();
            FrameLayout frameLayout = this.u0;
            rectF.offset(frameLayout.getX() + x, frameLayout.getY() + (ygbVar.getY() - getScrollY()));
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
    public final void e(Canvas canvas, float f) {
        xgb xgbVar;
        ygb ygbVar = this.e0;
        xgb[] xgbVarArr = ygbVar.r;
        xgb[] xgbVarArr2 = ygbVar.r;
        if (xgbVarArr != null && (xgbVar = xgbVarArr[0]) != null && xgbVar.p != null) {
            canvas.save();
            float x = ygbVar.getX() - getScrollX();
            FrameLayout frameLayout = this.u0;
            float x2 = frameLayout.getX() + x + ygbVar.J;
            float y = frameLayout.getY() + (ygbVar.getY() - getScrollY()) + ygbVar.K;
            xgb xgbVar2 = xgbVarArr2[0];
            canvas.translate(x2, (y + nm.Y1(ygbVar.x, xgbVar2.m, xgbVar2.l)) - xgbVarArr2[0].p.b());
            ugb ugbVar = xgbVarArr2[0].p;
            int width = getWidth();
            int i = ygbVar.J;
            ugbVar.a(canvas, (width - i) - i);
            canvas.restore();
            return;
        }
        draw(canvas);
    }

    @Override
    public final boolean f(int i, int i2, int i3, int[] iArr, int[] iArr2) {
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
    public final void g(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        float f;
        float f2;
        float f3;
        if (i4 != 0) {
            int round = Math.round((1.0f - Math.abs((-this.g0) / this.u0.getTop())) * i4);
            if (round != 0) {
                boolean z = this.f0;
                ygb ygbVar = this.e0;
                if (!z) {
                    if (!this.d0.f) {
                        OverScroller overScroller = this.n0;
                        if (overScroller != null) {
                            f = overScroller.getCurrVelocity();
                        } else {
                            f = Float.NaN;
                        }
                        if (!Float.isNaN(f)) {
                            Point point = nm.q;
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
                            ygbVar.setTranslationY(f4);
                        }
                        K(f2);
                    }
                } else {
                    float f5 = this.g0 - round;
                    this.g0 = f5;
                    ygbVar.setTranslationY(f5);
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
        return Utilities.i((getScrollY() - this.e0.getTranslationY()) / Math.min(this.s0, nm.M(40.0f)), 1.0f, 0.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgb.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        L(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgb.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void scrollBy(int i, int i2) {
        super.scrollBy(i, i2);
        invalidate();
    }

    @Override
    public void setScrimHidden(boolean z) {
        sh4.b(this, z);
    }

    public void F(nn nnVar) {
    }

    public void I(ugb ugbVar) {
    }

    public void G(CharacterStyle characterStyle, View view) {
    }

    public void H(URLSpan uRLSpan, View view, qwa qwaVar) {
    }
}

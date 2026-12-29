package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
public class w61 extends FrameLayout implements jh6, rle {
    public int H;
    public boolean I;
    public int J;
    public int K;
    public boolean L;
    public int M;
    public a21 N;
    public float O;
    public ValueAnimator P;
    public boolean Q;
    public uh6 R;
    public boolean S;
    public float T;
    public boolean U;
    public ValueAnimator V;
    public boolean W;
    public ule a;
    public float a0;
    public int b;
    public ValueAnimator b0;
    public final Paint c;
    public int c0;
    public final uo d;
    public boolean d0;
    public final uo e;
    public boolean e0;
    public final uo f;
    public Drawable f0;
    public float g0;
    public float h;
    public boolean h0;
    public ValueAnimator i0;
    public yj2 j0;
    public int k0;
    public boolean l0;
    public int m0;
    public final sn n;
    public boolean n0;
    public int o0;
    public final View r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    public w61(ule uleVar, Context context, boolean z) {
        super(context);
        this.b = 8;
        i63 i63Var = i63.h;
        this.n = new sn(350L, i63Var);
        this.J = -1;
        this.L = true;
        this.M = 0;
        this.O = 0.0f;
        this.T = 0.0f;
        this.a0 = 1.0f;
        this.g0 = 1.0f;
        this.h0 = true;
        this.k0 = 255;
        this.s = z;
        this.a = uleVar;
        u0i.b(this, 0.02f, 1.2f);
        View view = new View(context);
        this.r = view;
        addView(view, euh.c(-1.0f, -1));
        if (z) {
            int M = nm.M(8.0f);
            int i = yle.xi;
            int u0 = yle.u0(i, uleVar);
            this.H = u0;
            ShapeDrawable Z = yle.Z(M, u0);
            wme M2 = ane.M(i);
            setBackground(Z);
            ane.j(this, Z, M2, null, uleVar);
        }
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setColor(yle.u0(yle.Bi, uleVar));
        uo uoVar = new uo(true, true, false, false, true);
        this.d = uoVar;
        uoVar.n(0.3f, 250L, i63Var);
        uoVar.setCallback(this);
        uoVar.w(nm.M(14.0f));
        if (z) {
            uoVar.x(nm.o());
        }
        uoVar.b = 1;
        uo uoVar2 = new uo(j(), true, false);
        this.e = uoVar2;
        uoVar2.n(0.3f, 250L, i63Var);
        uoVar2.setCallback(this);
        uoVar2.w(nm.M(12.0f));
        uoVar2.b = 1;
        uo uoVar3 = new uo(false, false, true);
        this.f = uoVar3;
        uoVar3.n(0.3f, 250L, i63Var);
        uoVar3.setCallback(this);
        uoVar3.w(nm.M(12.0f));
        uoVar3.x(nm.o());
        uoVar3.t("", true, true);
        uoVar3.b = 1;
        setWillNotDraw(false);
        updateColors();
    }

    private int getWrapWidth() {
        float f;
        float f2 = this.n.f(false, this.h);
        if (this.e0) {
            f = nm.M(12.0f);
        } else {
            f = 0.0f;
        }
        return getPaddingRight() + getPaddingLeft() + ((int) (b(this.f.c() + nm.M(15.66f), f2) + this.d.c() + f));
    }

    private void setRippleColor(int i) {
        View view = this.r;
        Drawable background = view.getBackground();
        if (background != null && this.K == i) {
            return;
        }
        this.K = i;
        if (background instanceof RippleDrawable) {
            ((RippleDrawable) background).setColor(ColorStateList.valueOf(i));
            return;
        }
        int i2 = this.b;
        view.setBackground(yle.W(i, i2, i2));
    }

    @Override
    public final boolean a() {
        return this.U;
    }

    public float b(float f, float f2) {
        return f * f2;
    }

    public final void c(int i, boolean z) {
        float f;
        uo uoVar = this.f;
        if (z) {
            uoVar.a();
            int i2 = this.c0;
            if (i != i2 && i > 0 && i2 > 0) {
                ValueAnimator valueAnimator = this.b0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.b0 = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.b0 = ofFloat;
                ofFloat.addUpdateListener(new u61(this, (byte) 0));
                this.b0.addListener(new v61(this, (byte) 1));
                h50.p(2.0f, this.b0);
                this.b0.setDuration(200L);
                this.b0.start();
            }
        }
        this.c0 = i;
        if (i == 0 && !this.d0) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        this.h = f;
        uoVar.t(fj6.E(i, ' '), z, true);
        invalidate();
    }

    public final void d() {
        int i;
        ShapeDrawable Z = yle.Z(nm.M(this.b), this.H);
        if (this.y) {
            setBackground(Z);
            return;
        }
        if (this.x) {
            i = yle.ib;
        } else {
            i = yle.xi;
        }
        wme M = ane.M(i);
        ule uleVar = this.a;
        setBackground(Z);
        ane.j(this, Z, M, null, uleVar);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    public final void e() {
        this.x = true;
        setFilled(true);
        if (!this.y) {
            this.H = yle.u0(yle.ib, this.a);
            d();
        }
        updateColors();
    }

    public final void f() {
        setRoundRadius(24);
    }

    public final void g(CharSequence charSequence, boolean z) {
        boolean z2;
        if (charSequence != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        uo uoVar = this.e;
        if (z) {
            uoVar.a();
        }
        setContentDescription(charSequence);
        invalidate();
        if (this.Q && !z2) {
            ValueAnimator valueAnimator = this.P;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.P = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.O, 0.0f);
            this.P = ofFloat;
            ofFloat.addUpdateListener(new u61(this, (byte) 3));
            this.P.addListener(new v61(this, (byte) 0));
            this.P.setDuration(200L);
            this.P.setInterpolator(i63.f);
            this.P.start();
        } else {
            uoVar.t(charSequence, z, true);
        }
        if (!this.Q && z2) {
            this.Q = true;
            ValueAnimator valueAnimator2 = this.P;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.P = null;
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.O, 1.0f);
            this.P = ofFloat2;
            ofFloat2.addUpdateListener(new u61(this, (byte) 4));
            this.P.setDuration(200L);
            this.P.setInterpolator(i63.f);
            this.P.start();
        }
    }

    public TextPaint getTextPaint() {
        return this.d.a;
    }

    public final void h(CharSequence charSequence, boolean z) {
        i(charSequence, false, true);
    }

    public final void i(CharSequence charSequence, boolean z, boolean z2) {
        uo uoVar = this.d;
        if (z) {
            uoVar.a();
        }
        uoVar.t(charSequence, z, z2);
        setContentDescription(charSequence);
        invalidate();
    }

    @Override
    public final boolean isEnabled() {
        return this.h0;
    }

    public boolean j() {
        return !(this instanceof ok1);
    }

    public final void k() {
        this.e0 = true;
        Drawable mutate = getContext().getDrawable(2131231942).mutate();
        this.f0 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(this.H, PorterDuff.Mode.SRC_IN));
    }

    public final void l() {
        this.l0 = true;
    }

    @Override
    public void onDraw(Canvas canvas) {
        int wrapWidth;
        boolean z;
        float f;
        float f2;
        int i;
        float f3;
        float f4;
        float f5;
        this.r.draw(canvas);
        int i2 = 0;
        if (this.S) {
            boolean z2 = this.U;
            uh6 uh6Var = this.R;
            if (z2) {
                if (uh6Var == null) {
                    uh6 uh6Var2 = new uh6(this.a);
                    this.R = uh6Var2;
                    uh6Var2.setCallback(this);
                    uh6 uh6Var3 = this.R;
                    uh6Var3.t = 2.0f;
                    uh6Var3.D = true;
                    uh6Var3.x.setStrokeWidth(0.0f);
                    this.R.f(yle.q1(0.02f, -1), yle.q1(0.375f, -1));
                }
                uh6 uh6Var4 = this.R;
                uh6Var4.c = -1L;
                uh6Var4.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.R.j(this.b);
                this.R.draw(canvas);
            } else if (uh6Var != null) {
                uh6Var.a();
                this.R.draw(canvas);
                if (this.R.c()) {
                    this.R.b = -1L;
                }
            }
        }
        int i3 = (this.T > 0.0f ? 1 : (this.T == 0.0f ? 0 : -1));
        uo uoVar = this.d;
        if (i3 > 0) {
            yj2 yj2Var = this.j0;
            if (yj2Var == null) {
                yj2Var = new yj2(uoVar.a.getColor());
                this.j0 = yj2Var;
            }
            if (this.W) {
                yj2Var.setBounds(0, 0, getWidth(), getHeight());
                this.j0.setAlpha((int) (this.T * 255.0f));
                float V1 = nm.V1(0.6f, 1.0f, this.T);
                canvas.save();
                canvas.scale(V1, V1, getWidth() / 2.0f, getHeight() / 2.0f);
                this.j0.draw(canvas);
                canvas.restore();
            } else {
                int M = (int) ((1.0f - this.T) * nm.M(24.0f));
                this.j0.setBounds(0, M, getWidth(), getHeight() + M);
                this.j0.setAlpha((int) (this.T * 255.0f));
                this.j0.draw(canvas);
            }
            invalidate();
        }
        float f6 = this.T;
        if (f6 < 1.0f) {
            if (f6 != 0.0f) {
                canvas.save();
                boolean z3 = this.W;
                float f7 = this.T;
                if (z3) {
                    float f8 = 1.0f - (f7 * 0.2f);
                    canvas.scale(f8, f8, getWidth() / 2.0f, getHeight() / 2.0f);
                } else {
                    canvas.translate(0.0f, (int) (f7 * nm.M(-24.0f)));
                    canvas.scale(1.0f, 1.0f - (this.T * 0.4f));
                }
                z = true;
            } else {
                z = false;
            }
            float c = uoVar.c();
            float f9 = this.n.f(false, this.h);
            if (this.e0) {
                f = nm.M(12.0f);
            } else {
                f = 0.0f;
            }
            uo uoVar2 = this.f;
            float b = b(uoVar2.c() + nm.M(15.66f), f9) + c + f;
            Rect rect = nm.Q;
            rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - uoVar.e) / 2.0f) - nm.M(1.0f)), (int) sh4.x(getMeasuredWidth() - b, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + uoVar.e) / 2.0f) - nm.M(1.0f)));
            rect.offset(0, (int) ((-nm.M(7.0f)) * this.O));
            uoVar.C = (int) (nm.V1(0.5f, 1.0f, this.g0) * (1.0f - this.T) * this.k0);
            uoVar.setBounds(rect);
            uoVar.draw(canvas);
            if (this.Q) {
                uo uoVar3 = this.e;
                b = uoVar3.c();
                rect.set((int) (((getMeasuredWidth() - b) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - uoVar3.e) / 2.0f) - nm.M(1.0f)), (int) sh4.x(getMeasuredWidth() - b, getWidth(), 2.0f, b), (int) (((getMeasuredHeight() + uoVar3.e) / 2.0f) - nm.M(1.0f)));
                rect.offset(0, nm.M(11.0f));
                canvas.save();
                float V12 = nm.V1(0.1f, 1.0f, this.O);
                canvas.scale(V12, V12, rect.centerX(), rect.bottom);
                uoVar3.C = (int) (nm.V1(0.5f, 1.0f, this.g0) * (1.0f - this.T) * 200.0f * this.O);
                uoVar3.setBounds(rect);
                uoVar3.draw(canvas);
                canvas.restore();
            }
            float x = oq1.x(getMeasuredWidth(), b, 2.0f, c);
            if (this.L) {
                f2 = 5.0f;
            } else {
                f2 = 2.0f;
            }
            int M2 = (int) (x + nm.M(f2));
            int measuredHeight = (int) ((getMeasuredHeight() - nm.M(18.0f)) / 2.0f);
            float x2 = oq1.x(getMeasuredWidth(), b, 2.0f, c);
            if (this.L) {
                i = 5;
            } else {
                i = 2;
            }
            rect.set(M2, measuredHeight, (int) (Math.max(nm.M(9.0f), uoVar2.c() + f) + x2 + nm.M(i + 8)), (int) ((nm.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = nm.P;
            rectF.set(rect);
            if (this.a0 != 1.0f) {
                canvas.save();
                float f10 = this.a0;
                canvas.scale(f10, f10, rect.centerX(), rect.centerY());
            }
            if (this.L) {
                float f11 = 1.0f - this.T;
                f3 = 0.5f;
                float V13 = nm.V1(0.5f, 1.0f, this.g0);
                Paint paint = this.c;
                paint.setAlpha((int) (V13 * f11 * this.k0 * f9 * f9));
                if (this.e0) {
                    f5 = 4.0f;
                } else {
                    f5 = 10.0f;
                }
                float M3 = nm.M(f5);
                canvas.drawRoundRect(rectF, M3, M3, paint);
            } else {
                f3 = 0.5f;
            }
            CharSequence charSequence = uoVar2.i;
            if (charSequence != null) {
                i2 = charSequence.length();
            }
            if (i2 > 1) {
                f4 = 0.3f;
            } else {
                f4 = 0.0f;
            }
            rect.offset(-nm.M(f4), -nm.M(0.4f));
            float h = sh4.h(1.0f, this.T, this.k0, f9);
            if (this.L) {
                f3 = 1.0f;
            }
            uoVar2.C = (int) (h * f3);
            uoVar2.setBounds(rect);
            canvas.save();
            if (this.L && this.e0) {
                this.f0.setAlpha((int) ((1.0f - this.T) * this.k0 * f9 * 1.0f));
                this.f0.setBounds(nm.M(1.0f) + rect.left, nm.M(2.0f) + rect.top, this.f0.getIntrinsicWidth() + nm.M(1.0f) + rect.left, this.f0.getIntrinsicHeight() + nm.M(2.0f) + rect.top);
                this.f0.draw(canvas);
                canvas.translate(f / 2.0f, 0.0f);
            }
            uoVar2.draw(canvas);
            canvas.restore();
            if (this.a0 != 1.0f) {
                canvas.restore();
            }
            if (z) {
                canvas.restore();
            }
        }
        if (this.w && this.o0 != (wrapWidth = getWrapWidth())) {
            this.o0 = wrapWidth;
            requestLayout();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.s && isClickable() && getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public void onMeasure(int i, int i2) {
        if (this.w) {
            int wrapWidth = getWrapWidth();
            this.o0 = wrapWidth;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(wrapWidth, View.MeasureSpec.getSize(i)), 1073741824), i2);
            View view = this.r;
            if (view != null) {
                view.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            }
        } else if (this.n0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) Math.min(Math.max(this.d.c() + getPaddingLeft() + getPaddingRight(), this.m0), View.MeasureSpec.getSize(i)), 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    public void setColor(int i) {
        if (this.s) {
            this.y = true;
            int M = nm.M(this.b);
            this.H = i;
            setBackground(yle.Z(M, i));
            return;
        }
        this.I = true;
        this.d.u(i);
        int q1 = yle.q1(0.1f, i);
        int i2 = this.b;
        this.r.setBackground(yle.W(q1, i2, i2));
    }

    public void setCountFilled(boolean z) {
        float f;
        int color;
        this.L = z;
        if (z) {
            f = 12.0f;
        } else {
            f = 14.0f;
        }
        uo uoVar = this.f;
        uoVar.w(nm.M(f));
        if (this.L) {
            color = this.H;
        } else {
            color = this.d.a.getColor();
        }
        uoVar.u(color);
    }

    public void setCounterColor(int i) {
        this.f.u(i);
        this.f0.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    @Override
    public void setEnabled(boolean z) {
        float f;
        if (this.h0 != z) {
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.i0 = null;
            }
            float f2 = this.g0;
            this.h0 = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.i0 = ofFloat;
            ofFloat.addUpdateListener(new u61(this, (byte) 1));
            this.i0.start();
        }
        super.setEnabled(z);
    }

    public void setFilled(boolean z) {
        if (this.s == z) {
            return;
        }
        this.s = z;
        uo uoVar = this.d;
        if (z) {
            d();
            uoVar.x(nm.o());
        } else {
            setBackground(null);
            uoVar.x(null);
        }
        updateColors();
    }

    public void setFlickeringLoading(boolean z) {
        this.S = z;
    }

    public void setGlobalAlpha(float f) {
        this.k0 = (int) (f * 255.0f);
    }

    @Override
    public void setLoading(boolean z) {
        float f;
        long j;
        if (this.U != z) {
            if (this.S) {
                this.U = z;
                invalidate();
                return;
            }
            ValueAnimator valueAnimator = this.V;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.V = null;
            }
            float f2 = this.T;
            this.U = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.V = ofFloat;
            ofFloat.addUpdateListener(new u61(this, (byte) 2));
            this.V.addListener(new y7(this, z, (byte) 9));
            ValueAnimator valueAnimator2 = this.V;
            if (this.W) {
                j = 240;
            } else {
                j = 320;
            }
            valueAnimator2.setDuration(j);
            this.V.setInterpolator(i63.h);
            this.V.start();
        }
    }

    public void setMinWidth(int i) {
        this.n0 = true;
        this.m0 = i;
    }

    public void setRoundRadius(int i) {
        this.b = i;
        if (this.s) {
            d();
        } else {
            setBackground(null);
        }
        this.r.setBackground(null);
        updateColors();
    }

    public void setScaleLoading(boolean z) {
        this.W = z;
    }

    public void setShowZero(boolean z) {
        this.d0 = z;
    }

    public void setText(CharSequence charSequence) {
        i(charSequence, false, true);
    }

    public void setTextAlpha(float f) {
        this.d.C = (int) (f * 255.0f);
    }

    public void setTextColor(int i) {
        this.J = -1;
        this.I = true;
        uo uoVar = this.d;
        uoVar.u(i);
        if (!this.s) {
            setRippleColor(yle.q1(0.1f, uoVar.a.getColor()));
        }
    }

    public void setTextColorKey(int i) {
        this.J = i;
        this.I = false;
        updateColors();
    }

    public void setUseWrapContent(boolean z) {
        this.w = z;
    }

    public void updateColors() {
        int i;
        int i2;
        if (!this.y) {
            if (this.x) {
                i2 = yle.ib;
            } else {
                i2 = yle.xi;
            }
            this.H = yle.u0(i2, this.a);
        }
        boolean z = this.I;
        uo uoVar = this.d;
        if (!z) {
            int i3 = this.J;
            if (i3 < 0) {
                if (this.s) {
                    if (this.x) {
                        i3 = yle.jb;
                    } else {
                        i3 = yle.Bi;
                    }
                } else {
                    i3 = yle.xi;
                }
            }
            uoVar.u(yle.u0(i3, this.a));
        }
        if (this.s) {
            setRippleColor(yle.u0(yle.c6, this.a));
        } else if (!this.I) {
            setRippleColor(yle.q1(0.1f, uoVar.a.getColor()));
        }
        if (!this.I) {
            if (this.s) {
                if (this.x) {
                    i = yle.jb;
                } else {
                    i = yle.Bi;
                }
            } else {
                i = yle.xi;
            }
            this.e.u(yle.u0(i, this.a));
        }
        this.f.u(this.H);
        this.c.setColor(yle.u0(yle.Bi, this.a));
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.R != drawable && this.d != drawable && this.e != drawable && this.f != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public w61(Context context, ule uleVar) {
        this(uleVar, context, true);
    }
}

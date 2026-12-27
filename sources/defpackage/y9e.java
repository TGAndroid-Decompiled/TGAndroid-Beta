package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
public final class y9e extends b6b {
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public ValueAnimator e0;
    public float f0;
    public final float[] g0;
    public boolean h0;
    public final z9e i0;

    public y9e(z9e z9eVar, Context context) {
        super(context, null);
        this.i0 = z9eVar;
        this.a0 = new Paint(1);
        this.b0 = false;
        this.c0 = false;
        this.d0 = false;
        this.f0 = 0.0f;
        this.g0 = new float[8];
        setWillNotDraw(false);
        int i = z9eVar.v0;
        setPadding(i, 0, i, 0);
        setDelegate(new x9e(this));
    }

    public final float R() {
        z9e z9eVar = this.i0;
        return Math.min(1.0f, Math.max(0.0f, z9eVar.n1 / (z9eVar.k1 * 2.0f)));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        Canvas canvas2;
        int u0;
        int max;
        boolean z3;
        float f;
        float f2;
        z9e z9eVar = this.i0;
        nae naeVar = z9eVar.m1;
        int i = z9eVar.k1;
        GradientDrawable gradientDrawable = z9eVar.l1;
        float R = R();
        boolean z4 = false;
        if (R == 0.0f && !z9eVar.L) {
            z = true;
        } else {
            z = false;
        }
        if (this.d0 != z) {
            ValueAnimator valueAnimator = this.e0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.d0 = z;
            ValueAnimator valueAnimator2 = this.e0;
            float f3 = this.f0;
            if (valueAnimator2 == null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
                this.e0 = ofFloat;
                ofFloat.addUpdateListener(new yrb(this, (byte) 18));
                this.e0.setDuration(200L);
            } else {
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                valueAnimator2.setFloatValues(f3, f);
            }
            this.e0.start();
        }
        if (this.f0 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.h0 != z2) {
            this.h0 = z2;
            if (an.B(ord.u0(ord.b5, z9eVar.K0)) > 0.721f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (an.B(ord.s(ord.u0(ord.m8, z9eVar.K0), 855638016)) > 0.721f) {
                z4 = true;
            }
            if (!z2) {
                z3 = z4;
            }
            an.s3(z9eVar.getWindow(), z3);
        }
        if (this.f0 > 0.0f) {
            int u02 = ord.u0(ord.b5, z9eVar.K0);
            Paint paint = this.a0;
            paint.setColor(u02);
            float max2 = (int) Math.max(0.0f, naeVar.getTranslationY() + (an.m - i) + ((1.0f - R()) * i) + z9eVar.n1 + an.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(z9eVar.v0, an.Y1(this.f0, max, -an.m), getMeasuredWidth() - z9eVar.v0, max2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (naeVar.getTranslationY() + an.m) - i);
        int M = an.M(36.0f);
        int M2 = an.M(4.0f);
        int i2 = (int) ((1.0f - R) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(an.M(2.0f));
        gradientDrawable.setColor(gr2.p(ord.u0(ord.rj, z9eVar.K0), (int) (Color.alpha(u0) * R)));
        gradientDrawable.setBounds((getWidth() - M) / 2, de9.v(10.0f, z9eVar.n1, i2), (getWidth() + M) / 2, an.M(10.0f) + z9eVar.n1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override
    public final float getTranslationY() {
        return this.i0.m1.getTranslationY();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        an.i3(new g8e(this, (byte) 3), 200L);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        z9e z9eVar = this.i0;
        GradientDrawable gradientDrawable = z9eVar.l1;
        nae naeVar = z9eVar.m1;
        if (naeVar.c()) {
            z9eVar.n1 = naeVar.getContentTopOffset();
            z9eVar.b.invalidate();
        }
        super.onDraw(canvas);
        float R = R();
        int i2 = z9eVar.k1;
        int i3 = (int) ((1.0f - R) * i2);
        int i4 = an.m - i2;
        canvas.save();
        canvas.translate(0.0f, naeVar.getTranslationY() + i4);
        Drawable drawable = z9eVar.t0;
        int i5 = (z9eVar.n1 - z9eVar.u0) + i3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (i4 < 0) {
            i = -i4;
        } else {
            i = 0;
        }
        drawable.setBounds(0, i5, measuredWidth, measuredHeight + i);
        z9eVar.t0.draw(canvas);
        if (R > 0.0f && R < 1.0f) {
            float M = an.M(12.0f) * R;
            gradientDrawable.setColor(ord.u0(ord.b5, z9eVar.K0));
            float[] fArr = this.g0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(z9eVar.v0, z9eVar.n1 + i3, getWidth() - z9eVar.v0, an.M(24.0f) + z9eVar.n1 + i3);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            z9e z9eVar = this.i0;
            if (z9eVar.n1 != 0 && motionEvent.getY() < z9eVar.n1) {
                z9eVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = an.m;
        int J = J();
        int size = (int) (((View.MeasureSpec.getSize(getMeasuredHeight()) - i5) + J) * 0.2f);
        this.c0 = true;
        int M = an.M(20.0f);
        z9e z9eVar = this.i0;
        nae naeVar = z9eVar.m1;
        if (J > M) {
            naeVar.a(true);
            z9eVar.s0 = false;
            this.b0 = true;
        } else {
            naeVar.a(false);
            z9eVar.s0 = true;
            this.b0 = false;
        }
        naeVar.setContentViewPaddingTop(size);
        if (getPaddingTop() != i5) {
            int i6 = z9eVar.v0;
            setPadding(i6, i5, i6, 0);
        }
        this.c0 = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.i0.L && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (!this.c0) {
            super.requestLayout();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        this.i0.m1.setTranslationY(f);
        invalidate();
    }
}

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
public final class zfc extends pwa {
    public final Paint U;
    public boolean V;
    public boolean W;
    public boolean a0;
    public ValueAnimator b0;
    public float c0;
    public final float[] d0;
    public boolean e0;
    public final agc f0;

    public zfc(agc agcVar, Context context) {
        super(context, null);
        this.f0 = agcVar;
        this.U = new Paint(1);
        this.V = false;
        this.W = false;
        this.a0 = false;
        this.c0 = 0.0f;
        this.d0 = new float[8];
        setWillNotDraw(false);
        int i = agcVar.s0;
        setPadding(i, 0, i, 0);
        setDelegate(new yfc(this));
    }

    public final float R() {
        agc agcVar = this.f0;
        return Math.min(1.0f, Math.max(0.0f, agcVar.k1 / (agcVar.h1 * 2.0f)));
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
        agc agcVar = this.f0;
        ogc ogcVar = agcVar.j1;
        int i = agcVar.h1;
        GradientDrawable gradientDrawable = agcVar.i1;
        float R = R();
        boolean z4 = false;
        if (R == 0.0f && !agcVar.I) {
            z = true;
        } else {
            z = false;
        }
        if (this.a0 != z) {
            ValueAnimator valueAnimator = this.b0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.a0 = z;
            ValueAnimator valueAnimator2 = this.b0;
            float f3 = this.c0;
            if (valueAnimator2 == null) {
                if (z) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f2);
                this.b0 = ofFloat;
                ofFloat.addUpdateListener(new yjb(this, (byte) 15));
                this.b0.setDuration(200L);
            } else {
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                valueAnimator2.setFloatValues(f3, f);
            }
            this.b0.start();
        }
        if (this.c0 > 0.5f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.e0 != z2) {
            this.e0 = z2;
            if (bm.B(gyb.u0(gyb.b5, agcVar.H0)) > 0.721f) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (bm.B(gyb.s(gyb.u0(gyb.m8, agcVar.H0), 855638016)) > 0.721f) {
                z4 = true;
            }
            if (!z2) {
                z3 = z4;
            }
            bm.q3(agcVar.getWindow(), z3);
        }
        if (this.c0 > 0.0f) {
            int u02 = gyb.u0(gyb.b5, agcVar.H0);
            Paint paint = this.U;
            paint.setColor(u02);
            float max2 = (int) Math.max(0.0f, ogcVar.getTranslationY() + (bm.m - i) + ((1.0f - R()) * i) + agcVar.k1 + bm.M(24.0f));
            canvas2 = canvas;
            canvas2.drawRect(agcVar.s0, bm.X1(this.c0, max, -bm.m), getMeasuredWidth() - agcVar.s0, max2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas);
        canvas2.save();
        canvas2.translate(0.0f, (ogcVar.getTranslationY() + bm.m) - i);
        int M = bm.M(36.0f);
        int M2 = bm.M(4.0f);
        int i2 = (int) ((1.0f - R) * M2 * 2.0f);
        gradientDrawable.setCornerRadius(bm.M(2.0f));
        gradientDrawable.setColor(hp2.o(gyb.u0(gyb.rj, agcVar.H0), (int) (Color.alpha(u0) * R)));
        gradientDrawable.setBounds((getWidth() - M) / 2, ss9.v(10.0f, agcVar.k1, i2), (getWidth() + M) / 2, bm.M(10.0f) + agcVar.k1 + i2 + M2);
        gradientDrawable.draw(canvas2);
        canvas2.restore();
    }

    @Override
    public final float getTranslationY() {
        return this.f0.j1.getTranslationY();
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        bm.g3(new wrb(this, (byte) 24), 200L);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        agc agcVar = this.f0;
        GradientDrawable gradientDrawable = agcVar.i1;
        ogc ogcVar = agcVar.j1;
        if (ogcVar.c()) {
            agcVar.k1 = ogcVar.getContentTopOffset();
            agcVar.b.invalidate();
        }
        super.onDraw(canvas);
        float R = R();
        int i2 = agcVar.h1;
        int i3 = (int) ((1.0f - R) * i2);
        int i4 = bm.m - i2;
        canvas.save();
        canvas.translate(0.0f, ogcVar.getTranslationY() + i4);
        Drawable drawable = agcVar.q0;
        int i5 = (agcVar.k1 - agcVar.r0) + i3;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (i4 < 0) {
            i = -i4;
        } else {
            i = 0;
        }
        drawable.setBounds(0, i5, measuredWidth, measuredHeight + i);
        agcVar.q0.draw(canvas);
        if (R > 0.0f && R < 1.0f) {
            float M = bm.M(12.0f) * R;
            gradientDrawable.setColor(gyb.u0(gyb.b5, agcVar.H0));
            float[] fArr = this.d0;
            fArr[3] = M;
            fArr[2] = M;
            fArr[1] = M;
            fArr[0] = M;
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setBounds(agcVar.s0, agcVar.k1 + i3, getWidth() - agcVar.s0, bm.M(24.0f) + agcVar.k1 + i3);
            gradientDrawable.draw(canvas);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            agc agcVar = this.f0;
            if (agcVar.k1 != 0 && motionEvent.getY() < agcVar.k1) {
                agcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = bm.m;
        int J = J();
        int size = (int) (((View.MeasureSpec.getSize(getMeasuredHeight()) - i5) + J) * 0.2f);
        this.W = true;
        int M = bm.M(20.0f);
        agc agcVar = this.f0;
        ogc ogcVar = agcVar.j1;
        if (J > M) {
            ogcVar.a(true);
            agcVar.p0 = false;
            this.V = true;
        } else {
            ogcVar.a(false);
            agcVar.p0 = true;
            this.V = false;
        }
        ogcVar.setContentViewPaddingTop(size);
        if (getPaddingTop() != i5) {
            int i6 = agcVar.s0;
            setPadding(i6, i5, i6, 0);
        }
        this.W = false;
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f0.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (!this.W) {
            super.requestLayout();
        }
    }

    @Override
    public final void setTranslationY(float f) {
        this.f0.j1.setTranslationY(f);
        invalidate();
    }
}

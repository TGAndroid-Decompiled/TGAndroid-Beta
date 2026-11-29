package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public class xec extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final zec e;

    public xec(zec zecVar, Context context) {
        super(context);
        this.e = zecVar;
        this.c = false;
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        canvas.save();
        zec zecVar = this.e;
        Drawable drawable = zecVar.q1;
        RectF rectF = zecVar.w1;
        int L = hm.L(6.0f) + (zecVar.x1 - zecVar.t0);
        int L2 = (zecVar.x1 - zecVar.t0) - hm.L(13.0f);
        int L3 = hm.L(50.0f) + getMeasuredHeight();
        int i4 = zecVar.t0;
        int i5 = hm.m;
        int i6 = L2 + i5;
        int i7 = L + i5;
        int i8 = (L3 + i4) - i5;
        float translationY = getTranslationY() + i4 + i6;
        int i9 = hm.m;
        boolean z3 = true;
        if (translationY < (i9 << 1)) {
            int min = (int) Math.min(i9, ((i - i6) - zecVar.t0) - getTranslationY());
            i6 -= min;
            i8 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / hm.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + zecVar.t0 + i6;
        float f2 = hm.m;
        if (translationY2 < f2) {
            i3 = (int) Math.min(f2, ((i2 - i6) - zecVar.t0) - getTranslationY());
        } else {
            i3 = 0;
        }
        drawable.setBounds(0, i6, getMeasuredWidth(), i8);
        drawable.draw(canvas);
        if (!zecVar.M1) {
            if (f != 1.0f) {
                brb.s0.setColor(zecVar.z1);
                rectF.set(zecVar.u0, zecVar.t0 + i6, getMeasuredWidth() - zecVar.u0, hm.L(24.0f) + zecVar.t0 + i6);
                canvas.drawRoundRect(rectF, hm.L(12.0f) * f, hm.L(12.0f) * f, brb.s0);
            }
            int L4 = hm.L(36.0f);
            rectF.set((getMeasuredWidth() - L4) / 2, i7, (getMeasuredWidth() + L4) / 2, hm.L(4.0f) + i7);
            brb.s0.setColor(brb.w0(null, zecVar.C1, false));
            canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), brb.s0);
        }
        if (i3 > 0) {
            brb.s0.setColor(zecVar.z1);
        }
        if (i3 > hm.m / 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            if (hm.B(brb.v0(brb.h5, zecVar.J0)) > 0.721f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (hm.B(brb.v(brb.v0(brb.s8, zecVar.J0), 855638016)) <= 0.721f) {
                z3 = false;
            }
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            hm.n3(zecVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            zec zecVar = this.e;
            if (y < zecVar.x1) {
                zecVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.M0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int L;
        int size = View.MeasureSpec.getSize(i2);
        this.c = true;
        zec zecVar = this.e;
        az9 az9Var = zecVar.n1;
        int i3 = zecVar.u0;
        setPadding(i3, hm.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (zecVar.d) {
            L = hm.L(8.0f);
            zecVar.s0(false);
            int i4 = zecVar.x1;
            if (i4 != 0) {
                float f = i4;
                this.b = f;
                setTranslationY(f);
                ValueAnimator valueAnimator = this.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b, 0.0f);
                this.a = ofFloat;
                ofFloat.addUpdateListener(new w1c(this, (byte) 7));
                this.a.setDuration(250L);
                this.a.setInterpolator(hb.w);
                this.a.addListener(new ocb(this, (byte) 15));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            L = (paddingTop - ((paddingTop / 5) * 3)) + hm.L(8.0f);
            zecVar.r0 = true;
        }
        if (az9Var.getPaddingTop() != L) {
            this.c = true;
            az9Var.setPadding(0, L, 0, 0);
            this.c = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.e.J && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        invalidate();
    }
}

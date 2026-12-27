package org.telegram.ui.Components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public class CheckBox extends View {
    public static Paint L;
    public static Paint M;
    public static Paint N;
    public static Paint O;
    public int H;
    public int I;
    public int J;
    public String K;
    public final Drawable a;
    public final TextPaint b;
    public Bitmap c;
    public Bitmap d;
    public Canvas e;
    public Canvas f;
    public boolean h;
    public boolean n;
    public float r;
    public ObjectAnimator s;
    public boolean w;
    public boolean x;
    public boolean y;

    public CheckBox(Context context, int i) {
        super(context);
        this.w = true;
        this.H = 22;
        if (L == null) {
            L = new Paint(1);
            Paint paint = new Paint(1);
            M = paint;
            paint.setColor(0);
            Paint paint2 = M;
            PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
            paint2.setXfermode(new PorterDuffXfermode(mode));
            Paint paint3 = new Paint(1);
            N = paint3;
            paint3.setColor(0);
            Paint paint4 = N;
            Paint.Style style = Paint.Style.STROKE;
            paint4.setStyle(style);
            N.setXfermode(new PorterDuffXfermode(mode));
            Paint paint5 = new Paint(1);
            O = paint5;
            paint5.setColor(-1);
            O.setStyle(style);
        }
        N.setStrokeWidth(an.M(28.0f));
        O.setStrokeWidth(an.M(2.0f));
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setTextSize(an.M(18.0f));
        textPaint.setTypeface(an.o());
        this.a = context.getResources().getDrawable(i).mutate();
    }

    public final void a(boolean z) {
        b(z, false);
    }

    public final void b(boolean z, boolean z2) {
        if (z == this.y) {
            return;
        }
        this.y = z;
        float f = 0.0f;
        if (this.x && z2) {
            this.w = z;
            if (z) {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "progress", f);
            this.s = ofFloat;
            ofFloat.addListener(new qi2(this, (byte) 2));
            this.s.setDuration(300L);
            this.s.start();
            return;
        }
        ObjectAnimator objectAnimator = this.s;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.s = null;
        }
        if (z) {
            f = 1.0f;
        }
        setProgress(f);
    }

    public final void c(int i, int i2) {
        this.J = i;
        this.a.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        this.b.setColor(i2);
        invalidate();
    }

    public float getProgress() {
        return this.r;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.x = true;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.x = false;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r12) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.CheckBox.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.y);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public void setBackgroundColor(int i) {
        this.J = i;
        invalidate();
    }

    public void setCheckColor(int i) {
        this.a.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        this.b.setColor(i);
        invalidate();
    }

    public void setCheckOffset(int i) {
        this.I = i;
    }

    public void setDrawBackground(boolean z) {
        this.h = z;
    }

    public void setHasBorder(boolean z) {
        this.n = z;
    }

    public void setNum(int i) {
        if (i >= 0) {
            this.K = String.valueOf(i + 1);
        } else if (this.s == null) {
            this.K = null;
        }
        invalidate();
    }

    public void setProgress(float f) {
        if (this.r == f) {
            return;
        }
        this.r = f;
        invalidate();
    }

    public void setSize(int i) {
        this.H = i;
        if (i == 40) {
            this.b.setTextSize(an.M(24.0f));
        }
    }

    public void setStrokeWidth(int i) {
        O.setStrokeWidth(i);
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0 && this.c == null) {
            try {
                int M2 = an.M(this.H);
                int M3 = an.M(this.H);
                Bitmap.Config config = Bitmap.Config.ARGB_4444;
                this.c = Bitmap.createBitmap(M2, M3, config);
                this.e = new Canvas(this.c);
                this.d = Bitmap.createBitmap(an.M(this.H), an.M(this.H), config);
                this.f = new Canvas(this.d);
            } catch (Throwable unused) {
            }
        }
    }
}

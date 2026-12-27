package org.telegram.ui.Components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public class CheckBoxSquare extends View {
    public final RectF a;
    public final Bitmap b;
    public final Canvas c;
    public float d;
    public ObjectAnimator e;
    public boolean f;
    public boolean h;
    public boolean n;
    public final boolean r;
    public int s;
    public int w;
    public int x;
    public final krd y;

    public CheckBoxSquare(krd krdVar, Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        this.y = krdVar;
        if (ord.m0 == null) {
            ord.O(context);
        }
        boolean z2 = this.r;
        if (z2) {
            i = ord.s5;
        } else {
            i = ord.S6;
        }
        this.s = i;
        if (z2) {
            i2 = ord.q5;
        } else {
            i2 = ord.Q6;
        }
        this.w = i2;
        if (z2) {
            i3 = ord.r5;
        } else {
            i3 = ord.R6;
        }
        this.x = i3;
        this.a = new RectF();
        Bitmap createBitmap = Bitmap.createBitmap(an.M(18.0f), an.M(18.0f), Bitmap.Config.ARGB_4444);
        this.b = createBitmap;
        this.c = new Canvas(createBitmap);
        this.r = z;
    }

    public final void a(boolean z, boolean z2) {
        if (z == this.h) {
            return;
        }
        this.h = z;
        float f = 0.0f;
        if (this.f && z2) {
            if (z) {
                f = 1.0f;
            }
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "progress", f);
            this.e = ofFloat;
            ofFloat.setDuration(300L);
            this.e.start();
            return;
        }
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        if (z) {
            f = 1.0f;
        }
        setProgress(f);
    }

    public float getProgress() {
        return this.d;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f = false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        if (getVisibility() != 0) {
            return;
        }
        int i2 = this.s;
        krd krdVar = this.y;
        int u0 = ord.u0(i2, krdVar);
        int u02 = ord.u0(this.w, krdVar);
        float f3 = this.d;
        if (f3 <= 0.5f) {
            f2 = f3 / 0.5f;
            ord.m0.setColor(Color.rgb(Color.red(u0) + ((int) ((Color.red(u02) - Color.red(u0)) * f2)), Color.green(u0) + ((int) ((Color.green(u02) - Color.green(u0)) * f2)), Color.blue(u0) + ((int) ((Color.blue(u02) - Color.blue(u0)) * f2))));
            f = f2;
        } else {
            ord.m0.setColor(u02);
            f = 2.0f - (f3 / 0.5f);
            f2 = 1.0f;
        }
        if (this.n) {
            Paint paint = ord.m0;
            if (this.r) {
                i = ord.t5;
            } else {
                i = ord.T6;
            }
            paint.setColor(ord.u0(i, krdVar));
        }
        float M = an.M(1.0f) * f;
        RectF rectF = this.a;
        rectF.set(M, M, an.M(18.0f) - M, an.M(18.0f) - M);
        Bitmap bitmap = this.b;
        bitmap.eraseColor(0);
        Paint paint2 = ord.m0;
        Canvas canvas2 = this.c;
        canvas2.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint2);
        if (f2 != 1.0f) {
            float min = Math.min(an.M(7.0f), (an.M(7.0f) * f2) + M);
            rectF.set(an.M(1.33f) + min, an.M(1.33f) + min, an.M(16.66f) - min, an.M(16.66f) - min);
            canvas2.drawRoundRect(rectF, an.M(3.0f), an.M(3.0f), ord.k0);
        }
        if (this.d > 0.5f) {
            ord.l0.setColor(ord.u0(this.x, krdVar));
            float f4 = 1.0f - f;
            canvas2.drawLine(an.M(7.0f), (int) an.O(13.0f), (int) (an.M(7.0f) - (an.M(3.0f) * f4)), (int) (an.O(13.0f) - (an.M(3.0f) * f4)), ord.l0);
            canvas2.drawLine((int) an.O(7.0f), (int) an.O(13.0f), (int) ((an.M(7.0f) * f4) + an.O(7.0f)), (int) (an.O(13.0f) - (an.M(7.0f) * f4)), ord.l0);
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    public void setDisabled(boolean z) {
        this.n = z;
        invalidate();
    }

    public void setProgress(float f) {
        if (this.d == f) {
            return;
        }
        this.d = f;
        invalidate();
    }
}

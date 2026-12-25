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
    public final z6c y;

    public CheckBoxSquare(z6c z6cVar, Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        this.y = z6cVar;
        if (d7c.m0 == null) {
            d7c.O(context);
        }
        boolean z2 = this.r;
        if (z2) {
            i = d7c.s5;
        } else {
            i = d7c.S6;
        }
        this.s = i;
        if (z2) {
            i2 = d7c.q5;
        } else {
            i2 = d7c.Q6;
        }
        this.w = i2;
        if (z2) {
            i3 = d7c.r5;
        } else {
            i3 = d7c.R6;
        }
        this.x = i3;
        this.a = new RectF();
        Bitmap createBitmap = Bitmap.createBitmap(cn.M(18.0f), cn.M(18.0f), Bitmap.Config.ARGB_4444);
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
        z6c z6cVar = this.y;
        int u0 = d7c.u0(i2, z6cVar);
        int u02 = d7c.u0(this.w, z6cVar);
        float f3 = this.d;
        if (f3 <= 0.5f) {
            f2 = f3 / 0.5f;
            d7c.m0.setColor(Color.rgb(Color.red(u0) + ((int) ((Color.red(u02) - Color.red(u0)) * f2)), Color.green(u0) + ((int) ((Color.green(u02) - Color.green(u0)) * f2)), Color.blue(u0) + ((int) ((Color.blue(u02) - Color.blue(u0)) * f2))));
            f = f2;
        } else {
            d7c.m0.setColor(u02);
            f = 2.0f - (f3 / 0.5f);
            f2 = 1.0f;
        }
        if (this.n) {
            Paint paint = d7c.m0;
            if (this.r) {
                i = d7c.t5;
            } else {
                i = d7c.T6;
            }
            paint.setColor(d7c.u0(i, z6cVar));
        }
        float M = cn.M(1.0f) * f;
        RectF rectF = this.a;
        rectF.set(M, M, cn.M(18.0f) - M, cn.M(18.0f) - M);
        Bitmap bitmap = this.b;
        bitmap.eraseColor(0);
        Paint paint2 = d7c.m0;
        Canvas canvas2 = this.c;
        canvas2.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint2);
        if (f2 != 1.0f) {
            float min = Math.min(cn.M(7.0f), (cn.M(7.0f) * f2) + M);
            rectF.set(cn.M(1.33f) + min, cn.M(1.33f) + min, cn.M(16.66f) - min, cn.M(16.66f) - min);
            canvas2.drawRoundRect(rectF, cn.M(3.0f), cn.M(3.0f), d7c.k0);
        }
        if (this.d > 0.5f) {
            d7c.l0.setColor(d7c.u0(this.x, z6cVar));
            float f4 = 1.0f - f;
            canvas2.drawLine(cn.M(7.0f), (int) cn.O(13.0f), (int) (cn.M(7.0f) - (cn.M(3.0f) * f4)), (int) (cn.O(13.0f) - (cn.M(3.0f) * f4)), d7c.l0);
            canvas2.drawLine((int) cn.O(7.0f), (int) cn.O(13.0f), (int) ((cn.M(7.0f) * f4) + cn.O(7.0f)), (int) (cn.O(13.0f) - (cn.M(7.0f) * f4)), d7c.l0);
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

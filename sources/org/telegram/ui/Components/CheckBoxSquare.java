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
    public final yxb y;

    public CheckBoxSquare(yxb yxbVar, Context context, boolean z) {
        super(context);
        int i;
        int i2;
        int i3;
        this.y = yxbVar;
        if (cyb.m0 == null) {
            cyb.N(context);
        }
        boolean z2 = this.r;
        if (z2) {
            i = cyb.s5;
        } else {
            i = cyb.S6;
        }
        this.s = i;
        if (z2) {
            i2 = cyb.q5;
        } else {
            i2 = cyb.Q6;
        }
        this.w = i2;
        if (z2) {
            i3 = cyb.r5;
        } else {
            i3 = cyb.R6;
        }
        this.x = i3;
        this.a = new RectF();
        Bitmap createBitmap = Bitmap.createBitmap(bm.M(18.0f), bm.M(18.0f), Bitmap.Config.ARGB_4444);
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
        yxb yxbVar = this.y;
        int u0 = cyb.u0(i2, yxbVar);
        int u02 = cyb.u0(this.w, yxbVar);
        float f3 = this.d;
        if (f3 <= 0.5f) {
            f2 = f3 / 0.5f;
            cyb.m0.setColor(Color.rgb(Color.red(u0) + ((int) ((Color.red(u02) - Color.red(u0)) * f2)), Color.green(u0) + ((int) ((Color.green(u02) - Color.green(u0)) * f2)), Color.blue(u0) + ((int) ((Color.blue(u02) - Color.blue(u0)) * f2))));
            f = f2;
        } else {
            cyb.m0.setColor(u02);
            f = 2.0f - (f3 / 0.5f);
            f2 = 1.0f;
        }
        if (this.n) {
            Paint paint = cyb.m0;
            if (this.r) {
                i = cyb.t5;
            } else {
                i = cyb.T6;
            }
            paint.setColor(cyb.u0(i, yxbVar));
        }
        float M = bm.M(1.0f) * f;
        RectF rectF = this.a;
        rectF.set(M, M, bm.M(18.0f) - M, bm.M(18.0f) - M);
        Bitmap bitmap = this.b;
        bitmap.eraseColor(0);
        Paint paint2 = cyb.m0;
        Canvas canvas2 = this.c;
        canvas2.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint2);
        if (f2 != 1.0f) {
            float min = Math.min(bm.M(7.0f), (bm.M(7.0f) * f2) + M);
            rectF.set(bm.M(1.33f) + min, bm.M(1.33f) + min, bm.M(16.66f) - min, bm.M(16.66f) - min);
            canvas2.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), cyb.k0);
        }
        if (this.d > 0.5f) {
            cyb.l0.setColor(cyb.u0(this.x, yxbVar));
            float f4 = 1.0f - f;
            canvas2.drawLine(bm.M(7.0f), (int) bm.O(13.0f), (int) (bm.M(7.0f) - (bm.M(3.0f) * f4)), (int) (bm.O(13.0f) - (bm.M(3.0f) * f4)), cyb.l0);
            canvas2.drawLine((int) bm.O(7.0f), (int) bm.O(13.0f), (int) ((bm.M(7.0f) * f4) + bm.O(7.0f)), (int) (bm.O(13.0f) - (bm.M(7.0f) * f4)), cyb.l0);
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

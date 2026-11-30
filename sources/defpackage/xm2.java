package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
public final class xm2 extends View {
    public final Paint a;
    public final Paint b;
    public byte c;
    public int d;
    public final cn2 e;

    public xm2(cn2 cn2Var, Context context) {
        super(context);
        this.e = cn2Var;
        this.a = new Paint(1);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(hl.M(3.0f));
    }

    public final void a() {
        int argb;
        int argb2;
        byte b = this.c;
        cn2 cn2Var = this.e;
        if (b != 1) {
            int i = cn2Var.p1;
            if (b != 2) {
                argb = Color.argb(255, 0, Color.green(i), Color.blue(cn2Var.p1));
                argb2 = Color.argb(255, 255, Color.green(cn2Var.p1), Color.blue(cn2Var.p1));
            } else {
                argb = Color.argb(255, Color.red(i), Color.green(cn2Var.p1), 0);
                argb2 = Color.argb(255, Color.red(cn2Var.p1), Color.green(cn2Var.p1), 255);
            }
        } else {
            argb = Color.argb(255, Color.red(cn2Var.p1), 0, Color.blue(cn2Var.p1));
            argb2 = Color.argb(255, Color.red(cn2Var.p1), 255, Color.blue(cn2Var.p1));
        }
        this.a.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, new int[]{argb, argb2}, (float[]) null, Shader.TileMode.CLAMP));
    }

    public final void b(float f) {
        int argb;
        float M = hl.M(6.0f);
        float a = xxe.a(((f - M) + (hl.M(13.0f) - (this.b.getStrokeWidth() / 2.0f))) / (getWidth() - (M * 2.0f)), 0.0f, 1.0f);
        byte b = this.c;
        cn2 cn2Var = this.e;
        if (b != 1) {
            int i = cn2Var.p1;
            if (b != 2) {
                argb = Color.argb(255, (int) (a * 255.0f), Color.green(i), Color.blue(cn2Var.p1));
            } else {
                argb = Color.argb(255, Color.red(i), Color.green(cn2Var.p1), (int) (a * 255.0f));
            }
        } else {
            argb = Color.argb(255, Color.red(cn2Var.p1), (int) (a * 255.0f), Color.blue(cn2Var.p1));
        }
        cn2Var.F0(fn2.o(argb, Color.alpha(cn2Var.p1)), 4);
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int green;
        super.onDraw(canvas);
        float height = getHeight() / 2.0f;
        float M = hl.M(6.0f);
        RectF rectF = hl.P;
        rectF.set(M, height - M, getWidth() - M, height + M);
        canvas.drawRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), this.a);
        byte b = this.c;
        cn2 cn2Var = this.e;
        if (b != 1) {
            int i = cn2Var.p1;
            if (b != 2) {
                green = Color.red(i);
            } else {
                green = Color.blue(i);
            }
        } else {
            green = Color.green(cn2Var.p1);
        }
        float f = green / 255.0f;
        float M2 = hl.M(13.0f);
        Paint paint = this.b;
        float strokeWidth = M2 - (paint.getStrokeWidth() / 2.0f);
        float max = Math.max(M + strokeWidth, (((getWidth() - (2.0f * M)) * f) + M) - strokeWidth);
        canvas.drawCircle(max, height, M2, paint);
        jy7.D1(max, height, strokeWidth, this.d, canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                }
            } else {
                b(motionEvent.getX());
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            return true;
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        b(motionEvent.getX());
        return true;
    }
}

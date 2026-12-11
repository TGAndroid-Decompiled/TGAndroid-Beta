package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.TextureView;
import android.view.animation.LinearInterpolator;
public final class y5a extends td2 {
    public boolean Yd;
    public final RectF Zd;
    public final RectF ae;
    public final RectF be;
    public RadialGradient ce;
    public Paint de;
    public Matrix ee;
    private Path fe;
    public Paint ge;
    public final Paint he;
    public c1c ie;
    public final fn je;
    public final int ke;
    public final int le;
    public final z5a me;

    public y5a(z5a z5aVar, Context context, int i, ewb ewbVar, int i2, int i3) {
        super(context, i, false, null, ewbVar);
        this.me = z5aVar;
        this.ke = i2;
        this.le = i3;
        this.Yd = false;
        this.Zd = new RectF();
        this.ae = new RectF();
        this.be = new RectF();
        this.fe = new Path();
        this.he = new Paint(1);
        this.je = new fn(0.0f, this, 0L, 120L, new LinearInterpolator());
    }

    @Override
    public final void B1(float f, Canvas canvas, boolean z) {
        canvas.save();
        z5a z5aVar = this.me;
        if (z5aVar.T) {
            int i = this.P9;
            ca7 ca7Var = z5aVar.N;
            int i2 = 0;
            if (ca7Var != null && ca7Var.P3()) {
                ca7 ca7Var2 = z5aVar.N;
                if (ca7Var2 != null && ca7Var2.D == 19) {
                    i2 = 4;
                }
                i2 += 20;
            }
            canvas.translate(((this.ae.right - (am.M(8 + i2) + i)) - this.R9) * z5aVar.s, 0.0f);
        }
        super.B1(f, canvas, z);
        canvas.restore();
    }

    @Override
    public final void O0(Canvas canvas) {
        Paint paint = this.de;
        z5a z5aVar = this.me;
        if (paint != null) {
            float f = z5aVar.s;
            RectF rectF = z5aVar.S;
            if (f > 0.0f) {
                if (z5aVar.R) {
                    if (this.Yc) {
                        Bitmap bitmap = z5aVar.Q.getBitmap();
                        if (bitmap != null) {
                            canvas.save();
                            this.fe.rewind();
                            this.fe.addCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, Path.Direction.CW);
                            canvas.clipPath(this.fe);
                            canvas.scale(rectF.width() / bitmap.getWidth(), rectF.height() / bitmap.getHeight());
                            canvas.translate(rectF.left, rectF.top);
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                            canvas.restore();
                            bitmap.recycle();
                        }
                    } else {
                        float centerX = rectF.centerX();
                        float centerY = rectF.centerY();
                        float width = rectF.width() / 2.0f;
                        if (this.ge == null) {
                            Paint paint2 = new Paint(1);
                            this.ge = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        canvas.drawCircle(centerX, centerY, width, this.ge);
                    }
                    getPhotoImage().setAlpha(Math.max(1.0f - this.je.d(z5aVar.R), 1.0f - z5aVar.s));
                    getPhotoImage().h(canvas, null);
                } else {
                    getPhotoImage().h(canvas, null);
                }
            }
            this.ee.reset();
            float width2 = (rectF.width() / 76.8f) * z5aVar.w;
            this.ee.postScale(width2, width2);
            this.ee.postTranslate(rectF.centerX(), rectF.centerY());
            this.ce.setLocalMatrix(this.ee);
            canvas.saveLayerAlpha(rectF, 255, 31);
            super.O0(canvas);
            canvas.save();
            canvas.drawRect(rectF, this.de);
            canvas.restore();
            canvas.restore();
        } else {
            super.O0(canvas);
        }
        canvas.saveLayerAlpha(z5aVar.S, (int) (z5aVar.w * 178.0f), 31);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.he;
        paint3.setStyle(style);
        paint3.setStrokeWidth(am.M(3.33f));
        paint3.setColor(-1);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        RectF rectF2 = am.P;
        rectF2.set(z5aVar.S);
        rectF2.inset(am.M(7.0f), am.M(7.0f));
        canvas.drawArc(rectF2, -90.0f, (1.0f - z5aVar.b0) * (-360.0f), false, paint3);
        if (this.ie == null) {
            c1c c1cVar = new c1c(120);
            this.ie = c1cVar;
            c1cVar.b = true;
        }
        paint3.setStrokeWidth(am.M(2.8f));
        this.ie.a((1.0f - z5aVar.b0) * (-360.0f), 1.0f, canvas, paint3, rectF2);
        canvas.restore();
    }

    @Override
    public final void P0(Canvas canvas) {
        float f = this.me.w;
        Typeface typeface = am.a;
        super.P0(canvas);
    }

    @Override
    public final int getBoundsLeft() {
        return 0;
    }

    @Override
    public final int getBoundsRight() {
        return getWidth();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        z5a z5aVar = this.me;
        boolean z = z5aVar.T;
        RectF rectF = z5aVar.S;
        if (z) {
            boolean z2 = this.Yd;
            RectF rectF2 = this.ae;
            RectF rectF3 = this.Zd;
            if (!z2) {
                rectF3.set(getPhotoImage().L0, getPhotoImage().M0, getPhotoImage().w(), getPhotoImage().x());
                float min = Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.92f;
                rectF2.set((getMeasuredWidth() - min) / 2.0f, (getMeasuredHeight() - min) / 2.0f, (getMeasuredWidth() + min) / 2.0f, (getMeasuredHeight() + min) / 2.0f);
                this.Yd = true;
                this.ce = new RadialGradient(0.0f, 0.0f, 48.0f, new int[]{-1, -1, 0}, new float[]{0.0f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint(1);
                this.de = paint;
                paint.setShader(this.ce);
                this.de.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                this.ee = new Matrix();
            }
            am.Y1(z5aVar.s, rectF3, rectF2, rectF);
            RectF rectF4 = this.be;
            if (!rectF4.equals(rectF)) {
                rectF4.set(rectF);
                z5aVar.c.invalidate();
            }
            y3(rectF.left, rectF.top, rectF.width(), rectF.height());
            getPhotoImage().q0((int) rectF.width());
            if (z5aVar.s > 0.0f && z5aVar.R) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            } else {
                canvas2 = canvas;
            }
            this.Fd = 1.0f - z5aVar.s;
        } else {
            canvas2 = canvas;
        }
        e1(canvas2);
        if (z5aVar.T && z5aVar.s > 0.0f && z5aVar.R) {
            canvas2.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.ke, this.le);
    }

    @Override
    public final void r1(Canvas canvas, float f, Integer num) {
        canvas.save();
        tc9 tc9Var = this.N;
        z5a z5aVar = this.me;
        canvas.translate(am.X1(z5aVar.s, 0, -tc9Var.b), am.X1(z5aVar.s, z5aVar.P.getBackgroundDrawableBottom() - getBackgroundDrawableBottom(), tc9Var.n));
        super.r1(canvas, (1.0f - z5aVar.s) * f, num);
        canvas.restore();
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        TextureView textureView = this.me.Q;
        if (textureView != null && i == 8) {
            textureView.setVisibility(i);
        }
    }

    @Override
    public final void setPressed(boolean z) {
    }
}

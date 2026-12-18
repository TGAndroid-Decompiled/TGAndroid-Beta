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
public final class yea extends bf2 {
    public obc Ae;
    public final hn Be;
    public final int Ce;
    public final int De;
    public final zea Ee;
    public boolean qe;
    public final RectF re;
    public final RectF se;
    public final RectF te;
    public RadialGradient ue;
    public Paint ve;
    public Matrix we;
    private Path xe;
    public Paint ye;
    public final Paint ze;

    public yea(zea zeaVar, Context context, int i, f6c f6cVar, int i2, int i3) {
        super(context, i, false, null, f6cVar);
        this.Ee = zeaVar;
        this.Ce = i2;
        this.De = i3;
        this.qe = false;
        this.re = new RectF();
        this.se = new RectF();
        this.te = new RectF();
        this.xe = new Path();
        this.ze = new Paint(1);
        this.Be = new hn(0.0f, this, 0L, 120L, new LinearInterpolator());
    }

    @Override
    public final void M0(Canvas canvas) {
        Paint paint = this.ve;
        zea zeaVar = this.Ee;
        if (paint != null) {
            float f = zeaVar.s;
            RectF rectF = zeaVar.V;
            if (f > 0.0f) {
                if (zeaVar.U) {
                    if (this.id) {
                        Bitmap bitmap = zeaVar.T.getBitmap();
                        if (bitmap != null) {
                            canvas.save();
                            this.xe.rewind();
                            this.xe.addCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, Path.Direction.CW);
                            canvas.clipPath(this.xe);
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
                        if (this.ye == null) {
                            Paint paint2 = new Paint(1);
                            this.ye = paint2;
                            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                        }
                        canvas.drawCircle(centerX, centerY, width, this.ye);
                    }
                    getPhotoImage().setAlpha(Math.max(1.0f - this.Be.d(zeaVar.U), 1.0f - zeaVar.s));
                    getPhotoImage().g(canvas);
                } else {
                    getPhotoImage().g(canvas);
                }
            }
            this.we.reset();
            float width2 = (rectF.width() / 76.8f) * zeaVar.w;
            this.we.postScale(width2, width2);
            this.we.postTranslate(rectF.centerX(), rectF.centerY());
            this.ue.setLocalMatrix(this.we);
            canvas.saveLayerAlpha(rectF, 255, 31);
            super.M0(canvas);
            canvas.save();
            canvas.drawRect(rectF, this.ve);
            canvas.restore();
            canvas.restore();
        } else {
            super.M0(canvas);
        }
        canvas.saveLayerAlpha(zeaVar.V, (int) (zeaVar.w * 178.0f), 31);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint3 = this.ze;
        paint3.setStyle(style);
        paint3.setStrokeWidth(cm.M(3.33f));
        paint3.setColor(-1);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        RectF rectF2 = cm.P;
        rectF2.set(zeaVar.V);
        rectF2.inset(cm.M(7.0f), cm.M(7.0f));
        canvas.drawArc(rectF2, -90.0f, (1.0f - zeaVar.f0) * (-360.0f), false, paint3);
        if (this.Ae == null) {
            obc obcVar = new obc(120);
            this.Ae = obcVar;
            obcVar.b = true;
        }
        paint3.setStrokeWidth(cm.M(2.8f));
        this.Ae.a((1.0f - zeaVar.f0) * (-360.0f), 1.0f, canvas, paint3, rectF2);
        canvas.restore();
    }

    @Override
    public final void N0(Canvas canvas) {
        float f = this.Ee.w;
        Typeface typeface = cm.a;
        super.N0(canvas);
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
        zea zeaVar = this.Ee;
        boolean z = zeaVar.W;
        RectF rectF = zeaVar.V;
        if (z) {
            boolean z2 = this.qe;
            RectF rectF2 = this.se;
            RectF rectF3 = this.re;
            if (!z2) {
                rectF3.set(getPhotoImage().O0, getPhotoImage().P0, getPhotoImage().v(), getPhotoImage().w());
                float min = Math.min(getMeasuredWidth(), getMeasuredHeight()) * 0.92f;
                rectF2.set((getMeasuredWidth() - min) / 2.0f, (getMeasuredHeight() - min) / 2.0f, (getMeasuredWidth() + min) / 2.0f, (getMeasuredHeight() + min) / 2.0f);
                this.qe = true;
                this.ue = new RadialGradient(0.0f, 0.0f, 48.0f, new int[]{-1, -1, 0}, new float[]{0.0f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
                Paint paint = new Paint(1);
                this.ve = paint;
                paint.setShader(this.ue);
                this.ve.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                this.we = new Matrix();
            }
            cm.Y1(zeaVar.s, rectF3, rectF2, rectF);
            RectF rectF4 = this.te;
            if (!rectF4.equals(rectF)) {
                rectF4.set(rectF);
                zeaVar.c.invalidate();
            }
            B3(rectF.left, rectF.top, rectF.width(), rectF.height());
            getPhotoImage().p0((int) rectF.width());
            if (zeaVar.s > 0.0f && zeaVar.U) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            } else {
                canvas2 = canvas;
            }
            this.Xd = 1.0f - zeaVar.s;
        } else {
            canvas2 = canvas;
        }
        c1(canvas2);
        if (zeaVar.W && zeaVar.s > 0.0f && zeaVar.U) {
            canvas2.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(this.Ce, this.De);
    }

    @Override
    public final void p1(Canvas canvas, float f, Integer num) {
        canvas.save();
        wk9 wk9Var = this.R;
        zea zeaVar = this.Ee;
        canvas.translate(cm.X1(zeaVar.s, 0, -wk9Var.b), cm.X1(zeaVar.s, zeaVar.S.getBackgroundDrawableBottom() - getBackgroundDrawableBottom(), wk9Var.n));
        super.p1(canvas, (1.0f - zeaVar.s) * f, num);
        canvas.restore();
    }

    @Override
    public final void setVisibility(int i) {
        super.setVisibility(i);
        TextureView textureView = this.Ee.T;
        if (textureView != null && i == 8) {
            textureView.setVisibility(i);
        }
    }

    @Override
    public final void z1(float f, Canvas canvas, boolean z) {
        canvas.save();
        zea zeaVar = this.Ee;
        if (zeaVar.W) {
            int i = this.V9;
            ug7 ug7Var = zeaVar.Q;
            int i2 = 0;
            if (ug7Var != null && ug7Var.T3()) {
                ug7 ug7Var2 = zeaVar.Q;
                if (ug7Var2 != null && ug7Var2.D == 19) {
                    i2 = 4;
                }
                i2 += 20;
            }
            canvas.translate(((this.se.right - (cm.M(8 + i2) + i)) - this.X9) * zeaVar.s, 0.0f);
        }
        super.z1(f, canvas, z);
        canvas.restore();
    }

    @Override
    public final void setPressed(boolean z) {
    }
}

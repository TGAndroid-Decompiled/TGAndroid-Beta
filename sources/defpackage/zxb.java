package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
public final class zxb extends gf0 {
    public Drawable H;
    public final boolean I;
    public float J;
    public float K;
    public final jyb L;

    public zxb(jyb jybVar, Activity activity) {
        super(activity);
        this.L = jybVar;
        this.I = true;
    }

    @Override
    public Drawable getBackground() {
        return this.H;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.J = 0.0f;
        this.K = 0.0f;
        boolean z = this.I;
        jyb jybVar = this.L;
        if (z) {
            Drawable drawable = this.H;
            if (!(drawable instanceof ColorDrawable) && !(drawable instanceof GradientDrawable) && !(drawable instanceof em7)) {
                if (drawable instanceof BitmapDrawable) {
                    if (((BitmapDrawable) drawable).getTileModeX() == Shader.TileMode.REPEAT) {
                        canvas.save();
                        float f = 2.0f / ul.p;
                        canvas.scale(f, f);
                        this.H.setBounds(0, 0, (int) Math.ceil(getMeasuredWidth() / f), (int) Math.ceil(getMeasuredHeight() / f));
                        this.H.draw(canvas);
                        canvas.restore();
                    } else {
                        int measuredHeight = getMeasuredHeight();
                        float max = Math.max(getMeasuredWidth() / this.H.getIntrinsicWidth(), measuredHeight / this.H.getIntrinsicHeight());
                        int ceil = (int) Math.ceil(this.H.getIntrinsicWidth() * max * jybVar.A1);
                        int ceil2 = (int) Math.ceil(this.H.getIntrinsicHeight() * max * jybVar.A1);
                        int measuredWidth = (getMeasuredWidth() - ceil) / 2;
                        int i = (measuredHeight - ceil2) / 2;
                        this.K = i;
                        this.H.setBounds(measuredWidth, i, ceil + measuredWidth, ceil2 + i);
                        this.H.draw(canvas);
                    }
                }
            } else {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                this.H.draw(canvas);
            }
        }
        if (jybVar.c2) {
            if (!jybVar.c.isFinished() && jybVar.c.computeScrollOffset()) {
                if (jybVar.c.getStartX() < jybVar.Y1 && jybVar.c.getStartX() > 0) {
                    jybVar.Z1 = jybVar.c.getCurrX();
                }
                jybVar.X0();
                invalidate();
            }
            canvas.save();
            float f2 = -jybVar.Z1;
            this.J = f2;
            canvas.translate(f2, 0.0f);
            super.onDraw(canvas);
            canvas.restore();
        } else {
            super.onDraw(canvas);
        }
        if (jybVar.O1) {
            float f3 = jybVar.p1;
            if (f3 > 0.0f) {
                canvas.drawColor(qo2.o(-16777216, (int) (f3 * 255.0f * jybVar.q1)));
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        jyb jybVar = this.L;
        b4d b4dVar = jybVar.x1;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        b4dVar.getClass();
        float a = b4d.a(measuredWidth, measuredHeight);
        jybVar.A1 = a;
        if (jybVar.G1) {
            setScaleX(a);
            setScaleY(jybVar.A1);
        }
        if (jybVar.b == 2) {
            getMeasuredWidth();
            getMeasuredHeight();
        }
        int measuredWidth2 = getMeasuredWidth() + (getMeasuredHeight() << 16);
        if (jybVar.d2 != measuredWidth2) {
            jybVar.c2 = false;
            Bitmap bitmap = jybVar.E1;
            if (bitmap != null) {
                int measuredHeight2 = (int) ((getMeasuredHeight() / jybVar.E1.getHeight()) * bitmap.getWidth());
                if (measuredHeight2 - getMeasuredWidth() > 100) {
                    jybVar.c2 = true;
                    jybVar.b2 = (int) ((jybVar.E1.getHeight() / getMeasuredHeight()) * getMeasuredWidth());
                    float measuredWidth3 = (measuredHeight2 - getMeasuredWidth()) / 2.0f;
                    jybVar.Z1 = measuredWidth3;
                    jybVar.a2 = measuredWidth3;
                    jybVar.Y1 = measuredWidth3 * 2.0f;
                    u(measuredHeight2, getMeasuredHeight());
                    this.w = true;
                    jybVar.X0();
                }
            }
            if (!jybVar.c2) {
                u(-1, -1);
                this.w = false;
            }
        }
        jybVar.d2 = measuredWidth2;
    }

    @Override
    public void setBackground(Drawable drawable) {
        this.H = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.H != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}

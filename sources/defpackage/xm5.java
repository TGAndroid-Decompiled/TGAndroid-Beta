package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class xm5 extends View implements e8c {
    public xl5 H;
    public xl5 I;
    public int J;
    public float K;
    public final ym5 L;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final le0 c;
    public final hn0 d;
    public final hn0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final xl5[] y;

    public xm5(ym5 ym5Var, Context context) {
        super(context);
        this.L = ym5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new le0((h8c) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new xl5[3];
        this.J = -1;
        this.K = 1.0f;
        hn0 hn0Var = new hn0(9);
        this.d = hn0Var;
        hn0 hn0Var2 = new hn0(12);
        this.e = hn0Var2;
        hn0Var.a = cn.M(76.0f);
        hn0Var.b = cn.M(92.0f);
        hn0Var.b();
        hn0Var2.a = cn.M(80.0f);
        hn0Var2.b = cn.M(95.0f);
        hn0Var2.b();
        paint.setColor(or2.f(0.0f, l8c.v0(null, l8c.Yg, false), l8c.v0(null, l8c.Zg, false)));
        paint.setAlpha(102);
        paint2.setColor(or2.p(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        eo5 eo5Var = this.L.q0;
        if (!eo5Var.k && ((groupCallParticipant = eo5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) {
            if (eo5Var.e) {
                i = 1;
            } else {
                i = 0;
            }
        } else {
            i = 2;
        }
        if (i == this.J) {
            return;
        }
        this.J = i;
        xl5[] xl5VarArr = this.y;
        if (xl5VarArr[i] == null) {
            xl5VarArr[i] = new xl5(i);
            int i2 = this.J;
            if (i2 == 2) {
                xl5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{l8c.v0(null, l8c.Rh, false), l8c.v0(null, l8c.Th, false), l8c.v0(null, l8c.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                xl5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{l8c.v0(null, l8c.oh, false), l8c.v0(null, l8c.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                xl5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{l8c.v0(null, l8c.sh, false), l8c.v0(null, l8c.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        xl5 xl5Var = xl5VarArr[this.J];
        xl5 xl5Var2 = this.H;
        if (xl5Var != xl5Var2) {
            this.I = xl5Var2;
            this.H = xl5Var;
            if (xl5Var2 != null && z) {
                this.K = 0.0f;
            } else {
                this.K = 1.0f;
                this.I = null;
            }
        }
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
        this.b.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        this.b.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        xl5 xl5Var;
        float f;
        xl5 xl5Var2;
        super.onDraw(canvas);
        RectF rectF = cn.P;
        um5 um5Var = this.L.a;
        rectF.set(um5Var.getX() + um5Var.S, um5Var.getY() + um5Var.R, (um5Var.getX() + um5Var.getMeasuredWidth()) - um5Var.S, um5Var.getY() + um5Var.getMeasuredHeight() + um5Var.R);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(f2, f3, width, height);
        imageReceiver.p0((int) um5Var.b);
        imageReceiver.g(canvas);
        float f4 = um5Var.b;
        canvas.drawRoundRect(rectF, f4, f4, this.h);
        float f5 = this.r;
        float f6 = this.n;
        if (f5 != f6) {
            float f7 = this.s;
            float f8 = (16.0f * f7) + f6;
            this.n = f8;
            if (f7 > 0.0f) {
                if (f8 > f5) {
                    this.n = f5;
                }
                f5 = f8;
            } else {
                if (f8 < f5) {
                    this.n = f5;
                }
                f5 = f8;
            }
        } else {
            f5 = f6;
        }
        float f9 = this.K;
        if (f9 != 1.0f) {
            if (this.I != null) {
                f9 += 0.07272727f;
                this.K = f9;
            }
            if (f9 >= 1.0f) {
                this.K = 1.0f;
                this.I = null;
            }
        }
        float f10 = (f5 * 0.8f) + 1.0f;
        canvas.save();
        canvas.scale(f10, f10, this.w, this.x);
        xl5 xl5Var3 = this.H;
        if (xl5Var3 != null) {
            xl5Var3.b((int) (this.x - cn.M(100.0f)), (int) (this.w - cn.M(100.0f)), cn.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        hn0 hn0Var = this.e;
        hn0Var.e(f11, 1.0f);
        float f12 = this.n;
        hn0 hn0Var2 = this.d;
        hn0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (xl5Var2 = this.I) != null) {
                paint.setShader(xl5Var2.g);
                f = 1.0f - this.K;
            } else {
                if (i == 1 && (xl5Var = this.H) != null) {
                    paint.setShader(xl5Var.g);
                    f = this.K;
                }
            }
            paint.setAlpha((int) (f * 76.0f));
            hn0Var.a(this.w, this.x, canvas, paint);
            hn0Var2.a(this.w, this.x, canvas, paint);
        }
        canvas.restore();
        float f13 = (this.n * 0.2f) + 1.0f;
        canvas.save();
        canvas.scale(f13, f13, this.w, this.x);
        this.a.g(canvas);
        canvas.restore();
        invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        super.onMeasure(i, i2);
        float M = cn.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (yl5.t5) {
            f = 0.0f;
        } else {
            f = (-getMeasuredHeight()) * 0.12f;
        }
        this.x = measuredHeight + f;
        float f2 = M / 2.0f;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.p0((int) f2);
        imageReceiver.h0(this.w - f2, this.x - f2, M, M);
    }

    @Override
    public final void updateColors() {
        try {
            this.f.setColor(or2.f(0.0f, l8c.v0(null, l8c.Yg, false), l8c.v0(null, l8c.Zg, false)));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

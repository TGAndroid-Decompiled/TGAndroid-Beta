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
public final class xf5 extends View implements bwb {
    public we5 E;
    public we5 F;
    public int G;
    public float H;
    public final yf5 I;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final zc0 c;
    public final ql0 d;
    public final ql0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final we5[] y;

    public xf5(yf5 yf5Var, Context context) {
        super(context);
        this.I = yf5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new zc0((ewb) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new we5[3];
        this.G = -1;
        this.H = 1.0f;
        ql0 ql0Var = new ql0(9);
        this.d = ql0Var;
        ql0 ql0Var2 = new ql0(12);
        this.e = ql0Var2;
        ql0Var.a = am.M(76.0f);
        ql0Var.b = am.M(92.0f);
        ql0Var.b();
        ql0Var2.a = am.M(80.0f);
        ql0Var2.b = am.M(95.0f);
        ql0Var2.b();
        paint.setColor(vo2.f(0.0f, jwb.x0(null, jwb.eh, false), jwb.x0(null, jwb.fh, false)));
        paint.setAlpha(102);
        paint2.setColor(vo2.o(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        eh5 eh5Var = this.I.n0;
        if (!eh5Var.k && ((groupCallParticipant = eh5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) {
            if (eh5Var.e) {
                i = 1;
            } else {
                i = 0;
            }
        } else {
            i = 2;
        }
        if (i == this.G) {
            return;
        }
        this.G = i;
        we5[] we5VarArr = this.y;
        if (we5VarArr[i] == null) {
            we5VarArr[i] = new we5(i);
            int i2 = this.G;
            if (i2 == 2) {
                we5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{jwb.x0(null, jwb.Xh, false), jwb.x0(null, jwb.Zh, false), jwb.x0(null, jwb.Yh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                we5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{jwb.x0(null, jwb.uh, false), jwb.x0(null, jwb.wh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                we5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{jwb.x0(null, jwb.yh, false), jwb.x0(null, jwb.xh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        we5 we5Var = we5VarArr[this.G];
        we5 we5Var2 = this.E;
        if (we5Var != we5Var2) {
            this.F = we5Var2;
            this.E = we5Var;
            if (we5Var2 != null && z) {
                this.H = 0.0f;
            } else {
                this.H = 1.0f;
                this.F = null;
            }
        }
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.I();
        this.b.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        this.b.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        we5 we5Var;
        float f;
        we5 we5Var2;
        super.onDraw(canvas);
        RectF rectF = am.P;
        uf5 uf5Var = this.I.a;
        rectF.set(uf5Var.getX() + uf5Var.P, uf5Var.getY() + uf5Var.O, (uf5Var.getX() + uf5Var.getMeasuredWidth()) - uf5Var.P, uf5Var.getY() + uf5Var.getMeasuredHeight() + uf5Var.O);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, f3, width, height);
        imageReceiver.q0((int) uf5Var.b);
        imageReceiver.h(canvas, null);
        float f4 = uf5Var.b;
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
        float f9 = this.H;
        if (f9 != 1.0f) {
            if (this.F != null) {
                f9 += 0.07272727f;
                this.H = f9;
            }
            if (f9 >= 1.0f) {
                this.H = 1.0f;
                this.F = null;
            }
        }
        float f10 = (f5 * 0.8f) + 1.0f;
        canvas.save();
        canvas.scale(f10, f10, this.w, this.x);
        we5 we5Var3 = this.E;
        if (we5Var3 != null) {
            we5Var3.b((int) (this.x - am.M(100.0f)), (int) (this.w - am.M(100.0f)), am.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        ql0 ql0Var = this.e;
        ql0Var.e(f11, 1.0f);
        float f12 = this.n;
        ql0 ql0Var2 = this.d;
        ql0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (we5Var2 = this.F) != null) {
                paint.setShader(we5Var2.g);
                f = 1.0f - this.H;
            } else {
                if (i == 1 && (we5Var = this.E) != null) {
                    paint.setShader(we5Var.g);
                    f = this.H;
                }
            }
            paint.setAlpha((int) (f * 76.0f));
            ql0Var.a(this.w, this.x, canvas, paint);
            ql0Var2.a(this.w, this.x, canvas, paint);
        }
        canvas.restore();
        float f13 = (this.n * 0.2f) + 1.0f;
        canvas.save();
        canvas.scale(f13, f13, this.w, this.x);
        this.a.h(canvas, null);
        canvas.restore();
        invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        super.onMeasure(i, i2);
        float M = am.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (xe5.q5) {
            f = 0.0f;
        } else {
            f = (-getMeasuredHeight()) * 0.12f;
        }
        this.x = measuredHeight + f;
        float f2 = M / 2.0f;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.q0((int) f2);
        imageReceiver.i0(this.w - f2, this.x - f2, M, M);
    }

    @Override
    public final void updateColors() {
        try {
            this.f.setColor(vo2.f(0.0f, jwb.x0(null, jwb.eh, false), jwb.x0(null, jwb.fh, false)));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

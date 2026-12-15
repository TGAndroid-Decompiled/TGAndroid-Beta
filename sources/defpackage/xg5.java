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
public final class xg5 extends View implements zxb {
    public wf5 E;
    public wf5 F;
    public int G;
    public float H;
    public final yg5 I;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final ad0 c;
    public final ql0 d;
    public final ql0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final wf5[] y;

    public xg5(yg5 yg5Var, Context context) {
        super(context);
        this.I = yg5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new ad0((cyb) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new wf5[3];
        this.G = -1;
        this.H = 1.0f;
        ql0 ql0Var = new ql0(9);
        this.d = ql0Var;
        ql0 ql0Var2 = new ql0(12);
        this.e = ql0Var2;
        ql0Var.a = bm.M(76.0f);
        ql0Var.b = bm.M(92.0f);
        ql0Var.b();
        ql0Var2.a = bm.M(80.0f);
        ql0Var2.b = bm.M(95.0f);
        ql0Var2.b();
        paint.setColor(hp2.f(0.0f, gyb.v0(null, gyb.Yg, false), gyb.v0(null, gyb.Zg, false)));
        paint.setAlpha(102);
        paint2.setColor(hp2.o(-16777216, 127));
    }

    public final void a(boolean z) {
        int i;
        TLRPC.GroupCallParticipant groupCallParticipant;
        ei5 ei5Var = this.I.n0;
        if (!ei5Var.k && ((groupCallParticipant = ei5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) {
            if (ei5Var.e) {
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
        wf5[] wf5VarArr = this.y;
        if (wf5VarArr[i] == null) {
            wf5VarArr[i] = new wf5(i);
            int i2 = this.G;
            if (i2 == 2) {
                wf5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{gyb.v0(null, gyb.Rh, false), gyb.v0(null, gyb.Th, false), gyb.v0(null, gyb.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                wf5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{gyb.v0(null, gyb.oh, false), gyb.v0(null, gyb.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                wf5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{gyb.v0(null, gyb.sh, false), gyb.v0(null, gyb.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        wf5 wf5Var = wf5VarArr[this.G];
        wf5 wf5Var2 = this.E;
        if (wf5Var != wf5Var2) {
            this.F = wf5Var2;
            this.E = wf5Var;
            if (wf5Var2 != null && z) {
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
        wf5 wf5Var;
        float f;
        wf5 wf5Var2;
        super.onDraw(canvas);
        RectF rectF = bm.P;
        ug5 ug5Var = this.I.a;
        rectF.set(ug5Var.getX() + ug5Var.P, ug5Var.getY() + ug5Var.O, (ug5Var.getX() + ug5Var.getMeasuredWidth()) - ug5Var.P, ug5Var.getY() + ug5Var.getMeasuredHeight() + ug5Var.O);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, f3, width, height);
        imageReceiver.q0((int) ug5Var.b);
        imageReceiver.h(canvas, null);
        float f4 = ug5Var.b;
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
        wf5 wf5Var3 = this.E;
        if (wf5Var3 != null) {
            wf5Var3.b((int) (this.x - bm.M(100.0f)), (int) (this.w - bm.M(100.0f)), bm.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        ql0 ql0Var = this.e;
        ql0Var.e(f11, 1.0f);
        float f12 = this.n;
        ql0 ql0Var2 = this.d;
        ql0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i == 0 && (wf5Var2 = this.F) != null) {
                paint.setShader(wf5Var2.g);
                f = 1.0f - this.H;
            } else {
                if (i == 1 && (wf5Var = this.E) != null) {
                    paint.setShader(wf5Var.g);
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
        float M = bm.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        float measuredHeight = getMeasuredHeight() >> 1;
        if (xf5.q5) {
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
            this.f.setColor(hp2.f(0.0f, gyb.v0(null, gyb.Yg, false), gyb.v0(null, gyb.Zg, false)));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

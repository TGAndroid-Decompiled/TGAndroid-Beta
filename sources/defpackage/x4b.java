package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class x4b {
    public int a;
    public final RectF b = new RectF();
    public final lm c;
    public final lm d;
    public final lm e;
    public LinearGradient f;
    public final Matrix g;
    public final Paint h;
    public final boolean i;
    public long j;
    public final ImageReceiver k;
    public final bc0 l;
    public final bc0 m;
    public ppb n;
    public ppb o;
    public boolean p;
    public final h51 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public ppb u;
    public int v;
    public final y4b w;

    public x4b(y4b y4bVar, boolean z, long j) {
        String str;
        this.w = y4bVar;
        q53 q53Var = q53.h;
        this.c = new lm(y4bVar, 0L, 600L, q53Var);
        this.d = new lm(y4bVar, 0L, 200L, q53Var);
        this.e = new lm(y4bVar, 0L, 350L, q53Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(y4bVar);
        this.k = imageReceiver;
        bc0 bc0Var = new bc0((vsb) null);
        this.l = bc0Var;
        bc0 bc0Var2 = new bc0((vsb) null);
        this.m = bc0Var2;
        this.q = new h51(y4bVar);
        this.i = z;
        this.j = j;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        z4b z4bVar = y4bVar.w;
        if (i >= 0) {
            TLRPC.User X1 = fg7.s1(z4bVar.i1).X1(Long.valueOf(j));
            str = lgc.l(X1);
            bc0Var.q(X1);
            imageReceiver.U(X1, bc0Var, null);
        } else {
            TLRPC.Chat M0 = fg7.s1(z4bVar.i1).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            bc0Var.p(M0);
            imageReceiver.U(M0, bc0Var, null);
        }
        imageReceiver.q0(gl.M(56.0f));
        imageReceiver.I();
        imageReceiver.B0 = true;
        bc0Var2.f(21);
        bc0Var2.g(zsb.v0(zsb.c8, z4bVar.h1));
        this.n = new ppb(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float e = this.c.e(false, this.a);
        int i = this.a;
        y4b y4bVar = this.w;
        if (i >= 0 && i < y4bVar.d.size()) {
            z = true;
        }
        float d = this.d.d(z);
        canvas.save();
        float width = (y4bVar.getWidth() - gl.M(80.0f)) / Math.max(1.0f, y4bVar.n);
        float M = ((y4bVar.n - (e + 0.5f)) * width) + gl.M(40.0f);
        float M2 = gl.M(40.0f);
        float f4 = width / 2.0f;
        this.b.set(M - f4, M2 - gl.M(50.0f), f4 + M, gl.M(50.0f) + M2);
        float f5 = (0.3f * d) + 0.7f;
        canvas.scale(f5, f5, M, M2);
        float a = this.q.a(0.04f);
        canvas.scale(a, a, M, M2);
        if (d > 0.0f) {
            float d2 = this.e.d(this.p);
            if (d2 < 1.0f) {
                f3 = 255.0f;
                f = 40.0f;
                f2 = 2.0f;
                ImageReceiver imageReceiver = this.k;
                imageReceiver.i0(M - (gl.M(56.0f) / 2.0f), M2 - (gl.M(56.0f) / 2.0f), gl.M(56.0f), gl.M(56.0f));
                imageReceiver.setAlpha(d);
                imageReceiver.h(canvas, null);
                imageReceiver.setAlpha(1.0f);
            } else {
                f = 40.0f;
                f2 = 2.0f;
                f3 = 255.0f;
            }
            if (d2 > 0.0f) {
                int i2 = (int) M;
                int M3 = i2 - (gl.M(56.0f) / 2);
                int i3 = (int) M2;
                int M4 = i3 - (gl.M(56.0f) / 2);
                int M5 = (gl.M(56.0f) / 2) + i2;
                int M6 = (gl.M(56.0f) / 2) + i3;
                bc0 bc0Var = this.m;
                bc0Var.setBounds(M3, M4, M5, M6);
                bc0Var.y = (int) (d * f3 * d2);
                bc0Var.draw(canvas);
                bc0Var.y = 255;
            }
        } else {
            f = 40.0f;
            f2 = 2.0f;
            f3 = 255.0f;
        }
        RectF rectF = gl.P;
        rectF.set((M - (this.o.c / f2)) - gl.M(5.66f), (gl.M(23.0f) + M2) - (gl.M(16.0f) / f2), (this.o.c / f2) + M + gl.M(5.66f), (gl.M(16.0f) / f2) + gl.M(23.0f) + M2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, y4bVar.f);
        int i4 = (int) (d * f3);
        Paint paint = this.h;
        paint.setAlpha(i4);
        if (this.f != null) {
            Matrix matrix = this.g;
            matrix.reset();
            matrix.postTranslate(0.0f, rectF.top);
            this.f.setLocalMatrix(matrix);
        }
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, paint);
        ppb ppbVar = this.o;
        ppbVar.c(M - (ppbVar.c / f2), gl.M(23.0f) + M2, d, -1, canvas);
        ppb ppbVar2 = this.n;
        ppbVar2.p = width - gl.M(4.0f);
        ppbVar2.c(M - (this.n.j() / f2), gl.M(42.0f) + M2, d, zsb.v0(zsb.G6, y4bVar.w.h1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - gl.M(12.0f), i6 - gl.M(f), gl.M(12.0f) + i5, i6 - gl.M(16.0f));
            this.s.setBounds(i5 - gl.M(12.0f), i6 - gl.M(f), gl.M(12.0f) + i5, i6 - gl.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            ppb ppbVar3 = this.u;
            ppbVar3.c(M - (ppbVar3.c / f2), M2 - gl.M(27.0f), d, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        long j2;
        boolean z;
        String str;
        String str2;
        y4b y4bVar = this.w;
        z4b z4bVar = y4bVar.w;
        if (this.i) {
            if (this.p) {
                j2 = 2666000;
            } else if (this.j == yfc.h(z4bVar.i1).e()) {
                j2 = 0;
            } else {
                j2 = this.j;
            }
            if (j2 != j) {
                int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.p = z;
                if (j == 0 || i == 0) {
                    j = yfc.h(z4bVar.i1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = ue6.M0(2131744697, null);
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    ImageReceiver imageReceiver = this.k;
                    bc0 bc0Var = this.l;
                    if (i2 >= 0) {
                        TLRPC.User X1 = fg7.s1(z4bVar.i1).X1(Long.valueOf(this.j));
                        str = lgc.l(X1);
                        bc0Var.q(X1);
                        imageReceiver.U(X1, bc0Var, null);
                    } else {
                        TLRPC.Chat M0 = fg7.s1(z4bVar.i1).M0(Long.valueOf(-this.j));
                        if (M0 == null) {
                            str = "";
                        } else {
                            str = M0.title;
                        }
                        bc0Var.p(M0);
                        imageReceiver.U(M0, bc0Var, null);
                    }
                    str2 = str;
                }
                this.n = new ppb(str2, 12.0f, null);
                y4bVar.invalidate();
            }
        }
    }
}

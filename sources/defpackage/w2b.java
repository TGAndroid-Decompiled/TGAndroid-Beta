package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class w2b {
    public int a;
    public final RectF b = new RectF();
    public final mn c;
    public final mn d;
    public final mn e;
    public LinearGradient f;
    public final Matrix g;
    public final Paint h;
    public final boolean i;
    public long j;
    public final ImageReceiver k;
    public final rc0 l;
    public final rc0 m;
    public qnb n;
    public qnb o;
    public boolean p;
    public final v51 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public qnb u;
    public int v;
    public final x2b w;

    public w2b(x2b x2bVar, boolean z, long j) {
        String str;
        this.w = x2bVar;
        r53 r53Var = r53.h;
        this.c = new mn(x2bVar, 0L, 600L, r53Var);
        this.d = new mn(x2bVar, 0L, 200L, r53Var);
        this.e = new mn(x2bVar, 0L, 350L, r53Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(x2bVar);
        this.k = imageReceiver;
        rc0 rc0Var = new rc0((wqb) null);
        this.l = rc0Var;
        rc0 rc0Var2 = new rc0((wqb) null);
        this.m = rc0Var2;
        this.q = new v51(x2bVar);
        this.i = z;
        this.j = j;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        y2b y2bVar = x2bVar.w;
        if (i >= 0) {
            TLRPC.User Y1 = ye7.t1(y2bVar.m1).Y1(Long.valueOf(j));
            str = nec.l(Y1);
            rc0Var.q(Y1);
            imageReceiver.U(Y1, rc0Var, null);
        } else {
            TLRPC.Chat N0 = ye7.t1(y2bVar.m1).N0(Long.valueOf(-j));
            if (N0 == null) {
                str = "";
            } else {
                str = N0.title;
            }
            rc0Var.p(N0);
            imageReceiver.U(N0, rc0Var, null);
        }
        imageReceiver.q0(hm.L(56.0f));
        imageReceiver.I();
        imageReceiver.B0 = true;
        rc0Var2.f(21);
        rc0Var2.g(brb.v0(brb.c8, y2bVar.l1));
        this.n = new qnb(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float e = this.c.e(false, this.a);
        int i = this.a;
        x2b x2bVar = this.w;
        if (i >= 0 && i < x2bVar.d.size()) {
            z = true;
        }
        float d = this.d.d(z);
        canvas.save();
        float width = (x2bVar.getWidth() - hm.L(80.0f)) / Math.max(1.0f, x2bVar.n);
        float L = ((x2bVar.n - (e + 0.5f)) * width) + hm.L(40.0f);
        float L2 = hm.L(40.0f);
        float f4 = width / 2.0f;
        this.b.set(L - f4, L2 - hm.L(50.0f), f4 + L, hm.L(50.0f) + L2);
        float f5 = (0.3f * d) + 0.7f;
        canvas.scale(f5, f5, L, L2);
        float a = this.q.a(0.04f);
        canvas.scale(a, a, L, L2);
        if (d > 0.0f) {
            float d2 = this.e.d(this.p);
            if (d2 < 1.0f) {
                f3 = 255.0f;
                f = 40.0f;
                f2 = 2.0f;
                ImageReceiver imageReceiver = this.k;
                imageReceiver.i0(L - (hm.L(56.0f) / 2.0f), L2 - (hm.L(56.0f) / 2.0f), hm.L(56.0f), hm.L(56.0f));
                imageReceiver.setAlpha(d);
                imageReceiver.h(canvas, null);
                imageReceiver.setAlpha(1.0f);
            } else {
                f = 40.0f;
                f2 = 2.0f;
                f3 = 255.0f;
            }
            if (d2 > 0.0f) {
                int i2 = (int) L;
                int L3 = i2 - (hm.L(56.0f) / 2);
                int i3 = (int) L2;
                int L4 = i3 - (hm.L(56.0f) / 2);
                int L5 = (hm.L(56.0f) / 2) + i2;
                int L6 = (hm.L(56.0f) / 2) + i3;
                rc0 rc0Var = this.m;
                rc0Var.setBounds(L3, L4, L5, L6);
                rc0Var.y = (int) (d * f3 * d2);
                rc0Var.draw(canvas);
                rc0Var.y = 255;
            }
        } else {
            f = 40.0f;
            f2 = 2.0f;
            f3 = 255.0f;
        }
        RectF rectF = hm.P;
        rectF.set((L - (this.o.c / f2)) - hm.L(5.66f), (hm.L(23.0f) + L2) - (hm.L(16.0f) / f2), (this.o.c / f2) + L + hm.L(5.66f), (hm.L(16.0f) / f2) + hm.L(23.0f) + L2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, x2bVar.f);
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
        qnb qnbVar = this.o;
        qnbVar.c(L - (qnbVar.c / f2), hm.L(23.0f) + L2, d, -1, canvas);
        qnb qnbVar2 = this.n;
        qnbVar2.p = width - hm.L(4.0f);
        qnbVar2.c(L - (this.n.j() / f2), hm.L(42.0f) + L2, d, brb.v0(brb.G6, x2bVar.w.l1), canvas);
        if (this.v > 0) {
            int i5 = (int) L;
            int i6 = (int) L2;
            this.t.setBounds(i5 - hm.L(12.0f), i6 - hm.L(f), hm.L(12.0f) + i5, i6 - hm.L(16.0f));
            this.s.setBounds(i5 - hm.L(12.0f), i6 - hm.L(f), hm.L(12.0f) + i5, i6 - hm.L(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            qnb qnbVar3 = this.u;
            qnbVar3.c(L - (qnbVar3.c / f2), L2 - hm.L(27.0f), d, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        long j2;
        boolean z;
        String str;
        String str2;
        x2b x2bVar = this.w;
        y2b y2bVar = x2bVar.w;
        if (this.i) {
            if (this.p) {
                j2 = 2666000;
            } else if (this.j == aec.h(y2bVar.m1).e()) {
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
                    j = aec.h(y2bVar.m1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = nd6.M0(2131744673, null);
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    ImageReceiver imageReceiver = this.k;
                    rc0 rc0Var = this.l;
                    if (i2 >= 0) {
                        TLRPC.User Y1 = ye7.t1(y2bVar.m1).Y1(Long.valueOf(this.j));
                        str = nec.l(Y1);
                        rc0Var.q(Y1);
                        imageReceiver.U(Y1, rc0Var, null);
                    } else {
                        TLRPC.Chat N0 = ye7.t1(y2bVar.m1).N0(Long.valueOf(-this.j));
                        if (N0 == null) {
                            str = "";
                        } else {
                            str = N0.title;
                        }
                        rc0Var.p(N0);
                        imageReceiver.U(N0, rc0Var, null);
                    }
                    str2 = str;
                }
                this.n = new qnb(str2, 12.0f, null);
                x2bVar.invalidate();
            }
        }
    }
}

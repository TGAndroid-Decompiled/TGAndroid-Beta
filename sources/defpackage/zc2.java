package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class zc2 {
    public final qd2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public zc2(qd2 qd2Var) {
        this.a = qd2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc2.a(android.graphics.Canvas, float, float):void");
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float f3;
        int i2;
        float M;
        int i3;
        float M2;
        float T1;
        float f4;
        float f5;
        int i4;
        int i5;
        float videoTranscriptionProgress;
        float videoTranscriptionProgress2;
        boolean z;
        float f6;
        Paint paint;
        boolean z2;
        canvas.save();
        qd2 qd2Var = this.a;
        xd2 xd2Var = qd2Var.xb;
        int currentBackgroundRight = qd2Var.getCurrentBackgroundRight() - qd2Var.getCurrentBackgroundLeft();
        if (qd2Var.F) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int M3 = ul.M(f3) + currentBackgroundRight;
        if (qd2Var.Q1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M4 = M3 - ul.M(i2 + 128);
        if (qd2Var.L4 == null) {
            yc2 yc2Var = new yc2(this, qd2Var, qd2Var.G4);
            qd2Var.L4 = yc2Var;
            k97 k97Var = qd2Var.S5;
            TLRPC.Message message = k97Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && mac.p(k97Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            yc2Var.y(z2, false);
            qd2Var.L4.w(mac.o(qd2Var.S5), false);
            qd2Var.L4.x(mac.A(qd2Var.S5), false);
        }
        if (qd2Var.T8 != 0) {
            this.b = ul.T1(to9.w(21.0f, i, M4), qd2Var.f9, 1.0f - qd2Var.getVideoTranscriptionProgress());
            T1 = ul.T1(ul.M(3.0f) + qd2Var.J4, qd2Var.g9 - ul.M(40.0f), 1.0f - qd2Var.getVideoTranscriptionProgress());
            this.c = T1;
        } else {
            float w = to9.w(21.0f, i, M4);
            k97 k97Var2 = qd2Var.S5;
            if (k97Var2 != null && k97Var2.P3()) {
                M = (ul.M(28.0f) * f2) + (qd2Var.getCurrentBackgroundLeft() - ul.M(40.0f));
            } else if (qd2Var.t2()) {
                M = Math.min(qd2Var.getPhotoImage().w() + ul.M(8.0f), qd2Var.getCompactRight() - ul.M(32.0f));
            } else {
                M = (ul.M(8.0f) + qd2Var.getCurrentBackgroundRight()) - (ul.M(40.0f) * f2);
            }
            this.b = ul.T1(w, M, 1.0f - qd2Var.getVideoTranscriptionProgress());
            float f7 = qd2Var.g7 + xd2Var.j0;
            if (qd2Var.J) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M5 = f7 - ul.M(28 - i3);
            xb9 xb9Var = qd2Var.N;
            if (!xb9Var.p) {
                M5 -= xb9Var.i(xd2Var.L1);
            }
            float T12 = ul.T1(M5, (qd2Var.getMediaOffsetY() + (ul.M(44.0f) + qd2Var.jb)) - ul.M(1.7f), qd2Var.getVideoTranscriptionProgress()) + ul.M(1.7f);
            float M6 = ul.M(3.0f) + qd2Var.J4;
            float M7 = T12 - ul.M(12.0f);
            if (qd2Var.S5.P3()) {
                M2 = 0.0f;
            } else {
                M2 = ul.M(28.0f) * f2;
            }
            T1 = ul.T1(M6, M7 - M2, 1.0f - qd2Var.getVideoTranscriptionProgress());
            this.c = T1;
        }
        yc2 yc2Var2 = qd2Var.L4;
        int i6 = (int) this.b;
        int i7 = (int) T1;
        int W1 = ul.W1(1.0f - qd2Var.getVideoTranscriptionProgress(), ul.M(30.0f), ul.M(32.0f));
        int W12 = ul.W1(1.0f - qd2Var.getVideoTranscriptionProgress(), ul.M(24.0f), ul.M(32.0f));
        int W13 = ul.W1(1.0f - qd2Var.getVideoTranscriptionProgress(), ul.M(8.0f), ul.M(16.0f));
        Rect rect = yc2Var2.u;
        if (W1 == rect.width() && W12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f8 = W1 / 2.0f;
            float f9 = W13;
            float f10 = W12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            yc2Var2.G = (float) ((Math.atan((f8 - f9) / f10) * 180.0d) / 3.141592653589793d);
            yc2Var2.H = (float) ((Math.atan(f8 / (f10 - f9)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + W1, i7 + W12);
        int min = Math.min(Math.min(W1, W12) / 2, W13);
        yc2Var2.E = min;
        yc2Var2.F = min << 1;
        yc2 yc2Var3 = qd2Var.L4;
        if (qd2Var.t2()) {
            i4 = svb.Ta;
        } else {
            i4 = svb.Zc;
        }
        int w0 = svb.w0(i4, qd2Var.fc);
        if (qd2Var.S5.P3()) {
            i5 = svb.Jc;
        } else {
            i5 = svb.rk;
        }
        int w02 = svb.w0(i5, qd2Var.fc);
        if (qd2Var.L1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = qd2Var.getVideoTranscriptionProgress();
        }
        int f11 = qo2.f(videoTranscriptionProgress, w0, w02);
        svb.w0(svb.y6, qd2Var.fc);
        qd2Var.S5.O3();
        if (qd2Var.L1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - qd2Var.getVideoTranscriptionProgress();
        }
        d99 d99Var = yc2Var3.p;
        d99 d99Var2 = yc2Var3.n;
        if (yc2Var3.b != f11) {
            z = true;
        } else {
            z = false;
        }
        yc2Var3.b = f11;
        yc2Var3.c = f11;
        int o = qo2.o(f11, (int) (Color.alpha(f11) * 0.156f));
        yc2Var3.a = o;
        yc2Var3.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f11);
        if (svb.I.o()) {
            f6 = 0.3f;
        } else {
            f6 = 0.2f;
        }
        yc2Var3.d = svb.v(o, qo2.o(f11, (int) (alpha * f6)));
        Paint paint2 = yc2Var3.f;
        if (paint2 == null) {
            paint2 = new Paint();
            yc2Var3.f = paint2;
        }
        paint2.setColor(yc2Var3.a);
        yc2Var3.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || yc2Var3.q == null) {
            int M8 = ul.M(f4);
            int i8 = yc2Var3.d;
            kg0 i0 = svb.i0(M8, M8, M8, M8, 0, i8, i8);
            yc2Var3.q = i0;
            i0.setCallback(yc2Var3.r);
        }
        if (z) {
            d99Var2.a0 = true;
            d99Var2.M(yc2Var3.c, "Artboard Outlines");
            d99Var2.j();
            d99Var2.F(true);
            d99Var2.R(0L);
            int alpha2 = Color.alpha(f11);
            yc2Var3.m = alpha2;
            d99Var2.setAlpha(alpha2);
            d99Var.a0 = true;
            d99Var.M(yc2Var3.c, "Artboard Outlines");
            d99Var.j();
            d99Var.F(true);
            d99Var.R(0L);
            int alpha3 = Color.alpha(f11);
            yc2Var3.o = alpha3;
            d99Var.setAlpha(alpha3);
        }
        if (yc2Var3.g == null) {
            Paint paint3 = new Paint(1);
            yc2Var3.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            yc2Var3.g.setStrokeCap(Paint.Cap.ROUND);
        }
        yc2Var3.g.setColor(f11);
        qd2Var.L4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = ul.M(44.0f);
        qd2 qd2Var = this.a;
        canvas.translate(i, qd2Var.getMediaOffsetY() + M + qd2Var.jb + f);
        qd2Var.N4.draw(canvas);
        canvas.restore();
        k97 k97Var = qd2Var.S5;
        if (k97Var.D != 0 && k97Var.k.media_unread) {
            Paint paint = svb.S1;
            if (k97Var.P3()) {
                i2 = svb.tc;
            } else {
                i2 = svb.re;
            }
            paint.setColor(svb.w0(i2, qd2Var.fc));
            canvas.drawCircle(ul.M(6.0f) + i + qd2Var.P4, qd2Var.getMediaOffsetY() + ul.M(51.0f) + qd2Var.jb, ul.M(3.0f), svb.S1);
        }
    }

    public final void d(k97 k97Var, boolean z) {
        boolean z2;
        boolean z3;
        c97 c97Var;
        int M;
        f97 f97Var;
        qd2 qd2Var = this.a;
        xb9 xb9Var = qd2Var.N;
        int i = 0;
        if (!qd2Var.w6 && k97Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        qd2Var.H9 = z2;
        if ((qd2Var.j6 && !k97Var.P3() && (k97Var.Q1() < 0 || k97Var.Q1() == 2666000)) || (((k97Var.p3() && k97Var.A4()) || (k97Var.z3() && k97Var.k.fwd_from.from_id == null)) && ((c97Var = qd2Var.L) == null || (c97Var.l & 4) != 0))) {
            z3 = true;
        } else {
            z3 = false;
        }
        qd2Var.x9 = z3;
        if (ul.Q1()) {
            int Q0 = ul.Q0();
            if (qd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = Q0 - ul.M(i + 50);
            qd2Var.d7 = Math.min(ul.M(270.0f), M);
        } else {
            int parentWidth = qd2Var.getParentWidth();
            if (qd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            M = parentWidth - ul.M(i + 50);
            qd2Var.d7 = Math.min(ul.M(270.0f), M);
        }
        if (qd2Var.L != null) {
            qd2Var.d7 = M;
        }
        int v0 = qd2Var.v0(M, k97Var);
        qd2Var.setMessageObjectInternal(k97Var);
        qd2Var.u0 = ul.M(82.0f) + qd2Var.jb;
        if (ul.M(76.0f) + v0 >= (qd2Var.d7 - qd2Var.P9) - ul.M(12.0f)) {
            qd2Var.u0 = ul.M(14.0f) + qd2Var.u0;
        }
        if (qd2Var.L != null && (f97Var = qd2Var.K) != null && f97Var.d.size() > 1) {
            if ((qd2Var.L.l & 4) == 0) {
                qd2Var.u0 -= ul.M(6.0f);
                qd2Var.W1 -= ul.M(6.0f);
            }
            if ((qd2Var.L.l & 8) == 0) {
                qd2Var.u0 -= ul.M(6.0f);
            }
        }
        if (qd2Var.I) {
            qd2Var.jb -= ul.M(1.0f);
        }
        xb9Var.getClass();
        xb9Var.o(M - ul.M(24.0f), 3);
        if (!xb9Var.p) {
            xb9Var.n = ul.M(12.0f) + xb9Var.m;
            qd2Var.X2(k97Var);
            int i2 = xb9Var.o;
            if (i2 > qd2Var.d7) {
                qd2Var.d7 = i2;
            }
            if (ul.M(24.0f) + xb9Var.r + qd2Var.P9 > qd2Var.d7) {
                xb9Var.n = ul.M(12.0f) + xb9Var.n;
                xb9Var.k -= ul.M(12.0f);
            }
            if (!k97Var.G0 && k97Var.z != null) {
                xb9Var.k = ul.M(14.0f) + xb9Var.k;
            }
            qd2Var.u0 += xb9Var.n;
        }
    }

    public final void e(k97 k97Var, boolean z) {
        int min;
        float f;
        qd2 qd2Var = this.a;
        xb9 xb9Var = qd2Var.N;
        boolean z2 = true;
        qd2Var.H9 = !qd2Var.w6;
        int i = 0;
        if ((!qd2Var.j6 || k97Var.P3() || (k97Var.Q1() >= 0 && k97Var.Q1() != 2666000)) && ((!k97Var.p3() || !k97Var.A4()) && ((!k97Var.z3() || k97Var.k.fwd_from.from_id != null) && (!qd2Var.a7 || k97Var.P3() || (!qd2Var.n6 && (!qd2Var.o6 || !qd2Var.Y6)))))) {
            z2 = false;
        }
        qd2Var.x9 = z2;
        if (ul.Q1()) {
            int Q0 = ul.Q0();
            if (qd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(Q0 - ul.M(i + 50), ul.M(270.0f));
            qd2Var.d7 = min;
        } else {
            int parentWidth = qd2Var.getParentWidth();
            if (qd2Var.Z6) {
                i = 71;
            } else if (z) {
                i = 52;
            }
            min = Math.min(parentWidth - ul.M(i + 50), ul.M(270.0f));
            qd2Var.d7 = min;
        }
        qd2Var.v0(min, k97Var);
        qd2Var.setMessageObjectInternal(k97Var);
        int M = ul.M(70.0f);
        int i2 = qd2Var.jb;
        qd2Var.u0 = M + i2;
        if (qd2Var.I) {
            qd2Var.jb = i2 - ul.M(1.0f);
        }
        xb9Var.getClass();
        if (k97Var.P3()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        xb9Var.o(min - ul.M(f), 3);
        if (!xb9Var.p) {
            xb9Var.n = xb9Var.m;
            if (TextUtils.isEmpty(k97Var.z)) {
                xb9Var.n = ul.M(12.0f) + xb9Var.n;
            } else {
                xb9Var.n = ul.M(8.0f) + xb9Var.n;
            }
            int i3 = xb9Var.o;
            if (i3 > qd2Var.d7) {
                qd2Var.d7 = i3;
            }
            int M2 = ul.M(6.0f) + qd2Var.P9;
            if (k97.b4(k97Var.k) && !k97Var.n4()) {
                M2 -= ul.M(3.0f);
            } else if (k97Var.P3()) {
                M2 += ul.M(20.5f);
            }
            int extraTimeX = qd2Var.getExtraTimeX() + M2;
            if (!qd2Var.w2() && xb9Var.r + extraTimeX >= qd2Var.d7) {
                xb9Var.n = ul.M(12.0f) + xb9Var.n;
                xb9Var.k -= ul.M(12.0f);
            }
            qd2Var.u0 += xb9Var.n;
        }
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.StaticLayout;
import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class wc2 {
    public final pd2 a;
    public float b;
    public float c;
    public StaticLayout d;
    public int e;
    public StaticLayout f;
    public int g;
    public float h;

    public wc2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    public final void a(android.graphics.Canvas r18, float r19, float r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc2.a(android.graphics.Canvas, float, float):void");
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        float f3;
        int i2;
        float M;
        int i3;
        float M2;
        float V1;
        float f4;
        float f5;
        float f6;
        int i4;
        int i5;
        float videoTranscriptionProgress;
        float videoTranscriptionProgress2;
        boolean z;
        float f7;
        Paint paint;
        float f8;
        boolean z2;
        canvas.save();
        pd2 pd2Var = this.a;
        wd2 wd2Var = pd2Var.Vb;
        int m2 = pd2Var.m2(i);
        int currentBackgroundRight = pd2Var.getCurrentBackgroundRight() - pd2Var.getCurrentBackgroundLeft();
        if (pd2Var.I) {
            f3 = 6.0f;
        } else {
            f3 = 0.0f;
        }
        int min = Math.min(m2, nm.M(f3) + currentBackgroundRight);
        if (pd2Var.U1) {
            i2 = 10;
        } else {
            i2 = 0;
        }
        int M3 = min - nm.M(i2 + 128);
        if (pd2Var.P4 == null) {
            vc2 vc2Var = new vc2(this, pd2Var, pd2Var.K4);
            pd2Var.P4 = vc2Var;
            dc7 dc7Var = pd2Var.W5;
            TLRPC.Message message = dc7Var.k;
            if (message != null && message.voiceTranscriptionOpen && message.voiceTranscriptionFinal && a1f.p(dc7Var)) {
                z2 = true;
            } else {
                z2 = false;
            }
            vc2Var.y(z2, false);
            pd2Var.P4.w(a1f.o(pd2Var.W5), false);
            pd2Var.P4.x(a1f.A(pd2Var.W5), false);
        }
        if (pd2Var.m9 != 0) {
            this.b = nm.V1(y69.v(21.0f, i, M3), pd2Var.y9, 1.0f - pd2Var.getVideoTranscriptionProgress());
            V1 = nm.V1(nm.M(3.0f) + pd2Var.N4, pd2Var.z9 - nm.M(40.0f), 1.0f - pd2Var.getVideoTranscriptionProgress());
            this.c = V1;
        } else {
            float v = y69.v(21.0f, i, M3);
            dc7 dc7Var2 = pd2Var.W5;
            if (dc7Var2 != null && dc7Var2.c4()) {
                M = (nm.M(28.0f) * f2) + (pd2Var.getCurrentBackgroundLeft() - nm.M(40.0f));
            } else if (pd2Var.E2()) {
                M = Math.min(pd2Var.getPhotoImage().v() + nm.M(8.0f), pd2Var.getCompactRight() - nm.M(32.0f));
            } else {
                M = (nm.M(8.0f) + pd2Var.getCurrentBackgroundRight()) - (nm.M(40.0f) * f2);
            }
            this.b = nm.V1(v, M, 1.0f - pd2Var.getVideoTranscriptionProgress());
            float f9 = pd2Var.m7 + wd2Var.j0;
            if (pd2Var.M) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            float M4 = f9 - nm.M(28 - i3);
            bf9 bf9Var = pd2Var.R;
            if (!bf9Var.p) {
                M4 -= bf9Var.i(wd2Var.N1);
            }
            float V12 = nm.V1(M4, (pd2Var.getMediaOffsetY() + (nm.M(44.0f) + pd2Var.Gb)) - nm.M(1.7f), pd2Var.getVideoTranscriptionProgress()) + nm.M(1.7f);
            float M5 = nm.M(3.0f) + pd2Var.N4;
            float M6 = V12 - nm.M(12.0f);
            if (pd2Var.W5.c4()) {
                M2 = 0.0f;
            } else {
                M2 = nm.M(28.0f) * f2;
            }
            V1 = nm.V1(M5, M6 - M2, 1.0f - pd2Var.getVideoTranscriptionProgress());
            this.c = V1;
        }
        vc2 vc2Var2 = pd2Var.P4;
        int i6 = (int) this.b;
        int i7 = (int) V1;
        int Y1 = nm.Y1(1.0f - pd2Var.getVideoTranscriptionProgress(), nm.M(30.0f), nm.M(32.0f));
        int Y12 = nm.Y1(1.0f - pd2Var.getVideoTranscriptionProgress(), nm.M(24.0f), nm.M(32.0f));
        int Y13 = nm.Y1(1.0f - pd2Var.getVideoTranscriptionProgress(), nm.M(8.0f), nm.M(16.0f));
        Rect rect = vc2Var2.u;
        if (Y1 == rect.width() && Y12 == rect.height()) {
            f4 = 8.0f;
            f5 = 1.0f;
        } else {
            float f10 = Y1 / 2.0f;
            float f11 = Y13;
            float f12 = Y12 / 2.0f;
            f4 = 8.0f;
            f5 = 1.0f;
            vc2Var2.H = (float) ((Math.atan((f10 - f11) / f12) * 180.0d) / 3.141592653589793d);
            vc2Var2.I = (float) ((Math.atan(f10 / (f12 - f11)) * 180.0d) / 3.141592653589793d);
        }
        rect.set(i6, i7, i6 + Y1, i7 + Y12);
        int min2 = Math.min(Math.min(Y1, Y12) / 2, Y13);
        vc2Var2.F = min2;
        vc2Var2.G = min2 << 1;
        vc2 vc2Var3 = pd2Var.P4;
        if (pd2Var.F2()) {
            if (pd2Var.W5.c4()) {
                f8 = 0.02f;
            } else {
                f8 = 0.0f;
            }
            f6 = f8 + 0.06f;
        } else {
            f6 = 0.156f;
        }
        vc2Var3.B = f6;
        vc2 vc2Var4 = pd2Var.P4;
        if (pd2Var.E2()) {
            i4 = yle.Na;
        } else {
            i4 = yle.Tc;
        }
        int u0 = yle.u0(i4, pd2Var.Dc);
        if (pd2Var.W5.c4()) {
            i5 = yle.Dc;
        } else {
            i5 = yle.lk;
        }
        int u02 = yle.u0(i5, pd2Var.Dc);
        if (pd2Var.P1 == 3) {
            videoTranscriptionProgress = f5;
        } else {
            videoTranscriptionProgress = pd2Var.getVideoTranscriptionProgress();
        }
        int f13 = so2.f(videoTranscriptionProgress, u0, u02);
        yle.u0(yle.s6, pd2Var.Dc);
        pd2Var.W5.b4();
        if (pd2Var.P1 == 3) {
            videoTranscriptionProgress2 = 0.0f;
        } else {
            videoTranscriptionProgress2 = f5 - pd2Var.getVideoTranscriptionProgress();
        }
        ic9 ic9Var = vc2Var4.p;
        ic9 ic9Var2 = vc2Var4.n;
        if (vc2Var4.b != f13) {
            z = true;
        } else {
            z = false;
        }
        vc2Var4.b = f13;
        vc2Var4.c = f13;
        int p = so2.p(f13, (int) (Color.alpha(f13) * vc2Var4.B));
        vc2Var4.a = p;
        vc2Var4.e = videoTranscriptionProgress2;
        float alpha = Color.alpha(f13);
        if (yle.I.o()) {
            f7 = 0.3f;
        } else {
            f7 = 0.2f;
        }
        vc2Var4.d = yle.s(p, so2.p(f13, (int) (alpha * f7)));
        Paint paint2 = vc2Var4.f;
        if (paint2 == null) {
            paint2 = new Paint();
            vc2Var4.f = paint2;
        }
        paint2.setColor(vc2Var4.a);
        vc2Var4.f.setAlpha((int) ((f5 - videoTranscriptionProgress2) * paint.getAlpha()));
        if (z || vc2Var4.q == null) {
            int M7 = nm.M(f4);
            int i8 = vc2Var4.d;
            qw9 h0 = yle.h0(M7, M7, M7, M7, 0, i8, i8);
            vc2Var4.q = h0;
            h0.setCallback(vc2Var4.r);
        }
        if (z) {
            ic9Var2.d0 = true;
            ic9Var2.M(vc2Var4.c, "Artboard Outlines");
            ic9Var2.j();
            ic9Var2.F(true);
            ic9Var2.R(0L);
            int alpha2 = Color.alpha(f13);
            vc2Var4.m = alpha2;
            ic9Var2.setAlpha(alpha2);
            ic9Var.d0 = true;
            ic9Var.M(vc2Var4.c, "Artboard Outlines");
            ic9Var.j();
            ic9Var.F(true);
            ic9Var.R(0L);
            int alpha3 = Color.alpha(f13);
            vc2Var4.o = alpha3;
            ic9Var.setAlpha(alpha3);
        }
        if (vc2Var4.g == null) {
            Paint paint3 = new Paint(1);
            vc2Var4.g = paint3;
            paint3.setStyle(Paint.Style.STROKE);
            vc2Var4.g.setStrokeCap(Paint.Cap.ROUND);
        }
        vc2Var4.g.setColor(f13);
        pd2Var.P4.g(canvas, f);
        canvas.restore();
    }

    public final void c(Canvas canvas, int i, float f) {
        int i2;
        canvas.save();
        int M = nm.M(44.0f);
        pd2 pd2Var = this.a;
        canvas.translate(i, pd2Var.getMediaOffsetY() + M + pd2Var.Gb + f);
        pd2Var.R4.draw(canvas);
        canvas.restore();
        dc7 dc7Var = pd2Var.W5;
        if (dc7Var.D != 0 && dc7Var.k.media_unread) {
            Paint paint = yle.Q1;
            if (dc7Var.c4()) {
                i2 = yle.nc;
            } else {
                i2 = yle.le;
            }
            paint.setColor(yle.u0(i2, pd2Var.Dc));
            canvas.drawCircle(nm.M(6.0f) + i + pd2Var.T4, pd2Var.getMediaOffsetY() + nm.M(51.0f) + pd2Var.Gb, nm.M(3.0f), yle.Q1);
        }
    }

    public final void d(dc7 dc7Var, boolean z) {
        boolean z2;
        ub7 ub7Var;
        int M;
        xb7 xb7Var;
        pd2 pd2Var = this.a;
        bf9 bf9Var = pd2Var.R;
        boolean z3 = false;
        if (!pd2Var.A6 && dc7Var.k.fwd_from != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        pd2Var.aa = z2;
        if ((pd2Var.n6 && !dc7Var.c4() && (dc7Var.X1() < 0 || dc7Var.X1() == 2666000)) || (((dc7Var.C3() && dc7Var.N4()) || (dc7Var.M3() && dc7Var.k.fwd_from.from_id == null)) && ((ub7Var = pd2Var.O) == null || (ub7Var.l & 4) != 0))) {
            z3 = true;
        }
        pd2Var.Q9 = z3;
        int i = 52;
        if (nm.S1()) {
            int S0 = nm.S0();
            if (pd2Var.f7) {
                i = 71;
            } else if (!z) {
                i = pd2Var.getCompactAvatarColumnDp();
            }
            M = S0 - nm.M(i + 50);
            pd2Var.j7 = Math.min(nm.M(270.0f), M);
        } else {
            int parentWidth = pd2Var.getParentWidth();
            if (pd2Var.f7) {
                i = 71;
            } else if (!z) {
                i = pd2Var.getCompactAvatarColumnDp();
            }
            M = parentWidth - nm.M(i + 50);
            pd2Var.j7 = Math.min(nm.M(270.0f), M);
        }
        if (pd2Var.O != null) {
            pd2Var.j7 = M;
        }
        int x0 = pd2Var.x0(M, dc7Var);
        pd2Var.setMessageObjectInternal(dc7Var);
        pd2Var.y0 = nm.M(82.0f) + pd2Var.Gb;
        if (nm.M(76.0f) + x0 >= (pd2Var.j7 - pd2Var.ia) - nm.M(12.0f)) {
            pd2Var.y0 = nm.M(14.0f) + pd2Var.y0;
        }
        if (pd2Var.O != null && (xb7Var = pd2Var.N) != null && xb7Var.d.size() > 1) {
            if ((pd2Var.O.l & 4) == 0) {
                pd2Var.y0 -= nm.M(6.0f);
                pd2Var.a2 -= nm.M(6.0f);
            }
            if ((pd2Var.O.l & 8) == 0) {
                pd2Var.y0 -= nm.M(6.0f);
            }
        }
        if (pd2Var.L) {
            pd2Var.Gb -= nm.M(1.0f);
        }
        bf9Var.getClass();
        bf9Var.o(M - nm.M(24.0f), 3);
        if (!bf9Var.p) {
            bf9Var.n = nm.M(12.0f) + bf9Var.m;
            pd2Var.n3(dc7Var);
            int i2 = bf9Var.o;
            if (i2 > pd2Var.j7) {
                pd2Var.j7 = i2;
            }
            if (nm.M(24.0f) + bf9Var.r + pd2Var.ia > pd2Var.j7) {
                bf9Var.n = nm.M(12.0f) + bf9Var.n;
                bf9Var.k -= nm.M(12.0f);
            }
            if (!dc7Var.G0 && dc7Var.z != null) {
                bf9Var.k = nm.M(14.0f) + bf9Var.k;
            }
            pd2Var.y0 += bf9Var.n;
        }
    }

    public final void e(dc7 dc7Var, boolean z) {
        int min;
        float f;
        pd2 pd2Var = this.a;
        bf9 bf9Var = pd2Var.R;
        boolean z2 = true;
        pd2Var.aa = !pd2Var.A6;
        if ((!pd2Var.n6 || dc7Var.c4() || (dc7Var.X1() >= 0 && dc7Var.X1() != 2666000)) && ((!dc7Var.C3() || !dc7Var.N4()) && ((!dc7Var.M3() || dc7Var.k.fwd_from.from_id != null) && (!pd2Var.g7 || dc7Var.c4() || (!pd2Var.r6 && (!pd2Var.s6 || !pd2Var.e7)))))) {
            z2 = false;
        }
        pd2Var.Q9 = z2;
        int i = 52;
        if (nm.S1()) {
            int S0 = nm.S0();
            if (pd2Var.f7) {
                i = 71;
            } else if (!z) {
                i = pd2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(S0 - nm.M(i + 50), nm.M(270.0f));
            pd2Var.j7 = min;
        } else {
            int parentWidth = pd2Var.getParentWidth();
            if (pd2Var.f7) {
                i = 71;
            } else if (!z) {
                i = pd2Var.getCompactAvatarColumnDp();
            }
            min = Math.min(parentWidth - nm.M(i + 50), nm.M(270.0f));
            pd2Var.j7 = min;
        }
        pd2Var.x0(min, dc7Var);
        pd2Var.setMessageObjectInternal(dc7Var);
        int M = nm.M(70.0f);
        int i2 = pd2Var.Gb;
        pd2Var.y0 = M + i2;
        if (pd2Var.L) {
            pd2Var.Gb = i2 - nm.M(1.0f);
        }
        bf9Var.getClass();
        if (dc7Var.c4()) {
            f = 32.0f;
        } else {
            f = 24.0f;
        }
        bf9Var.o(min - nm.M(f), 3);
        if (!bf9Var.p) {
            bf9Var.n = bf9Var.m;
            if (TextUtils.isEmpty(dc7Var.z)) {
                bf9Var.n = nm.M(12.0f) + bf9Var.n;
            } else {
                bf9Var.n = nm.M(8.0f) + bf9Var.n;
            }
            int i3 = bf9Var.o;
            if (i3 > pd2Var.j7) {
                pd2Var.j7 = i3;
            }
            int M2 = nm.M(6.0f) + pd2Var.ia;
            if (dc7.o4(dc7Var.k) && !dc7Var.A4()) {
                M2 -= nm.M(3.0f);
            } else if (dc7Var.c4()) {
                M2 += nm.M(20.5f);
            }
            int extraTimeX = pd2Var.getExtraTimeX() + M2;
            if (!pd2Var.J2() && bf9Var.r + extraTimeX >= pd2Var.j7) {
                bf9Var.n = nm.M(12.0f) + bf9Var.n;
                bf9Var.k -= nm.M(12.0f);
            }
            pd2Var.y0 += bf9Var.n;
        }
    }
}

package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class yj8 extends Drawable implements qr3, j1a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public s67 I;
    public double J;
    public int K;
    public final k1a L;
    public float M;
    public float N;
    public gjb O;
    public qk2 P;
    public Drawable Q;
    public be4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final fn0 a;
    public final ImageReceiver b;
    public int b0;
    public final int c;
    public int c0;
    public final ViewGroup d;
    public String e;
    public final int e0;
    public String f;
    public int f0;
    public byte g0;
    public String h;
    public int h0;
    public qnb n;
    public qnb r;
    public qnb s;
    public qnb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = 255;

    public yj8(int i, ViewGroup viewGroup, wqb wqbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(hm.L(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, wqbVar);
        this.d = viewGroup;
        k1a k1aVar = new k1a(viewGroup);
        this.L = k1aVar;
        k1aVar.h = this;
        this.a = new fn0(180L, viewGroup, vo.a);
        this.e0 = sr3.q(i).k();
    }

    @Override
    public final void A(boolean z) {
        c();
    }

    @Override
    public final void N(String str) {
        c();
    }

    public final void a() {
        this.b.I();
        this.y.e();
    }

    public final void b(boolean z) {
        int i;
        int i2;
        qnb qnbVar = this.n;
        if (qnbVar != null) {
            if (z) {
                i2 = brb.wc;
            } else {
                i2 = brb.ue;
            }
            qnbVar.m(brb.w0(null, i2, false));
        }
        this.x.setColor(1711276032);
        qnb qnbVar2 = this.w;
        if (qnbVar2 != null) {
            qnbVar2.m(-1);
        }
        gjb gjbVar = this.O;
        if (gjbVar != null) {
            if (z) {
                i = brb.Gc;
            } else {
                i = brb.hf;
            }
            gjbVar.m = i;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(brb.cf, brb.df, brb.ef, brb.ff);
            return;
        }
        k1a k1aVar = this.L;
        if (z) {
            int w0 = brb.w0(null, brb.nc, false);
            int w02 = brb.w0(null, brb.oc, false);
            int i3 = brb.qc;
            k1aVar.f(w0, w02, brb.w0(null, i3, false), brb.w0(null, i3, false), brb.w0(null, brb.pc, false));
            radialProgress2.g(brb.Ec, brb.Fc, brb.Gb, brb.Hb);
            return;
        }
        radialProgress2.g(brb.Ze, brb.af, brb.ld, brb.md);
        int w03 = brb.w0(null, brb.le, false);
        int w04 = brb.w0(null, brb.me, false);
        int i4 = brb.oe;
        k1aVar.f(w03, w04, brb.w0(null, i4, false), brb.w0(null, i4, false), brb.w0(null, brb.ne, false));
    }

    public final void c() {
        be4 be4Var = this.R;
        if (be4Var != null) {
            be4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        float f;
        int width = getBounds().width();
        if (this.E) {
            f = 64.0f;
        } else {
            f = 72.0f;
        }
        int L = width - hm.L(f);
        if (this.a0 != L || z) {
            this.a0 = L;
            String str = this.e;
            if (str != null) {
                qnb qnbVar = this.n;
                if (qnbVar == null) {
                    qnbVar = new qnb(str, 15.0f, hm.o());
                    this.n = qnbVar;
                }
                qnbVar.p(TextUtils.ellipsize(this.e, qnbVar.a, L, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                qnb qnbVar2 = this.r;
                if (qnbVar2 == null) {
                    qnbVar2 = new qnb(str2, 14.0f, null);
                    this.r = qnbVar2;
                }
                qnbVar2.p(TextUtils.ellipsize(this.f, qnbVar2.a, L, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                qnb qnbVar3 = this.s;
                if (qnbVar3 == null) {
                    qnbVar3 = new qnb(str3, 12.0f, null);
                    this.s = qnbVar3;
                }
                qnbVar3.p(TextUtils.ellipsize(this.h, qnbVar3.a, L, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new qnb(hm.g0(this.K, true, false), 12.0f, null);
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        int L;
        int L2;
        int i;
        Drawable drawable;
        Rect bounds = getBounds();
        if (this.d0 != 0 && !bounds.isEmpty()) {
            int i2 = 0;
            d(false);
            boolean z = this.X;
            int i3 = 2;
            RadialProgress2 radialProgress2 = this.y;
            if (!z && !this.Y) {
                ImageReceiver imageReceiver = this.b;
                imageReceiver.setAlpha(this.d0 / 255.0f);
                imageReceiver.j0(bounds);
                imageReceiver.h(canvas, null);
                if (this.Z && (drawable = this.Q) != null) {
                    int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                    int intrinsicHeight = (int) (this.Q.getIntrinsicHeight() * 0.8f);
                    int z2 = (int) bq1.z(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                    int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - r53.k.getInterpolation(imageReceiver.i1)) * hm.L(16.0f)));
                    this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                    this.Q.setBounds(z2, interpolation, intrinsicWidth + z2, intrinsicHeight + interpolation);
                    this.Q.draw(canvas);
                }
                radialProgress2.p(bounds.centerX() - hm.L(22.0f), bounds.centerY() - hm.L(22.0f), hm.L(22.0f) + bounds.centerX(), hm.L(22.0f) + bounds.centerY());
                if (this.H && this.w != null) {
                    canvas.drawRoundRect(hm.L(6.0f) + bounds.left, hm.L(6.0f) + bounds.top, bounds.left + this.w.c + hm.L(18.0f), hm.L(23.0f) + bounds.top, hm.L(8.5f), hm.L(8.5f), this.x);
                    this.w.e(canvas, hm.L(12.0f) + bounds.left, hm.L(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z3 = this.E;
                if (z3) {
                    L = 0;
                } else {
                    L = hm.L(8.0f);
                }
                int i5 = i4 + L;
                int i6 = bounds.top;
                if (z3) {
                    L2 = 0;
                } else {
                    L2 = hm.L(3.0f);
                }
                int i7 = i6 + L2;
                if (!this.Y) {
                    i2 = hm.L(3.0f);
                }
                qnb qnbVar = this.n;
                if (qnbVar != null) {
                    qnbVar.e(canvas, hm.L(56.0f) + i5, hm.L(15.0f) + i7 + i2);
                }
                if (this.Y) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, hm.L(56.0f) + i5, hm.L(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, hm.L(56.0f) + i5, hm.L(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        k1a k1aVar = this.L;
                        k1aVar.t = f;
                        k1aVar.h(um8.B(56.0f, i5, bounds.right), hm.L(30.0f));
                        canvas.save();
                        float L3 = hm.L(45.0f) + i5;
                        this.M = L3;
                        float L4 = hm.L(21.0f) + i7 + i2;
                        this.N = L4;
                        canvas.translate(L3, L4);
                        k1aVar.b(canvas);
                        canvas.restore();
                    }
                }
                qnb qnbVar2 = this.s;
                if (qnbVar2 != null) {
                    float L5 = hm.L(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.Y) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    qnbVar2.e(canvas, L5, hm.L(i + 34) + i9);
                }
                int L6 = hm.L(2.0f) + i5;
                this.b0 = L6;
                int L7 = hm.L(5.0f) + i7;
                this.c0 = L7;
                radialProgress2.p(L6, L7, hm.L(44.0f) + hm.L(2.0f) + i5, hm.L(44.0f) + hm.L(5.0f) + i7);
            }
            if (!this.Z) {
                s67 s67Var = this.I;
                if (s67Var != null && s67Var.n4()) {
                    if (dp5.z().t(this.G) == null) {
                        radialProgress2.o(true, 1.0f);
                        if (this.Y) {
                            n(6, true);
                        } else {
                            m(6);
                        }
                    }
                } else {
                    be4 be4Var = this.R;
                    if (be4Var != null && be4Var.g) {
                        if (this.Y) {
                            n(3, true);
                        } else {
                            m(3);
                        }
                    } else if (this.Y) {
                        if (be4Var != null && be4Var.f) {
                            i3 = 4;
                        }
                        n(i3, true);
                    } else {
                        m(e());
                    }
                }
                if (this.Y) {
                    m(e());
                }
                radialProgress2.draw(canvas);
            }
        }
    }

    public final int e() {
        boolean z = this.Y;
        if (z && this.a.f) {
            return !MediaController.z().G();
        }
        if (!this.H && !z) {
            if (this.X) {
                be4 be4Var = this.R;
                if (be4Var != null && be4Var.f) {
                    return 5;
                }
                return 2;
            }
            return 4;
        }
        return 0;
    }

    public final int f(int i) {
        int i2;
        if (this.Y) {
            return hm.L(63.0f);
        }
        if (this.X) {
            return hm.L(56.0f);
        }
        int i3 = this.V;
        if (i3 == 0) {
            return hm.L(100.0f);
        }
        int round = Math.round((i / i3) * this.W);
        if (this.E) {
            i2 = (i << 2) / 5;
        } else {
            i2 = (i * 5) / 4;
        }
        return Math.min(round, i2);
    }

    @Override
    public final void g(float f) {
        if (j()) {
            MediaController.z().k0(MediaController.z().v0, f);
            p(true);
        }
    }

    @Override
    public final int getAlpha() {
        return this.d0;
    }

    @Override
    public final int getObserverTag() {
        return this.e0;
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void h(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.y.o(true, min);
        be4 be4Var = this.R;
        if (be4Var != null) {
            be4Var.a();
        }
        int i = 3;
        int i2 = (min > 1.0f ? 1 : (min == 1.0f ? 0 : -1));
        if (this.Y) {
            if (i2 >= 0) {
                i = 4;
            }
            n(i, true);
        } else {
            if (i2 >= 0) {
                i = e();
            }
            m(i);
        }
        this.d.invalidate();
    }

    @Override
    public final void i(float f) {
        if (j()) {
            s67 s67Var = MediaController.z().v0;
            s67Var.b0 = f;
            s67Var.i0 = (int) (s67Var.L0() * f);
            p(true);
        }
    }

    public final boolean j() {
        if (this.Y && MediaController.z().H(this.I) && MediaController.z().v0 != null && MediaController.z().v0.m0 == this.E) {
            return true;
        }
        return false;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.Y || this.g0 == 4) {
            return false;
        }
        if (i == 0) {
            int L = hm.L(36.0f);
            int L2 = hm.L(27.0f);
            int i2 = this.b0 + L2;
            if (f >= i2 && f <= i2 + L) {
                int i3 = this.c0 + L2;
                if (f2 >= i3 && f2 <= i3 + L) {
                    this.S = true;
                    return true;
                }
            }
        }
        boolean z = this.S;
        if (z) {
            if (i == 1) {
                be4 be4Var = this.R;
                if (be4Var != null) {
                    TLRPC.Document document = be4Var.b;
                    int i4 = be4Var.a;
                    if (be4Var.g) {
                        ad4.G(i4).f(document);
                        be4Var.a();
                    } else if (!be4Var.f) {
                        ad4.G(i4).X(document, be4Var.d, 2, 0);
                        be4Var.a();
                    }
                    c();
                }
                this.S = false;
                return true;
            } else if (i == 3) {
                this.S = false;
                return true;
            }
        }
        return z;
    }

    @Override
    public final void l(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.y.o(true, min);
        be4 be4Var = this.R;
        if (be4Var != null) {
            be4Var.a();
        }
        int i = 3;
        int i2 = (min > 1.0f ? 1 : (min == 1.0f ? 0 : -1));
        if (this.Y) {
            if (i2 >= 0) {
                i = 4;
            }
            n(i, true);
        } else {
            if (i2 >= 0) {
                i = e();
            }
            m(i);
        }
        this.d.invalidate();
    }

    public final void m(int i) {
        if (this.f0 != i) {
            this.f0 = i;
            this.y.setIcon(i, true, true);
        }
    }

    public final void n(int i, boolean z) {
        if (this.g0 != i) {
            this.g0 = i;
            this.y.k(i, true, z);
        }
    }

    public final void o(defpackage.s67 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, defpackage.s67 r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj8.o(s67, org.telegram.tgnet.TLRPC$MessageMedia, s67, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.Y && this.I != null) {
            s67 s67Var = MediaController.z().v0;
            boolean j = j();
            this.a.a(j, z);
            if (s67Var != null && j) {
                i = s67Var.i0;
                k1a k1aVar = this.L;
                if (!k1aVar.e) {
                    k1aVar.g(s67Var.b0);
                    k1aVar.q = s67Var.g0;
                }
                k1aVar.i(s67Var);
            } else {
                i = 0;
            }
            if (this.h0 != i) {
                this.h0 = i;
                this.h = hm.k0(i, (int) this.J);
                d(true);
                this.d.invalidate();
            }
        }
    }

    @Override
    public final void setAlpha(int i) {
        this.d0 = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

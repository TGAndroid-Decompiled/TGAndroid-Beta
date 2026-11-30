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
public final class xk8 extends Drawable implements wq3, i2a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public a77 I;
    public double J;
    public int K;
    public final j2a L;
    public float M;
    public float N;
    public dkb O;
    public sj2 P;
    public Drawable Q;
    public ae4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final fm0 a;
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
    public mob n;
    public mob r;
    public mob s;
    public mob w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = 255;

    public xk8(int i, ViewGroup viewGroup, trb trbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(hl.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, trbVar);
        this.d = viewGroup;
        j2a j2aVar = new j2a(viewGroup);
        this.L = j2aVar;
        j2aVar.h = this;
        this.a = new fm0(180L, viewGroup, un.a);
        this.e0 = yq3.q(i).k();
    }

    @Override
    public final void A(boolean z) {
        c();
    }

    @Override
    public final void M(String str) {
        c();
    }

    public final void a() {
        this.b.I();
        this.y.e();
    }

    public final void b(boolean z) {
        int i;
        int i2;
        mob mobVar = this.n;
        if (mobVar != null) {
            if (z) {
                i2 = xrb.wc;
            } else {
                i2 = xrb.ue;
            }
            mobVar.m(xrb.w0(null, i2, false));
        }
        this.x.setColor(1711276032);
        mob mobVar2 = this.w;
        if (mobVar2 != null) {
            mobVar2.m(-1);
        }
        dkb dkbVar = this.O;
        if (dkbVar != null) {
            if (z) {
                i = xrb.Gc;
            } else {
                i = xrb.hf;
            }
            dkbVar.m = i;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(xrb.cf, xrb.df, xrb.ef, xrb.ff);
            return;
        }
        j2a j2aVar = this.L;
        if (z) {
            int w0 = xrb.w0(null, xrb.nc, false);
            int w02 = xrb.w0(null, xrb.oc, false);
            int i3 = xrb.qc;
            j2aVar.f(w0, w02, xrb.w0(null, i3, false), xrb.w0(null, i3, false), xrb.w0(null, xrb.pc, false));
            radialProgress2.g(xrb.Ec, xrb.Fc, xrb.Gb, xrb.Hb);
            return;
        }
        radialProgress2.g(xrb.Ze, xrb.af, xrb.ld, xrb.md);
        int w03 = xrb.w0(null, xrb.le, false);
        int w04 = xrb.w0(null, xrb.me, false);
        int i4 = xrb.oe;
        j2aVar.f(w03, w04, xrb.w0(null, i4, false), xrb.w0(null, i4, false), xrb.w0(null, xrb.ne, false));
    }

    public final void c() {
        ae4 ae4Var = this.R;
        if (ae4Var != null) {
            ae4Var.a();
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
        int M = width - hl.M(f);
        if (this.a0 != M || z) {
            this.a0 = M;
            String str = this.e;
            if (str != null) {
                mob mobVar = this.n;
                if (mobVar == null) {
                    mobVar = new mob(str, 15.0f, hl.o());
                    this.n = mobVar;
                }
                mobVar.p(TextUtils.ellipsize(this.e, mobVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                mob mobVar2 = this.r;
                if (mobVar2 == null) {
                    mobVar2 = new mob(str2, 14.0f, null);
                    this.r = mobVar2;
                }
                mobVar2.p(TextUtils.ellipsize(this.f, mobVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                mob mobVar3 = this.s;
                if (mobVar3 == null) {
                    mobVar3 = new mob(str3, 12.0f, null);
                    this.s = mobVar3;
                }
                mobVar3.p(TextUtils.ellipsize(this.h, mobVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new mob(hl.h0(this.K, true, false), 12.0f, null);
            }
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        int M;
        int M2;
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
                    int z2 = (int) dp1.z(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                    int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - v43.k.getInterpolation(imageReceiver.i1)) * hl.M(16.0f)));
                    this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                    this.Q.setBounds(z2, interpolation, intrinsicWidth + z2, intrinsicHeight + interpolation);
                    this.Q.draw(canvas);
                }
                radialProgress2.p(bounds.centerX() - hl.M(22.0f), bounds.centerY() - hl.M(22.0f), hl.M(22.0f) + bounds.centerX(), hl.M(22.0f) + bounds.centerY());
                if (this.H && this.w != null) {
                    canvas.drawRoundRect(hl.M(6.0f) + bounds.left, hl.M(6.0f) + bounds.top, bounds.left + this.w.c + hl.M(18.0f), hl.M(23.0f) + bounds.top, hl.M(8.5f), hl.M(8.5f), this.x);
                    this.w.e(canvas, hl.M(12.0f) + bounds.left, hl.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z3 = this.E;
                if (z3) {
                    M = 0;
                } else {
                    M = hl.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z3) {
                    M2 = 0;
                } else {
                    M2 = hl.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.Y) {
                    i2 = hl.M(3.0f);
                }
                mob mobVar = this.n;
                if (mobVar != null) {
                    mobVar.e(canvas, hl.M(56.0f) + i5, hl.M(15.0f) + i7 + i2);
                }
                if (this.Y) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, hl.M(56.0f) + i5, hl.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, hl.M(56.0f) + i5, hl.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        j2a j2aVar = this.L;
                        j2aVar.t = f;
                        j2aVar.h(tn8.B(56.0f, i5, bounds.right), hl.M(30.0f));
                        canvas.save();
                        float M3 = hl.M(45.0f) + i5;
                        this.M = M3;
                        float M4 = hl.M(21.0f) + i7 + i2;
                        this.N = M4;
                        canvas.translate(M3, M4);
                        j2aVar.b(canvas);
                        canvas.restore();
                    }
                }
                mob mobVar2 = this.s;
                if (mobVar2 != null) {
                    float M5 = hl.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.Y) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    mobVar2.e(canvas, M5, hl.M(i + 34) + i9);
                }
                int M6 = hl.M(2.0f) + i5;
                this.b0 = M6;
                int M7 = hl.M(5.0f) + i7;
                this.c0 = M7;
                radialProgress2.p(M6, M7, hl.M(44.0f) + hl.M(2.0f) + i5, hl.M(44.0f) + hl.M(5.0f) + i7);
            }
            if (!this.Z) {
                a77 a77Var = this.I;
                if (a77Var != null && a77Var.n4()) {
                    if (lp5.z().t(this.G) == null) {
                        radialProgress2.o(true, 1.0f);
                        if (this.Y) {
                            n(6, true);
                        } else {
                            m(6);
                        }
                    }
                } else {
                    ae4 ae4Var = this.R;
                    if (ae4Var != null && ae4Var.g) {
                        if (this.Y) {
                            n(3, true);
                        } else {
                            m(3);
                        }
                    } else if (this.Y) {
                        if (ae4Var != null && ae4Var.f) {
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
                ae4 ae4Var = this.R;
                if (ae4Var != null && ae4Var.f) {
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
            return hl.M(63.0f);
        }
        if (this.X) {
            return hl.M(56.0f);
        }
        int i3 = this.V;
        if (i3 == 0) {
            return hl.M(100.0f);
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
        ae4 ae4Var = this.R;
        if (ae4Var != null) {
            ae4Var.a();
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
            a77 a77Var = MediaController.z().v0;
            a77Var.b0 = f;
            a77Var.i0 = (int) (a77Var.L0() * f);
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
            int M = hl.M(36.0f);
            int M2 = hl.M(27.0f);
            int i2 = this.b0 + M2;
            if (f >= i2 && f <= i2 + M) {
                int i3 = this.c0 + M2;
                if (f2 >= i3 && f2 <= i3 + M) {
                    this.S = true;
                    return true;
                }
            }
        }
        boolean z = this.S;
        if (z) {
            if (i == 1) {
                ae4 ae4Var = this.R;
                if (ae4Var != null) {
                    TLRPC.Document document = ae4Var.b;
                    int i4 = ae4Var.a;
                    if (ae4Var.g) {
                        zc4.H(i4).g(document);
                        ae4Var.a();
                    } else if (!ae4Var.f) {
                        zc4.H(i4).Y(document, ae4Var.d, 2, 0);
                        ae4Var.a();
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
        ae4 ae4Var = this.R;
        if (ae4Var != null) {
            ae4Var.a();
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

    public final void o(defpackage.a77 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, defpackage.a77 r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk8.o(a77, org.telegram.tgnet.TLRPC$MessageMedia, a77, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.Y && this.I != null) {
            a77 a77Var = MediaController.z().v0;
            boolean j = j();
            this.a.a(j, z);
            if (a77Var != null && j) {
                i = a77Var.i0;
                j2a j2aVar = this.L;
                if (!j2aVar.e) {
                    j2aVar.g(a77Var.b0);
                    j2aVar.q = a77Var.g0;
                }
                j2aVar.i(a77Var);
            } else {
                i = 0;
            }
            if (this.h0 != i) {
                this.h0 = i;
                this.h = hl.l0(i, (int) this.J);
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

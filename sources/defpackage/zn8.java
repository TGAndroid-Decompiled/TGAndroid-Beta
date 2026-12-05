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
public final class zn8 extends Drawable implements ms3, j5a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public e97 I;
    public double J;
    public int K;
    public final k5a L;
    public float M;
    public float N;
    public pnb O;
    public yk2 P;
    public Drawable Q;
    public bg4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final dn0 a;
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
    public asb n;
    public asb r;
    public asb s;
    public asb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = 255;

    public zn8(int i, ViewGroup viewGroup, hvb hvbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(pl.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, hvbVar);
        this.d = viewGroup;
        k5a k5aVar = new k5a(viewGroup);
        this.L = k5aVar;
        k5aVar.h = this;
        this.a = new dn0(180L, viewGroup, io.a);
        this.e0 = os3.q(i).k();
    }

    @Override
    public final void C(boolean z) {
        c();
    }

    @Override
    public final void O(String str) {
        c();
    }

    public final void a() {
        this.b.I();
        this.y.e();
    }

    public final void b(boolean z) {
        int i;
        int i2;
        asb asbVar = this.n;
        if (asbVar != null) {
            if (z) {
                i2 = lvb.wc;
            } else {
                i2 = lvb.ue;
            }
            asbVar.m(lvb.w0(null, i2, false));
        }
        this.x.setColor(1711276032);
        asb asbVar2 = this.w;
        if (asbVar2 != null) {
            asbVar2.m(-1);
        }
        pnb pnbVar = this.O;
        if (pnbVar != null) {
            if (z) {
                i = lvb.Gc;
            } else {
                i = lvb.hf;
            }
            pnbVar.m = i;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(lvb.cf, lvb.df, lvb.ef, lvb.ff);
            return;
        }
        k5a k5aVar = this.L;
        if (z) {
            int w0 = lvb.w0(null, lvb.nc, false);
            int w02 = lvb.w0(null, lvb.oc, false);
            int i3 = lvb.qc;
            k5aVar.f(w0, w02, lvb.w0(null, i3, false), lvb.w0(null, i3, false), lvb.w0(null, lvb.pc, false));
            radialProgress2.g(lvb.Ec, lvb.Fc, lvb.Gb, lvb.Hb);
            return;
        }
        radialProgress2.g(lvb.Ze, lvb.af, lvb.ld, lvb.md);
        int w03 = lvb.w0(null, lvb.le, false);
        int w04 = lvb.w0(null, lvb.me, false);
        int i4 = lvb.oe;
        k5aVar.f(w03, w04, lvb.w0(null, i4, false), lvb.w0(null, i4, false), lvb.w0(null, lvb.ne, false));
    }

    public final void c() {
        bg4 bg4Var = this.R;
        if (bg4Var != null) {
            bg4Var.a();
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
        int M = width - pl.M(f);
        if (this.a0 != M || z) {
            this.a0 = M;
            String str = this.e;
            if (str != null) {
                asb asbVar = this.n;
                if (asbVar == null) {
                    asbVar = new asb(str, 15.0f, pl.o());
                    this.n = asbVar;
                }
                asbVar.p(TextUtils.ellipsize(this.e, asbVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                asb asbVar2 = this.r;
                if (asbVar2 == null) {
                    asbVar2 = new asb(str2, 14.0f, null);
                    this.r = asbVar2;
                }
                asbVar2.p(TextUtils.ellipsize(this.f, asbVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                asb asbVar3 = this.s;
                if (asbVar3 == null) {
                    asbVar3 = new asb(str3, 12.0f, null);
                    this.s = asbVar3;
                }
                asbVar3.p(TextUtils.ellipsize(this.h, asbVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new asb(pl.h0(this.K, true, false), 12.0f, null);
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
                    int y = (int) cq1.y(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                    int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - j63.k.getInterpolation(imageReceiver.i1)) * pl.M(16.0f)));
                    this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                    this.Q.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
                    this.Q.draw(canvas);
                }
                radialProgress2.p(bounds.centerX() - pl.M(22.0f), bounds.centerY() - pl.M(22.0f), pl.M(22.0f) + bounds.centerX(), pl.M(22.0f) + bounds.centerY());
                if (this.H && this.w != null) {
                    canvas.drawRoundRect(pl.M(6.0f) + bounds.left, pl.M(6.0f) + bounds.top, bounds.left + this.w.c + pl.M(18.0f), pl.M(23.0f) + bounds.top, pl.M(8.5f), pl.M(8.5f), this.x);
                    this.w.e(canvas, pl.M(12.0f) + bounds.left, pl.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z2 = this.E;
                if (z2) {
                    M = 0;
                } else {
                    M = pl.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z2) {
                    M2 = 0;
                } else {
                    M2 = pl.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.Y) {
                    i2 = pl.M(3.0f);
                }
                asb asbVar = this.n;
                if (asbVar != null) {
                    asbVar.e(canvas, pl.M(56.0f) + i5, pl.M(15.0f) + i7 + i2);
                }
                if (this.Y) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, pl.M(56.0f) + i5, pl.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, pl.M(56.0f) + i5, pl.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        k5a k5aVar = this.L;
                        k5aVar.t = f;
                        k5aVar.h(xq8.B(56.0f, i5, bounds.right), pl.M(30.0f));
                        canvas.save();
                        float M3 = pl.M(45.0f) + i5;
                        this.M = M3;
                        float M4 = pl.M(21.0f) + i7 + i2;
                        this.N = M4;
                        canvas.translate(M3, M4);
                        k5aVar.b(canvas);
                        canvas.restore();
                    }
                }
                asb asbVar2 = this.s;
                if (asbVar2 != null) {
                    float M5 = pl.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.Y) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    asbVar2.e(canvas, M5, pl.M(i + 34) + i9);
                }
                int M6 = pl.M(2.0f) + i5;
                this.b0 = M6;
                int M7 = pl.M(5.0f) + i7;
                this.c0 = M7;
                radialProgress2.p(M6, M7, pl.M(44.0f) + pl.M(2.0f) + i5, pl.M(44.0f) + pl.M(5.0f) + i7);
            }
            if (!this.Z) {
                e97 e97Var = this.I;
                if (e97Var != null && e97Var.o4()) {
                    if (kr5.z().t(this.G) == null) {
                        radialProgress2.o(true, 1.0f);
                        if (this.Y) {
                            n(6, true);
                        } else {
                            l(6);
                        }
                    }
                } else {
                    bg4 bg4Var = this.R;
                    if (bg4Var != null && bg4Var.g) {
                        if (this.Y) {
                            n(3, true);
                        } else {
                            l(3);
                        }
                    } else if (this.Y) {
                        if (bg4Var != null && bg4Var.f) {
                            i3 = 4;
                        }
                        n(i3, true);
                    } else {
                        l(e());
                    }
                }
                if (this.Y) {
                    l(e());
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
                bg4 bg4Var = this.R;
                if (bg4Var != null && bg4Var.f) {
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
            return pl.M(63.0f);
        }
        if (this.X) {
            return pl.M(56.0f);
        }
        int i3 = this.V;
        if (i3 == 0) {
            return pl.M(100.0f);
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
    public final void h(float f) {
        if (j()) {
            e97 e97Var = MediaController.z().v0;
            e97Var.b0 = f;
            e97Var.i0 = (int) (e97Var.M0() * f);
            p(true);
        }
    }

    @Override
    public final void i(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.y.o(true, min);
        bg4 bg4Var = this.R;
        if (bg4Var != null) {
            bg4Var.a();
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
            l(i);
        }
        this.d.invalidate();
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
            int M = pl.M(36.0f);
            int M2 = pl.M(27.0f);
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
                bg4 bg4Var = this.R;
                if (bg4Var != null) {
                    TLRPC.Document document = bg4Var.b;
                    int i4 = bg4Var.a;
                    if (bg4Var.g) {
                        ze4.H(i4).g(document);
                        bg4Var.a();
                    } else if (!bg4Var.f) {
                        ze4.H(i4).Z(document, bg4Var.d, 2, 0);
                        bg4Var.a();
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

    public final void l(int i) {
        if (this.f0 != i) {
            this.f0 = i;
            this.y.setIcon(i, true, true);
        }
    }

    @Override
    public final void m(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.y.o(true, min);
        bg4 bg4Var = this.R;
        if (bg4Var != null) {
            bg4Var.a();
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
            l(i);
        }
        this.d.invalidate();
    }

    public final void n(int i, boolean z) {
        if (this.g0 != i) {
            this.g0 = i;
            this.y.k(i, true, z);
        }
    }

    public final void o(defpackage.e97 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, defpackage.e97 r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zn8.o(e97, org.telegram.tgnet.TLRPC$MessageMedia, e97, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.Y && this.I != null) {
            e97 e97Var = MediaController.z().v0;
            boolean j = j();
            this.a.a(j, z);
            if (e97Var != null && j) {
                i = e97Var.i0;
                k5a k5aVar = this.L;
                if (!k5aVar.e) {
                    k5aVar.g(e97Var.b0);
                    k5aVar.q = e97Var.g0;
                }
                k5aVar.i(e97Var);
            } else {
                i = 0;
            }
            if (this.h0 != i) {
                this.h0 = i;
                this.h = pl.l0(i, (int) this.J);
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

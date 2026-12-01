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
public final class yl8 extends Drawable implements qr3, h3a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public z77 I;
    public double J;
    public int K;
    public final i3a L;
    public float M;
    public float N;
    public flb O;
    public lk2 P;
    public Drawable Q;
    public ve4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final qm0 a;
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
    public ppb n;
    public ppb r;
    public ppb s;
    public ppb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = 255;

    public yl8(int i, ViewGroup viewGroup, vsb vsbVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.q0(gl.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, vsbVar);
        this.d = viewGroup;
        i3a i3aVar = new i3a(viewGroup);
        this.L = i3aVar;
        i3aVar.h = this;
        this.a = new qm0(180L, viewGroup, tn.a);
        this.e0 = sr3.q(i).k();
    }

    @Override
    public final void B(boolean z) {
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
        ppb ppbVar = this.n;
        if (ppbVar != null) {
            if (z) {
                i2 = zsb.wc;
            } else {
                i2 = zsb.ue;
            }
            ppbVar.m(zsb.w0(null, i2, false));
        }
        this.x.setColor(1711276032);
        ppb ppbVar2 = this.w;
        if (ppbVar2 != null) {
            ppbVar2.m(-1);
        }
        flb flbVar = this.O;
        if (flbVar != null) {
            if (z) {
                i = zsb.Gc;
            } else {
                i = zsb.hf;
            }
            flbVar.m = i;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.g(zsb.cf, zsb.df, zsb.ef, zsb.ff);
            return;
        }
        i3a i3aVar = this.L;
        if (z) {
            int w0 = zsb.w0(null, zsb.nc, false);
            int w02 = zsb.w0(null, zsb.oc, false);
            int i3 = zsb.qc;
            i3aVar.f(w0, w02, zsb.w0(null, i3, false), zsb.w0(null, i3, false), zsb.w0(null, zsb.pc, false));
            radialProgress2.g(zsb.Ec, zsb.Fc, zsb.Gb, zsb.Hb);
            return;
        }
        radialProgress2.g(zsb.Ze, zsb.af, zsb.ld, zsb.md);
        int w03 = zsb.w0(null, zsb.le, false);
        int w04 = zsb.w0(null, zsb.me, false);
        int i4 = zsb.oe;
        i3aVar.f(w03, w04, zsb.w0(null, i4, false), zsb.w0(null, i4, false), zsb.w0(null, zsb.ne, false));
    }

    public final void c() {
        ve4 ve4Var = this.R;
        if (ve4Var != null) {
            ve4Var.a();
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
        int M = width - gl.M(f);
        if (this.a0 != M || z) {
            this.a0 = M;
            String str = this.e;
            if (str != null) {
                ppb ppbVar = this.n;
                if (ppbVar == null) {
                    ppbVar = new ppb(str, 15.0f, gl.o());
                    this.n = ppbVar;
                }
                ppbVar.p(TextUtils.ellipsize(this.e, ppbVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                ppb ppbVar2 = this.r;
                if (ppbVar2 == null) {
                    ppbVar2 = new ppb(str2, 14.0f, null);
                    this.r = ppbVar2;
                }
                ppbVar2.p(TextUtils.ellipsize(this.f, ppbVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                ppb ppbVar3 = this.s;
                if (ppbVar3 == null) {
                    ppbVar3 = new ppb(str3, 12.0f, null);
                    this.s = ppbVar3;
                }
                ppbVar3.p(TextUtils.ellipsize(this.h, ppbVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new ppb(gl.h0(this.K, true, false), 12.0f, null);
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
                    int z2 = (int) pp1.z(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                    int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - q53.k.getInterpolation(imageReceiver.i1)) * gl.M(16.0f)));
                    this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                    this.Q.setBounds(z2, interpolation, intrinsicWidth + z2, intrinsicHeight + interpolation);
                    this.Q.draw(canvas);
                }
                radialProgress2.p(bounds.centerX() - gl.M(22.0f), bounds.centerY() - gl.M(22.0f), gl.M(22.0f) + bounds.centerX(), gl.M(22.0f) + bounds.centerY());
                if (this.H && this.w != null) {
                    canvas.drawRoundRect(gl.M(6.0f) + bounds.left, gl.M(6.0f) + bounds.top, bounds.left + this.w.c + gl.M(18.0f), gl.M(23.0f) + bounds.top, gl.M(8.5f), gl.M(8.5f), this.x);
                    this.w.e(canvas, gl.M(12.0f) + bounds.left, gl.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z3 = this.E;
                if (z3) {
                    M = 0;
                } else {
                    M = gl.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z3) {
                    M2 = 0;
                } else {
                    M2 = gl.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.Y) {
                    i2 = gl.M(3.0f);
                }
                ppb ppbVar = this.n;
                if (ppbVar != null) {
                    ppbVar.e(canvas, gl.M(56.0f) + i5, gl.M(15.0f) + i7 + i2);
                }
                if (this.Y) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, gl.M(56.0f) + i5, gl.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, gl.M(56.0f) + i5, gl.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        i3a i3aVar = this.L;
                        i3aVar.t = f;
                        i3aVar.h(vo8.B(56.0f, i5, bounds.right), gl.M(30.0f));
                        canvas.save();
                        float M3 = gl.M(45.0f) + i5;
                        this.M = M3;
                        float M4 = gl.M(21.0f) + i7 + i2;
                        this.N = M4;
                        canvas.translate(M3, M4);
                        i3aVar.b(canvas);
                        canvas.restore();
                    }
                }
                ppb ppbVar2 = this.s;
                if (ppbVar2 != null) {
                    float M5 = gl.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.Y) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    ppbVar2.e(canvas, M5, gl.M(i + 34) + i9);
                }
                int M6 = gl.M(2.0f) + i5;
                this.b0 = M6;
                int M7 = gl.M(5.0f) + i7;
                this.c0 = M7;
                radialProgress2.p(M6, M7, gl.M(44.0f) + gl.M(2.0f) + i5, gl.M(44.0f) + gl.M(5.0f) + i7);
            }
            if (!this.Z) {
                z77 z77Var = this.I;
                if (z77Var != null && z77Var.n4()) {
                    if (hq5.z().t(this.G) == null) {
                        radialProgress2.o(true, 1.0f);
                        if (this.Y) {
                            n(6, true);
                        } else {
                            m(6);
                        }
                    }
                } else {
                    ve4 ve4Var = this.R;
                    if (ve4Var != null && ve4Var.g) {
                        if (this.Y) {
                            n(3, true);
                        } else {
                            m(3);
                        }
                    } else if (this.Y) {
                        if (ve4Var != null && ve4Var.f) {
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
                ve4 ve4Var = this.R;
                if (ve4Var != null && ve4Var.f) {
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
            return gl.M(63.0f);
        }
        if (this.X) {
            return gl.M(56.0f);
        }
        int i3 = this.V;
        if (i3 == 0) {
            return gl.M(100.0f);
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
        ve4 ve4Var = this.R;
        if (ve4Var != null) {
            ve4Var.a();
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
            z77 z77Var = MediaController.z().v0;
            z77Var.b0 = f;
            z77Var.i0 = (int) (z77Var.L0() * f);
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
            int M = gl.M(36.0f);
            int M2 = gl.M(27.0f);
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
                ve4 ve4Var = this.R;
                if (ve4Var != null) {
                    TLRPC.Document document = ve4Var.b;
                    int i4 = ve4Var.a;
                    if (ve4Var.g) {
                        ud4.H(i4).g(document);
                        ve4Var.a();
                    } else if (!ve4Var.f) {
                        ud4.H(i4).Z(document, ve4Var.d, 2, 0);
                        ve4Var.a();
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
        ve4 ve4Var = this.R;
        if (ve4Var != null) {
            ve4Var.a();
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

    public final void o(defpackage.z77 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, java.lang.Object r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yl8.o(z77, org.telegram.tgnet.TLRPC$MessageMedia, java.lang.Object, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.Y && this.I != null) {
            z77 z77Var = MediaController.z().v0;
            boolean j = j();
            this.a.a(j, z);
            if (z77Var != null && j) {
                i = z77Var.i0;
                i3a i3aVar = this.L;
                if (!i3aVar.e) {
                    i3aVar.g(z77Var.b0);
                    i3aVar.q = z77Var.g0;
                }
                i3aVar.i(z77Var);
            } else {
                i = 0;
            }
            if (this.h0 != i) {
                this.h0 = i;
                this.h = gl.l0(i, (int) this.J);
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

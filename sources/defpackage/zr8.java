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
public final class zr8 extends Drawable implements mt3, m9a {
    public final boolean E;
    public String F;
    public String G;
    public boolean H;
    public fc7 I;
    public double J;
    public int K;
    public final n9a L;
    public float M;
    public float N;
    public tsb O;
    public tl2 P;
    public Drawable Q;
    public wg4 R;
    public boolean S;
    public boolean T;
    public TLRPC.MessageMedia U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final mn0 a;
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
    public dxb n;
    public dxb r;
    public dxb s;
    public dxb w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int a0 = 0;
    public int d0 = 255;

    public zr8(int i, ViewGroup viewGroup, k0c k0cVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.o0(bm.M(6.0f));
        this.c = i;
        this.E = z;
        this.y = new RadialProgress2(viewGroup, k0cVar);
        this.d = viewGroup;
        n9a n9aVar = new n9a(viewGroup);
        this.L = n9aVar;
        n9aVar.h = this;
        this.a = new mn0(180L, viewGroup, vo.a);
        this.e0 = ot3.q(i).k();
    }

    @Override
    public final void C(boolean z) {
        d();
    }

    @Override
    public final void N(String str) {
        d();
    }

    public final void a() {
        this.b.H();
        this.y.d();
    }

    public final void b(boolean z) {
        int i;
        int i2;
        dxb dxbVar = this.n;
        if (dxbVar != null) {
            if (z) {
                i2 = p0c.qc;
            } else {
                i2 = p0c.oe;
            }
            dxbVar.m(p0c.v0(null, i2, false));
        }
        this.x.setColor(1711276032);
        dxb dxbVar2 = this.w;
        if (dxbVar2 != null) {
            dxbVar2.m(-1);
        }
        tsb tsbVar = this.O;
        if (tsbVar != null) {
            if (z) {
                i = p0c.Ac;
            } else {
                i = p0c.bf;
            }
            tsbVar.l = i;
        }
        boolean z2 = this.Y;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.X) {
            radialProgress2.f(p0c.We, p0c.Xe, p0c.Ye, p0c.Ze);
            return;
        }
        n9a n9aVar = this.L;
        if (z) {
            int v0 = p0c.v0(null, p0c.hc, false);
            int v02 = p0c.v0(null, p0c.ic, false);
            int i3 = p0c.kc;
            n9aVar.f(v0, v02, p0c.v0(null, i3, false), p0c.v0(null, i3, false), p0c.v0(null, p0c.jc, false));
            radialProgress2.f(p0c.yc, p0c.zc, p0c.Ab, p0c.Bb);
            return;
        }
        radialProgress2.f(p0c.Te, p0c.Ue, p0c.fd, p0c.gd);
        int v03 = p0c.v0(null, p0c.fe, false);
        int v04 = p0c.v0(null, p0c.ge, false);
        int i4 = p0c.ie;
        n9aVar.f(v03, v04, p0c.v0(null, i4, false), p0c.v0(null, i4, false), p0c.v0(null, p0c.he, false));
    }

    @Override
    public final void c(float f) {
        if (j()) {
            MediaController.y().f0(MediaController.y().v0, f);
            p(true);
        }
    }

    public final void d() {
        wg4 wg4Var = this.R;
        if (wg4Var != null) {
            wg4Var.a();
        }
        this.d.invalidate();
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
            e(false);
            boolean z = this.X;
            int i3 = 2;
            RadialProgress2 radialProgress2 = this.y;
            if (!z && !this.Y) {
                ImageReceiver imageReceiver = this.b;
                imageReceiver.setAlpha(this.d0 / 255.0f);
                imageReceiver.h0(bounds);
                imageReceiver.g(canvas);
                if (this.Z && (drawable = this.Q) != null) {
                    int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                    int intrinsicHeight = (int) (this.Q.getIntrinsicHeight() * 0.8f);
                    int y = (int) xr1.y(imageReceiver.N0, intrinsicWidth, 2.0f, imageReceiver.L0);
                    int interpolation = (int) ((((imageReceiver.O0 / 2.0f) - intrinsicHeight) + imageReceiver.M0) - ((1.0f - a73.k.getInterpolation(imageReceiver.i1)) * bm.M(16.0f)));
                    this.Q.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.i1 * 5.0f) * 255.0f));
                    this.Q.setBounds(y, interpolation, intrinsicWidth + y, intrinsicHeight + interpolation);
                    this.Q.draw(canvas);
                }
                radialProgress2.o(bounds.centerX() - bm.M(22.0f), bounds.centerY() - bm.M(22.0f), bm.M(22.0f) + bounds.centerX(), bm.M(22.0f) + bounds.centerY());
                if (this.H && this.w != null) {
                    canvas.drawRoundRect(bm.M(6.0f) + bounds.left, bm.M(6.0f) + bounds.top, bounds.left + this.w.c + bm.M(18.0f), bm.M(23.0f) + bounds.top, bm.M(8.5f), bm.M(8.5f), this.x);
                    this.w.e(canvas, bm.M(12.0f) + bounds.left, bm.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z2 = this.E;
                if (z2) {
                    M = 0;
                } else {
                    M = bm.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z2) {
                    M2 = 0;
                } else {
                    M2 = bm.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.Y) {
                    i2 = bm.M(3.0f);
                }
                dxb dxbVar = this.n;
                if (dxbVar != null) {
                    dxbVar.e(canvas, bm.M(56.0f) + i5, bm.M(15.0f) + i7 + i2);
                }
                if (this.Y) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, bm.M(56.0f) + i5, bm.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, bm.M(56.0f) + i5, bm.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        n9a n9aVar = this.L;
                        n9aVar.t = f;
                        n9aVar.h(vu8.C(56.0f, i5, bounds.right), bm.M(30.0f));
                        canvas.save();
                        float M3 = bm.M(45.0f) + i5;
                        this.M = M3;
                        float M4 = bm.M(21.0f) + i7 + i2;
                        this.N = M4;
                        canvas.translate(M3, M4);
                        n9aVar.b(canvas);
                        canvas.restore();
                    }
                }
                dxb dxbVar2 = this.s;
                if (dxbVar2 != null) {
                    float M5 = bm.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.Y) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    dxbVar2.e(canvas, M5, bm.M(i + 34) + i9);
                }
                int M6 = bm.M(2.0f) + i5;
                this.b0 = M6;
                int M7 = bm.M(5.0f) + i7;
                this.c0 = M7;
                radialProgress2.o(M6, M7, bm.M(44.0f) + bm.M(2.0f) + i5, bm.M(44.0f) + bm.M(5.0f) + i7);
            }
            if (!this.Z) {
                fc7 fc7Var = this.I;
                if (fc7Var != null && fc7Var.x4()) {
                    if (fu5.z().t(this.G) == null) {
                        radialProgress2.n(true, 1.0f);
                        if (this.Y) {
                            n(6, true);
                        } else {
                            l(6);
                        }
                    }
                } else {
                    wg4 wg4Var = this.R;
                    if (wg4Var != null && wg4Var.g) {
                        if (this.Y) {
                            n(3, true);
                        } else {
                            l(3);
                        }
                    } else if (this.Y) {
                        if (wg4Var != null && wg4Var.f) {
                            i3 = 4;
                        }
                        n(i3, true);
                    } else {
                        l(f());
                    }
                }
                if (this.Y) {
                    l(f());
                }
                radialProgress2.draw(canvas);
            }
        }
    }

    public final void e(boolean z) {
        float f;
        int width = getBounds().width();
        if (this.E) {
            f = 64.0f;
        } else {
            f = 72.0f;
        }
        int M = width - bm.M(f);
        if (this.a0 != M || z) {
            this.a0 = M;
            String str = this.e;
            if (str != null) {
                dxb dxbVar = this.n;
                if (dxbVar == null) {
                    dxbVar = new dxb(str, 15.0f, bm.o());
                    this.n = dxbVar;
                }
                dxbVar.p(TextUtils.ellipsize(this.e, dxbVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                dxb dxbVar2 = this.r;
                if (dxbVar2 == null) {
                    dxbVar2 = new dxb(str2, 14.0f, null);
                    this.r = dxbVar2;
                }
                dxbVar2.p(TextUtils.ellipsize(this.f, dxbVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                dxb dxbVar3 = this.s;
                if (dxbVar3 == null) {
                    dxbVar3 = new dxb(str3, 12.0f, null);
                    this.s = dxbVar3;
                }
                dxbVar3.p(TextUtils.ellipsize(this.h, dxbVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.H && this.w == null) {
                this.w = new dxb(bm.h0(this.K, true, false), 12.0f, null);
            }
        }
    }

    public final int f() {
        boolean z = this.Y;
        if (z && this.a.f) {
            return !MediaController.y().G();
        }
        if (!this.H && !z) {
            if (this.X) {
                wg4 wg4Var = this.R;
                if (wg4Var != null && wg4Var.f) {
                    return 5;
                }
                return 2;
            }
            return 4;
        }
        return 0;
    }

    @Override
    public final void g(float f) {
        if (j()) {
            fc7 fc7Var = MediaController.y().v0;
            fc7Var.b0 = f;
            fc7Var.i0 = (int) (fc7Var.P0() * f);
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
        this.y.n(true, min);
        wg4 wg4Var = this.R;
        if (wg4Var != null) {
            wg4Var.a();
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
                i = f();
            }
            l(i);
        }
        this.d.invalidate();
    }

    public final int i(int i) {
        int i2;
        if (this.Y) {
            return bm.M(63.0f);
        }
        if (this.X) {
            return bm.M(56.0f);
        }
        int i3 = this.V;
        if (i3 == 0) {
            return bm.M(100.0f);
        }
        int round = Math.round((i / i3) * this.W);
        if (this.E) {
            i2 = (i << 2) / 5;
        } else {
            i2 = (i * 5) / 4;
        }
        return Math.min(round, i2);
    }

    public final boolean j() {
        if (this.Y && MediaController.y().H(this.I) && MediaController.y().v0 != null && MediaController.y().v0.m0 == this.E) {
            return true;
        }
        return false;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.Y || this.g0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = bm.M(36.0f);
            int M2 = bm.M(27.0f);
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
                wg4 wg4Var = this.R;
                if (wg4Var != null) {
                    TLRPC.Document document = wg4Var.b;
                    int i4 = wg4Var.a;
                    if (wg4Var.g) {
                        uf4.I(i4).g(document);
                        wg4Var.a();
                    } else if (!wg4Var.f) {
                        uf4.I(i4).a0(document, wg4Var.d, 2, 0);
                        wg4Var.a();
                    }
                    d();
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
        this.y.n(true, min);
        wg4 wg4Var = this.R;
        if (wg4Var != null) {
            wg4Var.a();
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
                i = f();
            }
            l(i);
        }
        this.d.invalidate();
    }

    public final void n(int i, boolean z) {
        if (this.g0 != i) {
            this.g0 = i;
            this.y.j(i, true, z);
        }
    }

    public final void o(defpackage.fc7 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, java.lang.Object r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zr8.o(fc7, org.telegram.tgnet.TLRPC$MessageMedia, java.lang.Object, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.Y && this.I != null) {
            fc7 fc7Var = MediaController.y().v0;
            boolean j = j();
            this.a.a(j, z);
            if (fc7Var != null && j) {
                i = fc7Var.i0;
                n9a n9aVar = this.L;
                if (!n9aVar.e) {
                    n9aVar.g(fc7Var.b0);
                    n9aVar.q = fc7Var.g0;
                }
                n9aVar.i(fc7Var);
            } else {
                i = 0;
            }
            if (this.h0 != i) {
                this.h0 = i;
                this.h = bm.l0(i, (int) this.J);
                e(true);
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

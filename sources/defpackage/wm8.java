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
public final class wm8 extends Drawable implements js3, q2a {
    public final boolean H;
    public String I;
    public String J;
    public boolean K;
    public z77 L;
    public double M;
    public int N;
    public final r2a O;
    public float P;
    public float Q;
    public ijb R;
    public qj2 S;
    public Drawable T;
    public pf4 U;
    public boolean V;
    public boolean W;
    public mfc X;
    public int Y;
    public int Z;
    public final zn0 a;
    public boolean a0;
    public final ImageReceiver b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public final ViewGroup d;
    public String e;
    public int e0;
    public String f;
    public int f0;
    public String h;
    public final int h0;
    public int i0;
    public byte j0;
    public int k0;
    public ore n;
    public ore r;
    public ore s;
    public ore w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int d0 = 0;
    public int g0 = 255;

    public wm8(int i, ViewGroup viewGroup, wue wueVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.o0(pm.M(6.0f));
        this.c = i;
        this.H = z;
        this.y = new RadialProgress2(viewGroup, wueVar);
        this.d = viewGroup;
        r2a r2aVar = new r2a(viewGroup);
        this.O = r2aVar;
        r2aVar.h = this;
        this.a = new zn0(180L, viewGroup, jp.a);
        this.h0 = ls3.q(i).k();
    }

    @Override
    public final void G(boolean z) {
        c();
    }

    @Override
    public final void S(String str) {
        c();
    }

    public final void a() {
        this.b.H();
        this.y.d();
    }

    public final void b(boolean z) {
        int i;
        int i2;
        ore oreVar = this.n;
        if (oreVar != null) {
            if (z) {
                i2 = ave.qc;
            } else {
                i2 = ave.oe;
            }
            oreVar.m(ave.v0(null, i2, false));
        }
        this.x.setColor(1711276032);
        ore oreVar2 = this.w;
        if (oreVar2 != null) {
            oreVar2.m(-1);
        }
        ijb ijbVar = this.R;
        if (ijbVar != null) {
            if (z) {
                i = ave.Ac;
            } else {
                i = ave.bf;
            }
            ijbVar.l = i;
        }
        boolean z2 = this.b0;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.a0) {
            radialProgress2.f(ave.We, ave.Xe, ave.Ye, ave.Ze);
            return;
        }
        r2a r2aVar = this.O;
        if (z) {
            int v0 = ave.v0(null, ave.hc, false);
            int v02 = ave.v0(null, ave.ic, false);
            int i3 = ave.kc;
            r2aVar.f(v0, v02, ave.v0(null, i3, false), ave.v0(null, i3, false), ave.v0(null, ave.jc, false));
            radialProgress2.f(ave.yc, ave.zc, ave.Ab, ave.Bb);
            return;
        }
        radialProgress2.f(ave.Te, ave.Ue, ave.fd, ave.gd);
        int v03 = ave.v0(null, ave.fe, false);
        int v04 = ave.v0(null, ave.ge, false);
        int i4 = ave.ie;
        r2aVar.f(v03, v04, ave.v0(null, i4, false), ave.v0(null, i4, false), ave.v0(null, ave.he, false));
    }

    public final void c() {
        pf4 pf4Var = this.U;
        if (pf4Var != null) {
            pf4Var.a();
        }
        this.d.invalidate();
    }

    public final void d(boolean z) {
        float f;
        int width = getBounds().width();
        if (this.H) {
            f = 64.0f;
        } else {
            f = 72.0f;
        }
        int M = width - pm.M(f);
        if (this.d0 != M || z) {
            this.d0 = M;
            String str = this.e;
            if (str != null) {
                ore oreVar = this.n;
                if (oreVar == null) {
                    oreVar = new ore(str, 15.0f, pm.o());
                    this.n = oreVar;
                }
                oreVar.p(TextUtils.ellipsize(this.e, oreVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                ore oreVar2 = this.r;
                if (oreVar2 == null) {
                    oreVar2 = new ore(str2, 14.0f, null);
                    this.r = oreVar2;
                }
                oreVar2.p(TextUtils.ellipsize(this.f, oreVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                ore oreVar3 = this.s;
                if (oreVar3 == null) {
                    oreVar3 = new ore(str3, 12.0f, null);
                    this.s = oreVar3;
                }
                oreVar3.p(TextUtils.ellipsize(this.h, oreVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.K && this.w == null) {
                this.w = new ore(pm.h0(this.N, true, false), 12.0f, null);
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
        if (this.g0 != 0 && !bounds.isEmpty()) {
            int i2 = 0;
            d(false);
            boolean z = this.a0;
            int i3 = 2;
            RadialProgress2 radialProgress2 = this.y;
            if (!z && !this.b0) {
                ImageReceiver imageReceiver = this.b;
                imageReceiver.setAlpha(this.g0 / 255.0f);
                imageReceiver.h0(bounds);
                imageReceiver.g(canvas);
                if (this.c0 && (drawable = this.T) != null) {
                    int intrinsicWidth = (int) (drawable.getIntrinsicWidth() * 0.8f);
                    int intrinsicHeight = (int) (this.T.getIntrinsicHeight() * 0.8f);
                    int x = (int) vp1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                    int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - t43.k.getInterpolation(imageReceiver.l1)) * pm.M(16.0f)));
                    this.T.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.l1 * 5.0f) * 255.0f));
                    this.T.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
                    this.T.draw(canvas);
                }
                radialProgress2.o(bounds.centerX() - pm.M(22.0f), bounds.centerY() - pm.M(22.0f), pm.M(22.0f) + bounds.centerX(), pm.M(22.0f) + bounds.centerY());
                if (this.K && this.w != null) {
                    canvas.drawRoundRect(pm.M(6.0f) + bounds.left, pm.M(6.0f) + bounds.top, bounds.left + this.w.c + pm.M(18.0f), pm.M(23.0f) + bounds.top, pm.M(8.5f), pm.M(8.5f), this.x);
                    this.w.e(canvas, pm.M(12.0f) + bounds.left, pm.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z2 = this.H;
                if (z2) {
                    M = 0;
                } else {
                    M = pm.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z2) {
                    M2 = 0;
                } else {
                    M2 = pm.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.b0) {
                    i2 = pm.M(3.0f);
                }
                ore oreVar = this.n;
                if (oreVar != null) {
                    oreVar.e(canvas, pm.M(56.0f) + i5, pm.M(15.0f) + i7 + i2);
                }
                if (this.b0) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, pm.M(56.0f) + i5, pm.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, pm.M(56.0f) + i5, pm.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        r2a r2aVar = this.O;
                        r2aVar.t = f;
                        r2aVar.h(qp8.C(56.0f, i5, bounds.right), pm.M(30.0f));
                        canvas.save();
                        float M3 = pm.M(45.0f) + i5;
                        this.P = M3;
                        float M4 = pm.M(21.0f) + i7 + i2;
                        this.Q = M4;
                        canvas.translate(M3, M4);
                        r2aVar.b(canvas);
                        canvas.restore();
                    }
                }
                ore oreVar2 = this.s;
                if (oreVar2 != null) {
                    float M5 = pm.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.b0) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    oreVar2.e(canvas, M5, pm.M(i + 34) + i9);
                }
                int M6 = pm.M(2.0f) + i5;
                this.e0 = M6;
                int M7 = pm.M(5.0f) + i7;
                this.f0 = M7;
                radialProgress2.o(M6, M7, pm.M(44.0f) + pm.M(2.0f) + i5, pm.M(44.0f) + pm.M(5.0f) + i7);
            }
            if (!this.c0) {
                z77 z77Var = this.L;
                if (z77Var != null && z77Var.B4()) {
                    if (sq5.z().t(this.J) == null) {
                        radialProgress2.n(true, 1.0f);
                        if (this.b0) {
                            n(6, true);
                        } else {
                            l(6);
                        }
                    }
                } else {
                    pf4 pf4Var = this.U;
                    if (pf4Var != null && pf4Var.g) {
                        if (this.b0) {
                            n(3, true);
                        } else {
                            l(3);
                        }
                    } else if (this.b0) {
                        if (pf4Var != null && pf4Var.f) {
                            i3 = 4;
                        }
                        n(i3, true);
                    } else {
                        l(e());
                    }
                }
                if (this.b0) {
                    l(e());
                }
                radialProgress2.draw(canvas);
            }
        }
    }

    public final int e() {
        boolean z = this.b0;
        if (z && this.a.f) {
            return !MediaController.x().G();
        }
        if (!this.K && !z) {
            if (this.a0) {
                pf4 pf4Var = this.U;
                if (pf4Var != null && pf4Var.f) {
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
        if (this.b0) {
            return pm.M(63.0f);
        }
        if (this.a0) {
            return pm.M(56.0f);
        }
        int i3 = this.Y;
        if (i3 == 0) {
            return pm.M(100.0f);
        }
        int round = Math.round((i / i3) * this.Z);
        if (this.H) {
            i2 = (i << 2) / 5;
        } else {
            i2 = (i * 5) / 4;
        }
        return Math.min(round, i2);
    }

    @Override
    public final void g(float f) {
        if (j()) {
            MediaController.x().f0(MediaController.x().y0, f);
            p(true);
        }
    }

    @Override
    public final int getAlpha() {
        return this.g0;
    }

    @Override
    public final int getObserverTag() {
        return this.h0;
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void h(float f) {
        if (j()) {
            z77 z77Var = MediaController.x().y0;
            z77Var.b0 = f;
            z77Var.i0 = (int) (z77Var.P0() * f);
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
        this.y.n(true, min);
        pf4 pf4Var = this.U;
        if (pf4Var != null) {
            pf4Var.a();
        }
        int i = 3;
        int i2 = (min > 1.0f ? 1 : (min == 1.0f ? 0 : -1));
        if (this.b0) {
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
        if (this.b0 && MediaController.x().H(this.L) && MediaController.x().y0 != null && MediaController.x().y0.m0 == this.H) {
            return true;
        }
        return false;
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.b0 || this.j0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = pm.M(36.0f);
            int M2 = pm.M(27.0f);
            int i2 = this.e0 + M2;
            if (f >= i2 && f <= i2 + M) {
                int i3 = this.f0 + M2;
                if (f2 >= i3 && f2 <= i3 + M) {
                    this.V = true;
                    return true;
                }
            }
        }
        boolean z = this.V;
        if (z) {
            if (i == 1) {
                pf4 pf4Var = this.U;
                if (pf4Var != null) {
                    TLRPC.Document document = pf4Var.b;
                    int i4 = pf4Var.a;
                    if (pf4Var.g) {
                        le4.I(i4).g(document);
                        pf4Var.a();
                    } else if (!pf4Var.f) {
                        le4.I(i4).a0(document, pf4Var.d, 2, 0);
                        pf4Var.a();
                    }
                    c();
                }
                this.V = false;
                return true;
            } else if (i == 3) {
                this.V = false;
                return true;
            }
        }
        return z;
    }

    public final void l(int i) {
        if (this.i0 != i) {
            this.i0 = i;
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
        pf4 pf4Var = this.U;
        if (pf4Var != null) {
            pf4Var.a();
        }
        int i = 3;
        int i2 = (min > 1.0f ? 1 : (min == 1.0f ? 0 : -1));
        if (this.b0) {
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
        if (this.j0 != i) {
            this.j0 = i;
            this.y.j(i, true, z);
        }
    }

    public final void o(defpackage.z77 r26, defpackage.mfc r27, java.lang.Object r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm8.o(z77, mfc, java.lang.Object, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.b0 && this.L != null) {
            z77 z77Var = MediaController.x().y0;
            boolean j = j();
            this.a.a(j, z);
            if (z77Var != null && j) {
                i = z77Var.i0;
                r2a r2aVar = this.O;
                if (!r2aVar.e) {
                    r2aVar.g(z77Var.b0);
                    r2aVar.q = z77Var.g0;
                }
                r2aVar.i(z77Var);
            } else {
                i = 0;
            }
            if (this.k0 != i) {
                this.k0 = i;
                this.h = pm.l0(i, (int) this.M);
                d(true);
                this.d.invalidate();
            }
        }
    }

    @Override
    public final void setAlpha(int i) {
        this.g0 = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

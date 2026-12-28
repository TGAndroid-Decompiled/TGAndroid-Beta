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
public final class yp8 extends Drawable implements yt3, w6a {
    public final boolean H;
    public String I;
    public String J;
    public boolean K;
    public xa7 L;
    public double M;
    public int N;
    public final x6a O;
    public float P;
    public float Q;
    public lob R;
    public cl2 S;
    public Drawable T;
    public sh4 U;
    public boolean V;
    public boolean W;
    public TLRPC.MessageMedia X;
    public int Y;
    public int Z;
    public final fo0 a;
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
    public qfe n;
    public qfe r;
    public qfe s;
    public qfe w;
    public final RadialProgress2 y;
    public final Paint x = new Paint(1);
    public int d0 = 0;
    public int g0 = 255;

    public yp8(int i, ViewGroup viewGroup, wie wieVar, boolean z) {
        ImageReceiver imageReceiver = new ImageReceiver(viewGroup);
        this.b = imageReceiver;
        imageReceiver.o0(nm.M(6.0f));
        this.c = i;
        this.H = z;
        this.y = new RadialProgress2(viewGroup, wieVar);
        this.d = viewGroup;
        x6a x6aVar = new x6a(viewGroup);
        this.O = x6aVar;
        x6aVar.h = this;
        this.a = new fo0(180L, viewGroup, hp.a);
        this.h0 = au3.q(i).k();
    }

    @Override
    public final void H(boolean z) {
        c();
    }

    @Override
    public final void T(String str) {
        c();
    }

    public final void a() {
        this.b.H();
        this.y.d();
    }

    public final void b(boolean z) {
        int i;
        int i2;
        qfe qfeVar = this.n;
        if (qfeVar != null) {
            if (z) {
                i2 = aje.qc;
            } else {
                i2 = aje.oe;
            }
            qfeVar.m(aje.v0(null, i2, false));
        }
        this.x.setColor(1711276032);
        qfe qfeVar2 = this.w;
        if (qfeVar2 != null) {
            qfeVar2.m(-1);
        }
        lob lobVar = this.R;
        if (lobVar != null) {
            if (z) {
                i = aje.Ac;
            } else {
                i = aje.bf;
            }
            lobVar.l = i;
        }
        boolean z2 = this.b0;
        RadialProgress2 radialProgress2 = this.y;
        if (!z2 && !this.a0) {
            radialProgress2.f(aje.We, aje.Xe, aje.Ye, aje.Ze);
            return;
        }
        x6a x6aVar = this.O;
        if (z) {
            int v0 = aje.v0(null, aje.hc, false);
            int v02 = aje.v0(null, aje.ic, false);
            int i3 = aje.kc;
            x6aVar.f(v0, v02, aje.v0(null, i3, false), aje.v0(null, i3, false), aje.v0(null, aje.jc, false));
            radialProgress2.f(aje.yc, aje.zc, aje.Ab, aje.Bb);
            return;
        }
        radialProgress2.f(aje.Te, aje.Ue, aje.fd, aje.gd);
        int v03 = aje.v0(null, aje.fe, false);
        int v04 = aje.v0(null, aje.ge, false);
        int i4 = aje.ie;
        x6aVar.f(v03, v04, aje.v0(null, i4, false), aje.v0(null, i4, false), aje.v0(null, aje.he, false));
    }

    public final void c() {
        sh4 sh4Var = this.U;
        if (sh4Var != null) {
            sh4Var.a();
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
        int M = width - nm.M(f);
        if (this.d0 != M || z) {
            this.d0 = M;
            String str = this.e;
            if (str != null) {
                qfe qfeVar = this.n;
                if (qfeVar == null) {
                    qfeVar = new qfe(str, 15.0f, nm.o());
                    this.n = qfeVar;
                }
                qfeVar.p(TextUtils.ellipsize(this.e, qfeVar.a, M, TextUtils.TruncateAt.MIDDLE));
            }
            String str2 = this.f;
            if (str2 != null) {
                qfe qfeVar2 = this.r;
                if (qfeVar2 == null) {
                    qfeVar2 = new qfe(str2, 14.0f, null);
                    this.r = qfeVar2;
                }
                qfeVar2.p(TextUtils.ellipsize(this.f, qfeVar2.a, M, TextUtils.TruncateAt.END));
            }
            String str3 = this.h;
            if (str3 != null) {
                qfe qfeVar3 = this.s;
                if (qfeVar3 == null) {
                    qfeVar3 = new qfe(str3, 12.0f, null);
                    this.s = qfeVar3;
                }
                qfeVar3.p(TextUtils.ellipsize(this.h, qfeVar3.a, M, TextUtils.TruncateAt.END));
            }
            if (this.K && this.w == null) {
                this.w = new qfe(nm.h0(this.N, true, false), 12.0f, null);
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
                    int x = (int) mq1.x(imageReceiver.Q0, intrinsicWidth, 2.0f, imageReceiver.O0);
                    int interpolation = (int) ((((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0) - ((1.0f - h63.k.getInterpolation(imageReceiver.l1)) * nm.M(16.0f)));
                    this.T.setAlpha((int) (imageReceiver.getAlpha() * Math.min(1.0f, imageReceiver.l1 * 5.0f) * 255.0f));
                    this.T.setBounds(x, interpolation, intrinsicWidth + x, intrinsicHeight + interpolation);
                    this.T.draw(canvas);
                }
                radialProgress2.o(bounds.centerX() - nm.M(22.0f), bounds.centerY() - nm.M(22.0f), nm.M(22.0f) + bounds.centerX(), nm.M(22.0f) + bounds.centerY());
                if (this.K && this.w != null) {
                    canvas.drawRoundRect(nm.M(6.0f) + bounds.left, nm.M(6.0f) + bounds.top, bounds.left + this.w.c + nm.M(18.0f), nm.M(23.0f) + bounds.top, nm.M(8.5f), nm.M(8.5f), this.x);
                    this.w.e(canvas, nm.M(12.0f) + bounds.left, nm.M(15.0f) + bounds.top);
                }
            } else {
                int i4 = bounds.left;
                boolean z2 = this.H;
                if (z2) {
                    M = 0;
                } else {
                    M = nm.M(8.0f);
                }
                int i5 = i4 + M;
                int i6 = bounds.top;
                if (z2) {
                    M2 = 0;
                } else {
                    M2 = nm.M(3.0f);
                }
                int i7 = i6 + M2;
                if (!this.b0) {
                    i2 = nm.M(3.0f);
                }
                qfe qfeVar = this.n;
                if (qfeVar != null) {
                    qfeVar.e(canvas, nm.M(56.0f) + i5, nm.M(15.0f) + i7 + i2);
                }
                if (this.b0) {
                    float f = this.a.e;
                    if (this.r != null && f < 1.0f) {
                        canvas.save();
                        float f2 = 1.0f - f;
                        int i8 = i7 + i2;
                        canvas.scale(f2, f2, nm.M(56.0f) + i5, nm.M(35.0f) + i8);
                        this.r.a.setAlpha((int) (f2 * 255.0f));
                        this.r.e(canvas, nm.M(56.0f) + i5, nm.M(35.0f) + i8);
                        canvas.restore();
                    }
                    if (f > 0.0f) {
                        x6a x6aVar = this.O;
                        x6aVar.t = f;
                        x6aVar.h(vs8.C(56.0f, i5, bounds.right), nm.M(30.0f));
                        canvas.save();
                        float M3 = nm.M(45.0f) + i5;
                        this.P = M3;
                        float M4 = nm.M(21.0f) + i7 + i2;
                        this.Q = M4;
                        canvas.translate(M3, M4);
                        x6aVar.b(canvas);
                        canvas.restore();
                    }
                }
                qfe qfeVar2 = this.s;
                if (qfeVar2 != null) {
                    float M5 = nm.M(56.0f) + i5;
                    int i9 = i2 + i7;
                    if (this.b0) {
                        i = 20;
                    } else {
                        i = 2;
                    }
                    qfeVar2.e(canvas, M5, nm.M(i + 34) + i9);
                }
                int M6 = nm.M(2.0f) + i5;
                this.e0 = M6;
                int M7 = nm.M(5.0f) + i7;
                this.f0 = M7;
                radialProgress2.o(M6, M7, nm.M(44.0f) + nm.M(2.0f) + i5, nm.M(44.0f) + nm.M(5.0f) + i7);
            }
            if (!this.c0) {
                xa7 xa7Var = this.L;
                if (xa7Var != null && xa7Var.A4()) {
                    if (xt5.z().t(this.J) == null) {
                        radialProgress2.n(true, 1.0f);
                        if (this.b0) {
                            m(6, true);
                        } else {
                            l(6);
                        }
                    }
                } else {
                    sh4 sh4Var = this.U;
                    if (sh4Var != null && sh4Var.g) {
                        if (this.b0) {
                            m(3, true);
                        } else {
                            l(3);
                        }
                    } else if (this.b0) {
                        if (sh4Var != null && sh4Var.f) {
                            i3 = 4;
                        }
                        m(i3, true);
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
                sh4 sh4Var = this.U;
                if (sh4Var != null && sh4Var.f) {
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
            return nm.M(63.0f);
        }
        if (this.a0) {
            return nm.M(56.0f);
        }
        int i3 = this.Y;
        if (i3 == 0) {
            return nm.M(100.0f);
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
        if (h()) {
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

    public final boolean h() {
        if (this.b0 && MediaController.x().H(this.L) && MediaController.x().y0 != null && MediaController.x().y0.m0 == this.H) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(float f) {
        if (h()) {
            xa7 xa7Var = MediaController.x().y0;
            xa7Var.b0 = f;
            xa7Var.i0 = (int) (xa7Var.P0() * f);
            p(true);
        }
    }

    @Override
    public final void j(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.y.n(true, min);
        sh4 sh4Var = this.U;
        if (sh4Var != null) {
            sh4Var.a();
        }
        int i = 3;
        int i2 = (min > 1.0f ? 1 : (min == 1.0f ? 0 : -1));
        if (this.b0) {
            if (i2 >= 0) {
                i = 4;
            }
            m(i, true);
        } else {
            if (i2 >= 0) {
                i = e();
            }
            l(i);
        }
        this.d.invalidate();
    }

    public final boolean k(float f, float f2, int i) {
        if (!this.b0 || this.j0 == 4) {
            return false;
        }
        if (i == 0) {
            int M = nm.M(36.0f);
            int M2 = nm.M(27.0f);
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
                sh4 sh4Var = this.U;
                if (sh4Var != null) {
                    TLRPC.Document document = sh4Var.b;
                    int i4 = sh4Var.a;
                    if (sh4Var.g) {
                        og4.I(i4).g(document);
                        sh4Var.a();
                    } else if (!sh4Var.f) {
                        og4.I(i4).a0(document, sh4Var.d, 2, 0);
                        sh4Var.a();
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

    public final void m(int i, boolean z) {
        if (this.j0 != i) {
            this.j0 = i;
            this.y.j(i, true, z);
        }
    }

    @Override
    public final void n(long j, long j2) {
        float min;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.y.n(true, min);
        sh4 sh4Var = this.U;
        if (sh4Var != null) {
            sh4Var.a();
        }
        int i = 3;
        int i2 = (min > 1.0f ? 1 : (min == 1.0f ? 0 : -1));
        if (this.b0) {
            if (i2 >= 0) {
                i = 4;
            }
            m(i, true);
        } else {
            if (i2 >= 0) {
                i = e();
            }
            l(i);
        }
        this.d.invalidate();
    }

    public final void o(defpackage.xa7 r26, org.telegram.tgnet.TLRPC.MessageMedia r27, defpackage.xa7 r28, int r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yp8.o(xa7, org.telegram.tgnet.TLRPC$MessageMedia, xa7, int, java.lang.String, boolean):void");
    }

    public final void p(boolean z) {
        int i;
        if (this.b0 && this.L != null) {
            xa7 xa7Var = MediaController.x().y0;
            boolean h = h();
            this.a.a(h, z);
            if (xa7Var != null && h) {
                i = xa7Var.i0;
                x6a x6aVar = this.O;
                if (!x6aVar.e) {
                    x6aVar.g(xa7Var.b0);
                    x6aVar.q = xa7Var.g0;
                }
                x6aVar.i(xa7Var);
            } else {
                i = 0;
            }
            if (this.k0 != i) {
                this.k0 = i;
                this.h = nm.l0(i, (int) this.M);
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

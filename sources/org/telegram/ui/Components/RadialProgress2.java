package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import j$.util.Objects;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class RadialProgress2 {
    public float A;
    public boolean B;
    public Bitmap C;
    public Canvas D;
    public float E;
    public hvb F;
    public int G;
    public float H;
    public float I;
    public View b;
    public boolean c;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final iq6 i;
    public final iq6 j;
    public float k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public float r;
    public float s;
    public int t;
    public int u;
    public int v;
    public final ImageReceiver w;
    public int x;
    public boolean y;
    public boolean z;
    public final RectF a = new RectF();
    public int d = -1;

    public RadialProgress2(View view, hvb hvbVar) {
        Paint paint = new Paint(1);
        this.f = paint;
        this.g = new Paint(1);
        this.h = new Paint(1);
        this.k = 1.0f;
        this.p = -1;
        this.q = -1;
        this.s = 1.0f;
        this.t = -1;
        this.u = -1;
        this.v = -1;
        this.A = 1.0f;
        this.B = true;
        this.E = 1.0f;
        this.H = 1.0f;
        this.I = 1.0f;
        this.F = hvbVar;
        this.e = new Paint(1);
        this.b = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.w = imageReceiver;
        imageReceiver.K0 = true;
        iq6 iq6Var = new iq6();
        this.i = iq6Var;
        iq6 iq6Var2 = new iq6();
        this.j = iq6Var2;
        iq6Var2.j = true;
        iq6Var2.b.setStrokeWidth(pl.M(2.0f));
        iq6Var2.d(4, false);
        int M = pl.M(22.0f);
        this.x = M;
        imageReceiver.q0(M);
        paint.setColor(1677721600);
        if (view != null) {
            iq6Var.A = new cn0(view);
            iq6Var2.A = new cn0(view);
        }
    }

    public final int a() {
        return this.i.q;
    }

    public final float b() {
        iq6 iq6Var = this.i;
        int i = iq6Var.q;
        int i2 = iq6Var.p;
        if ((i == 3 || i == 6 || i == 10 || i == 8 || i == 0) && i2 == 4) {
            return iq6Var.b();
        }
        if (i != 4) {
            return 1.0f;
        }
        return 1.0f - iq6Var.b();
    }

    public final void c() {
        if (this.C == null) {
            try {
                this.C = Bitmap.createBitmap(pl.M(48.0f), pl.M(48.0f), Bitmap.Config.ARGB_8888);
                this.D = new Canvas(this.C);
            } catch (Throwable unused) {
            }
        }
    }

    public final void d() {
        int M = pl.M(2.0f);
        View view = this.b;
        RectF rectF = this.a;
        int i = ((int) rectF.left) - M;
        int i2 = ((int) rectF.top) - M;
        int i3 = M << 1;
        view.invalidate(i, i2, ((int) rectF.right) + i3, ((int) rectF.bottom) + i3);
    }

    public void draw(Canvas canvas) {
        int i;
        int ceil;
        int ceil2;
        float f;
        float f2;
        Paint paint;
        int i2;
        float centerX;
        int i3;
        int i4;
        float centerY;
        float f3;
        int i5;
        Canvas canvas2;
        Canvas canvas3;
        Canvas canvas4;
        int alpha;
        int argb;
        boolean z;
        int i6;
        iq6 iq6Var = this.i;
        int i7 = iq6Var.q;
        Paint paint2 = iq6Var.c;
        if (i7 != 4 || iq6Var.b() < 1.0f) {
            RectF rectF = this.a;
            if (!rectF.isEmpty()) {
                int i8 = iq6Var.q;
                float b = b();
                boolean z2 = this.z;
                iq6 iq6Var2 = this.j;
                Paint paint3 = this.h;
                if (z2 && this.q < 0) {
                    int i9 = this.v;
                    if (i9 >= 0) {
                        iq6Var2.c(lvb.v0(i9, this.F));
                    } else {
                        iq6Var2.c(this.o);
                    }
                    int i10 = this.t;
                    if (i10 >= 0) {
                        paint3.setColor(lvb.v0(i10, this.F));
                    } else {
                        paint3.setColor(this.m);
                    }
                } else {
                    int i11 = this.u;
                    if (i11 >= 0) {
                        iq6Var2.c(lvb.v0(i11, this.F));
                    } else {
                        iq6Var2.c(this.n);
                    }
                    int i12 = this.p;
                    if (i12 >= 0) {
                        int i13 = this.q;
                        hvb hvbVar = this.F;
                        if (i13 >= 0) {
                            paint3.setColor(pl.S0(this.r, this.s, lvb.v0(i12, hvbVar), lvb.v0(this.q, this.F)));
                        } else {
                            paint3.setColor(lvb.v0(i12, hvbVar));
                        }
                    } else {
                        paint3.setColor(this.l);
                    }
                }
                boolean z3 = this.y;
                Paint paint4 = this.g;
                if (z3) {
                    int i14 = this.v;
                    if (i14 >= 0) {
                        i = lvb.v0(i14, this.F);
                        iq6Var.c(i);
                        paint2.setColor(lvb.v0(this.t, this.F) | (-16777216));
                    } else {
                        i = this.o;
                        iq6Var.c(i);
                        paint2.setColor(this.m | (-16777216));
                    }
                    int i15 = this.t;
                    if (i15 >= 0) {
                        paint4.setColor(lvb.v0(i15, this.F));
                    } else {
                        paint4.setColor(this.m);
                    }
                } else {
                    int i16 = this.u;
                    if (i16 >= 0) {
                        i = lvb.v0(i16, this.F);
                        iq6Var.c(i);
                        paint2.setColor(lvb.v0(this.p, this.F) | (-16777216));
                    } else {
                        i = this.n;
                        iq6Var.c(i);
                        paint2.setColor(this.l | (-16777216));
                    }
                    int i17 = this.p;
                    if (i17 >= 0) {
                        paint4.setColor(lvb.v0(i17, this.F));
                    } else {
                        paint4.setColor(this.l);
                    }
                }
                if ((this.c || this.q >= 0) && this.D != null) {
                    this.C.eraseColor(0);
                }
                paint4.setAlpha((int) (paint4.getAlpha() * b * this.E * this.A));
                paint3.setAlpha((int) (paint3.getAlpha() * b * this.E));
                if ((this.c || this.q >= 0) && this.D != null) {
                    ceil = (int) Math.ceil(rectF.width() / 2.0f);
                    ceil2 = (int) Math.ceil(rectF.height() / 2.0f);
                } else {
                    ceil = (int) rectF.centerX();
                    ceil2 = (int) rectF.centerY();
                }
                ImageReceiver imageReceiver = this.w;
                boolean B = imageReceiver.B();
                Paint paint5 = this.f;
                boolean z4 = true;
                if (B) {
                    float f4 = imageReceiver.i1;
                    f = 1.0f;
                    paint5.setAlpha((int) (this.E * 100.0f * f4 * b));
                    if (f4 >= 1.0f) {
                        argb = -1;
                        f2 = b;
                        paint = paint3;
                        z = false;
                    } else {
                        int red = Color.red(i);
                        int green = Color.green(i);
                        f2 = b;
                        int blue = Color.blue(i);
                        paint = paint3;
                        argb = Color.argb(Color.alpha(i) + ((int) ((255 - alpha) * f4)), red + ((int) ((255 - red) * f4)), green + ((int) ((255 - green) * f4)), blue + ((int) ((255 - blue) * f4)));
                        z = true;
                    }
                    iq6Var.c(argb);
                    float f5 = this.x << 1;
                    imageReceiver.i0(ceil - i6, ceil2 - i6, f5, f5);
                    z4 = z;
                } else {
                    f = 1.0f;
                    f2 = b;
                    paint = paint3;
                }
                Canvas canvas5 = this.D;
                if (canvas5 != null && this.q >= 0 && this.s != f) {
                    i2 = canvas5.save();
                    float f6 = f;
                    float B2 = wx6.B(f6, this.s, 0.1f, f6);
                    this.D.scale(B2, B2, ceil, ceil2);
                } else {
                    i2 = Integer.MIN_VALUE;
                }
                if (z4 && this.B) {
                    if ((this.c || this.q >= 0) && (canvas4 = this.D) != null) {
                        canvas4.drawCircle(ceil, ceil2, this.x, paint4);
                    } else if (i8 != 4 || f2 != 0.0f) {
                        canvas.drawCircle(ceil, ceil2, this.x, paint4);
                    }
                }
                if (imageReceiver.B()) {
                    imageReceiver.setAlpha(this.E * f2 * this.H);
                    if ((this.c || this.q >= 0) && (canvas3 = this.D) != null) {
                        imageReceiver.h(canvas3, null);
                        this.D.drawCircle(ceil, ceil2, this.x, paint5);
                    } else {
                        imageReceiver.h(canvas, null);
                        canvas.drawCircle(ceil, ceil2, this.x, paint5);
                    }
                }
                int i18 = this.x;
                int i19 = this.G;
                if (i19 > 0 && i18 > i19) {
                    i18 = i19;
                }
                if (this.I != 1.0f) {
                    canvas.save();
                    float f7 = this.I;
                    canvas.scale(f7, f7, ceil, ceil2);
                }
                iq6Var.setBounds(ceil - i18, ceil2 - i18, ceil + i18, ceil2 + i18);
                iq6Var.E = imageReceiver.B();
                if (!this.c && this.q < 0) {
                    iq6Var.o = this.E;
                    iq6Var.draw(canvas);
                } else {
                    Canvas canvas6 = this.D;
                    if (canvas6 != null) {
                        iq6Var.draw(canvas6);
                    } else {
                        iq6Var.draw(canvas);
                    }
                }
                if (i2 != Integer.MIN_VALUE && (canvas2 = this.D) != null) {
                    canvas2.restoreToCount(i2);
                }
                if (this.c || this.q >= 0) {
                    if (Math.abs(rectF.width() - pl.M(44.0f)) < pl.p) {
                        centerX = rectF.centerX() + pl.M(16.0f);
                        i4 = 20;
                        centerY = rectF.centerY() + pl.M(16.0f);
                        i3 = 0;
                    } else {
                        centerX = rectF.centerX() + pl.M(18.0f);
                        i3 = 2;
                        i4 = 22;
                        centerY = rectF.centerY() + pl.M(18.0f);
                    }
                    int i20 = i4 / 2;
                    if (this.c) {
                        if (iq6Var2.q != 4) {
                            f3 = 1.0f;
                        } else {
                            f3 = 1.0f - iq6Var2.b();
                        }
                        if (f3 == 0.0f) {
                            this.c = false;
                        }
                    } else {
                        f3 = 1.0f;
                    }
                    Canvas canvas7 = this.D;
                    if (canvas7 != null) {
                        float f8 = i4 + 18 + i3;
                        canvas7.drawCircle(pl.M(f8), pl.M(f8), pl.M(i20 + 1) * f3 * this.k, lvb.m0);
                    } else {
                        int i21 = this.d;
                        Paint paint6 = this.e;
                        paint6.setColor(i21);
                        canvas.drawCircle(centerX, centerY, pl.M(12.0f), paint6);
                    }
                    if (this.D != null) {
                        canvas.drawBitmap(this.C, (int) rectF.left, (int) rectF.top, (Paint) null);
                    }
                    if (this.k < 1.0f) {
                        i5 = canvas.save();
                        float f9 = this.k;
                        canvas.scale(f9, f9, centerX, centerY);
                    } else {
                        i5 = Integer.MIN_VALUE;
                    }
                    float f10 = i20;
                    canvas.drawCircle(centerX, centerY, tg4.A(1.0f, this.s, pl.M(1.0f), pl.M(f10) * f3), paint);
                    if (this.c) {
                        iq6Var2.setBounds((int) (centerX - (pl.M(f10) * f3)), (int) (centerY - (pl.M(f10) * f3)), (int) ((pl.M(f10) * f3) + centerX), (int) ((pl.M(f10) * f3) + centerY));
                        iq6Var2.draw(canvas);
                    }
                    if (i5 != Integer.MIN_VALUE) {
                        canvas.restoreToCount(i5);
                    }
                }
                if (this.I != 1.0f) {
                    canvas.restore();
                }
            }
        }
    }

    public final void e() {
        this.w.I();
    }

    public final void f() {
        this.w.K();
    }

    public final void g(int i, int i2, int i3, int i4) {
        this.p = i;
        this.t = i2;
        this.u = i3;
        this.v = i4;
    }

    public final void h(String str) {
        String str2;
        if (str != null) {
            Locale locale = Locale.US;
            str2 = tg4.n(this.x << 1, this.x << 1, "_");
        } else {
            str2 = null;
        }
        this.w.e0(str, str2, null, null, -1L);
    }

    public final void i(TLRPC.PhotoSize photoSize, TLRPC.Document document, e97 e97Var) {
        Locale locale = Locale.US;
        lr5 c = lr5.c(photoSize, document);
        int i = this.x;
        this.w.d0(c, tg4.n(i << 1, i << 1, "_"), null, null, e97Var, 1);
    }

    public final void j(TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, TLRPC.Document document, Object obj) {
        lr5 c;
        Locale locale = Locale.US;
        String n = tg4.n(this.x << 1, this.x << 1, "_");
        lr5 lr5Var = null;
        if (photoSize == null) {
            c = null;
        } else {
            c = lr5.c(photoSize, document);
        }
        if (photoSize2 != null) {
            lr5Var = lr5.c(photoSize2, document);
        }
        this.w.Z(c, n, lr5Var, n, null, 0L, null, obj, 1);
    }

    public final void k(int i, boolean z, boolean z2) {
        boolean z3;
        if (i == 2 || i == 3 || i == 4) {
            iq6 iq6Var = this.j;
            if (z && i == iq6Var.q) {
                return;
            }
            iq6Var.d(i, z2);
            if (i == 4 && iq6Var.b() >= 1.0f) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.c = z3;
            if (z3) {
                c();
            }
            if (!z2) {
                this.b.invalidate();
            } else {
                d();
            }
        }
    }

    public final void l(int i) {
        this.e.setColor(i);
    }

    public final void m(View view) {
        this.b = view;
        this.w.p0(view);
        Objects.requireNonNull(view);
        this.i.A = new cn0(view);
        this.j.A = new cn0(view);
    }

    public final void n(boolean z, boolean z2) {
        if (z2) {
            this.z = z;
        } else {
            this.y = z;
        }
        d();
    }

    public final void o(boolean z, float f) {
        if (this.c) {
            this.j.e(z, f);
        } else {
            this.i.e(z, f);
        }
    }

    public final void p(int i, int i2, int i3, int i4) {
        this.a.set(i, i2, i3, i4);
    }

    public void setAsMini() {
        iq6 iq6Var = this.i;
        iq6Var.j = true;
        iq6Var.b.setStrokeWidth(pl.M(2.0f));
    }

    public void setBackgroundGradientDrawable(LinearGradient linearGradient) {
        iq6 iq6Var = this.i;
        iq6Var.C = linearGradient;
        iq6Var.D = new Matrix();
        iq6 iq6Var2 = this.j;
        iq6Var2.C = linearGradient;
        iq6Var2.D = new Matrix();
    }

    public void setCircleRadius(int i) {
        this.x = i;
        this.w.q0(i);
    }

    public void setColors(int i, int i2, int i3, int i4) {
        this.l = i;
        this.m = i2;
        this.n = i3;
        this.o = i4;
        this.p = -1;
        this.t = -1;
        this.u = -1;
        this.v = -1;
    }

    public void setIcon(int i, boolean z, boolean z2) {
        iq6 iq6Var = this.i;
        if (!z || i != iq6Var.q) {
            iq6Var.d(i, z2);
            View view = this.b;
            if (view != null) {
                if (!z2) {
                    view.invalidate();
                } else {
                    d();
                }
            }
        }
    }
}

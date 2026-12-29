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
    public ule F;
    public int G;
    public float H;
    public float I;
    public View b;
    public boolean c;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final bu6 i;
    public final bu6 j;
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

    public RadialProgress2(View view, ule uleVar) {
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
        this.F = uleVar;
        this.e = new Paint(1);
        this.b = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.w = imageReceiver;
        imageReceiver.N0 = true;
        bu6 bu6Var = new bu6();
        this.i = bu6Var;
        bu6 bu6Var2 = new bu6();
        this.j = bu6Var2;
        bu6Var2.j = true;
        bu6Var2.b.setStrokeWidth(nm.M(2.0f));
        bu6Var2.d(4, false);
        int M = nm.M(22.0f);
        this.x = M;
        imageReceiver.o0(M);
        paint.setColor(1677721600);
        if (view != null) {
            bu6Var.A = new eo0(view);
            bu6Var2.A = new eo0(view);
        }
    }

    public final float a() {
        bu6 bu6Var = this.i;
        int i = bu6Var.q;
        int i2 = bu6Var.p;
        if ((i == 3 || i == 6 || i == 10 || i == 8 || i == 0) && i2 == 4) {
            return bu6Var.b();
        }
        if (i != 4) {
            return 1.0f;
        }
        return 1.0f - bu6Var.b();
    }

    public final void b() {
        if (this.C == null) {
            try {
                this.C = Bitmap.createBitmap(nm.M(48.0f), nm.M(48.0f), Bitmap.Config.ARGB_8888);
                this.D = new Canvas(this.C);
            } catch (Throwable unused) {
            }
        }
    }

    public final void c() {
        int M = nm.M(2.0f);
        View view = this.b;
        RectF rectF = this.a;
        int i = ((int) rectF.left) - M;
        int i2 = ((int) rectF.top) - M;
        int i3 = M << 1;
        view.invalidate(i, i2, ((int) rectF.right) + i3, ((int) rectF.bottom) + i3);
    }

    public final void d() {
        this.w.H();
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
        float b;
        Canvas canvas2;
        Canvas canvas3;
        Canvas canvas4;
        int alpha;
        int argb;
        boolean z;
        int i6;
        bu6 bu6Var = this.i;
        int i7 = bu6Var.q;
        Paint paint2 = bu6Var.c;
        if (i7 != 4 || bu6Var.b() < 1.0f) {
            RectF rectF = this.a;
            if (!rectF.isEmpty()) {
                int i8 = bu6Var.q;
                float a = a();
                boolean z2 = this.z;
                bu6 bu6Var2 = this.j;
                Paint paint3 = this.h;
                if (z2 && this.q < 0) {
                    int i9 = this.v;
                    if (i9 >= 0) {
                        bu6Var2.c(yle.u0(i9, this.F));
                    } else {
                        bu6Var2.c(this.o);
                    }
                    int i10 = this.t;
                    if (i10 >= 0) {
                        paint3.setColor(yle.u0(i10, this.F));
                    } else {
                        paint3.setColor(this.m);
                    }
                } else {
                    int i11 = this.u;
                    if (i11 >= 0) {
                        bu6Var2.c(yle.u0(i11, this.F));
                    } else {
                        bu6Var2.c(this.n);
                    }
                    int i12 = this.p;
                    if (i12 >= 0) {
                        int i13 = this.q;
                        ule uleVar = this.F;
                        if (i13 >= 0) {
                            paint3.setColor(nm.U0(this.r, this.s, yle.u0(i12, uleVar), yle.u0(this.q, this.F)));
                        } else {
                            paint3.setColor(yle.u0(i12, uleVar));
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
                        i = yle.u0(i14, this.F);
                        bu6Var.c(i);
                        paint2.setColor(yle.u0(this.t, this.F) | (-16777216));
                    } else {
                        i = this.o;
                        bu6Var.c(i);
                        paint2.setColor(this.m | (-16777216));
                    }
                    int i15 = this.t;
                    if (i15 >= 0) {
                        paint4.setColor(yle.u0(i15, this.F));
                    } else {
                        paint4.setColor(this.m);
                    }
                } else {
                    int i16 = this.u;
                    if (i16 >= 0) {
                        i = yle.u0(i16, this.F);
                        bu6Var.c(i);
                        paint2.setColor(yle.u0(this.p, this.F) | (-16777216));
                    } else {
                        i = this.n;
                        bu6Var.c(i);
                        paint2.setColor(this.l | (-16777216));
                    }
                    int i17 = this.p;
                    if (i17 >= 0) {
                        paint4.setColor(yle.u0(i17, this.F));
                    } else {
                        paint4.setColor(this.l);
                    }
                }
                if ((this.c || this.q >= 0) && this.D != null) {
                    this.C.eraseColor(0);
                }
                paint4.setAlpha((int) (paint4.getAlpha() * a * this.E * this.A));
                paint3.setAlpha((int) (paint3.getAlpha() * a * this.E));
                if ((this.c || this.q >= 0) && this.D != null) {
                    ceil = (int) Math.ceil(rectF.width() / 2.0f);
                    ceil2 = (int) Math.ceil(rectF.height() / 2.0f);
                } else {
                    ceil = (int) rectF.centerX();
                    ceil2 = (int) rectF.centerY();
                }
                ImageReceiver imageReceiver = this.w;
                boolean A = imageReceiver.A();
                Paint paint5 = this.f;
                boolean z4 = true;
                if (A) {
                    float f4 = imageReceiver.l1;
                    f = 1.0f;
                    paint5.setAlpha((int) (this.E * 100.0f * f4 * a));
                    if (f4 >= 1.0f) {
                        argb = -1;
                        f2 = a;
                        paint = paint3;
                        z = false;
                    } else {
                        int red = Color.red(i);
                        int green = Color.green(i);
                        f2 = a;
                        int blue = Color.blue(i);
                        paint = paint3;
                        argb = Color.argb(Color.alpha(i) + ((int) ((255 - alpha) * f4)), red + ((int) ((255 - red) * f4)), green + ((int) ((255 - green) * f4)), blue + ((int) ((255 - blue) * f4)));
                        z = true;
                    }
                    bu6Var.c(argb);
                    float f5 = this.x << 1;
                    imageReceiver.g0(ceil - i6, ceil2 - i6, f5, f5);
                    z4 = z;
                } else {
                    f = 1.0f;
                    f2 = a;
                    paint = paint3;
                }
                Canvas canvas5 = this.D;
                if (canvas5 != null && this.q >= 0 && this.s != f) {
                    i2 = canvas5.save();
                    float f6 = f;
                    float d = y69.d(f6, this.s, 0.1f, f6);
                    this.D.scale(d, d, ceil, ceil2);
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
                if (imageReceiver.A()) {
                    imageReceiver.setAlpha(f2 * this.E * this.H);
                    if ((this.c || this.q >= 0) && (canvas3 = this.D) != null) {
                        imageReceiver.g(canvas3);
                        this.D.drawCircle(ceil, ceil2, this.x, paint5);
                    } else {
                        imageReceiver.g(canvas);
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
                bu6Var.setBounds(ceil - i18, ceil2 - i18, ceil + i18, ceil2 + i18);
                bu6Var.E = imageReceiver.A();
                if (!this.c && this.q < 0) {
                    bu6Var.o = this.E;
                    bu6Var.draw(canvas);
                } else {
                    Canvas canvas6 = this.D;
                    if (canvas6 != null) {
                        bu6Var.draw(canvas6);
                    } else {
                        bu6Var.draw(canvas);
                    }
                }
                if (i2 != Integer.MIN_VALUE && (canvas2 = this.D) != null) {
                    canvas2.restoreToCount(i2);
                }
                if (this.c || this.q >= 0) {
                    if (Math.abs(rectF.width() - nm.M(44.0f)) < nm.p) {
                        centerX = rectF.centerX() + nm.M(16.0f);
                        i4 = 20;
                        centerY = rectF.centerY() + nm.M(16.0f);
                        i3 = 0;
                    } else {
                        centerX = rectF.centerX() + nm.M(18.0f);
                        i3 = 2;
                        i4 = 22;
                        centerY = rectF.centerY() + nm.M(18.0f);
                    }
                    int i20 = i4 / 2;
                    if (this.c) {
                        if (bu6Var2.q != 4) {
                            b = 1.0f;
                        } else {
                            b = 1.0f - bu6Var2.b();
                        }
                        if (b == 0.0f) {
                            this.c = false;
                        }
                        f3 = b;
                    } else {
                        f3 = 1.0f;
                    }
                    Canvas canvas7 = this.D;
                    if (canvas7 != null) {
                        float f8 = i4 + 18 + i3;
                        canvas7.drawCircle(nm.M(f8), nm.M(f8), nm.M(i20 + 1) * f3 * this.k, yle.k0);
                    } else {
                        int i21 = this.d;
                        Paint paint6 = this.e;
                        paint6.setColor(i21);
                        canvas.drawCircle(centerX, centerY, nm.M(12.0f), paint6);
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
                    canvas.drawCircle(centerX, centerY, sh4.z(1.0f, this.s, nm.M(1.0f), nm.M(f10) * f3), paint);
                    if (this.c) {
                        bu6Var2.setBounds((int) (centerX - (nm.M(f10) * f3)), (int) (centerY - (nm.M(f10) * f3)), (int) ((nm.M(f10) * f3) + centerX), (int) ((nm.M(f10) * f3) + centerY));
                        bu6Var2.draw(canvas);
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
        this.w.J();
    }

    public final void f(int i, int i2, int i3, int i4) {
        this.p = i;
        this.t = i2;
        this.u = i3;
        this.v = i4;
    }

    public final void g(String str) {
        String str2;
        if (str != null) {
            Locale locale = Locale.US;
            str2 = sh4.o(this.x << 1, this.x << 1, "_");
        } else {
            str2 = null;
        }
        this.w.c0(str, str2, null, null, -1L);
    }

    public final void h(TLRPC.PhotoSize photoSize, TLRPC.Document document, dc7 dc7Var) {
        Locale locale = Locale.US;
        au5 c = au5.c(photoSize, document);
        int i = this.x;
        this.w.b0(c, sh4.o(i << 1, i << 1, "_"), null, null, dc7Var, 1);
    }

    public final void i(TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, TLRPC.Document document, Object obj) {
        au5 c;
        Locale locale = Locale.US;
        String o = sh4.o(this.x << 1, this.x << 1, "_");
        au5 au5Var = null;
        if (photoSize == null) {
            c = null;
        } else {
            c = au5.c(photoSize, document);
        }
        if (photoSize2 != null) {
            au5Var = au5.c(photoSize2, document);
        }
        this.w.X(c, o, au5Var, o, null, 0L, null, obj, 1);
    }

    public final void j(int i, boolean z, boolean z2) {
        boolean z3;
        if (i == 2 || i == 3 || i == 4) {
            bu6 bu6Var = this.j;
            if (z && i == bu6Var.q) {
                return;
            }
            bu6Var.d(i, z2);
            if (i == 4 && bu6Var.b() >= 1.0f) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.c = z3;
            if (z3) {
                b();
            }
            if (!z2) {
                this.b.invalidate();
            } else {
                c();
            }
        }
    }

    public final void k(int i) {
        this.e.setColor(i);
    }

    public final void l(View view) {
        this.b = view;
        this.w.n0(view);
        Objects.requireNonNull(view);
        this.i.A = new eo0(view);
        this.j.A = new eo0(view);
    }

    public final void m(boolean z, boolean z2) {
        if (z2) {
            this.z = z;
        } else {
            this.y = z;
        }
        c();
    }

    public final void n(boolean z, float f) {
        if (this.c) {
            this.j.e(z, f);
        } else {
            this.i.e(z, f);
        }
    }

    public final void o(int i, int i2, int i3, int i4) {
        this.a.set(i, i2, i3, i4);
    }

    public void setAsMini() {
        bu6 bu6Var = this.i;
        bu6Var.j = true;
        bu6Var.b.setStrokeWidth(nm.M(2.0f));
    }

    public void setBackgroundGradientDrawable(LinearGradient linearGradient) {
        bu6 bu6Var = this.i;
        bu6Var.C = linearGradient;
        bu6Var.D = new Matrix();
        bu6 bu6Var2 = this.j;
        bu6Var2.C = linearGradient;
        bu6Var2.D = new Matrix();
    }

    public void setCircleRadius(int i) {
        this.x = i;
        this.w.o0(i);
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
        bu6 bu6Var = this.i;
        if (!z || i != bu6Var.q) {
            bu6Var.d(i, z2);
            View view = this.b;
            if (view != null) {
                if (!z2) {
                    view.invalidate();
                } else {
                    c();
                }
            }
        }
    }
}

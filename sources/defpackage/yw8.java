package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class yw8 extends Drawable implements zv3 {
    public final fo0 H;
    public final RadialProgress2 I;
    public ug7 J;
    public final lq K;
    public String L;
    public final int M;
    public boolean N;
    public int O;
    public int P;
    public final jo a;
    public final fe0 b;
    public final ImageReceiver c;
    public final View d;
    public final int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public Drawable s;
    public boolean w;
    public final Paint x;
    public final Paint y;

    public yw8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.K = new lq((byte) 12, false);
        this.e = i;
        this.d = view;
        this.H = new fo0(380L, view, i83.h);
        jo joVar = new jo(false, false, false);
        this.a = joVar;
        joVar.b = 21;
        joVar.w(cm.M(11.0f));
        joVar.setCallback(view);
        this.b = new fe0(i, view, cm.M(18.0f), cm.M(8.33f), cm.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.p0(cm.M(5.0f));
        paint.setColor(1073741824);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.I = radialProgress2;
        radialProgress2.setCircleRadius(cm.M(18.0f));
        radialProgress2.d = -1;
        this.M = bw3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, ug7 ug7Var) {
        long j;
        TLRPC.PhotoSize x = kj4.x(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize x2 = kj4.x(photo.sizes, cm.M(36.0f), false, x, true);
        qy5 f = qy5.f(x2, photo);
        qy5 f2 = qy5.f(x, photo);
        if (x2 != null) {
            j = x2.size;
        } else {
            j = 0;
        }
        this.c.Y(f, "36_36", f2, "36_36_b", null, j, null, ug7Var, 1);
    }

    public final void b(boolean z) {
        int i;
        if (!this.J.s4() && !this.J.d3()) {
            if (!TextUtils.isEmpty(this.L) && kj4.H(this.e).U(this.L)) {
                f(3, z);
                return;
            }
            if (this.w) {
                i = 0;
            } else {
                i = 4;
            }
            f(i, z);
        }
    }

    public final void c(Canvas canvas) {
        float f;
        int i;
        int i2;
        int v0;
        Rect bounds = getBounds();
        if (this.f) {
            f = 56.33f;
        } else {
            f = 19.0f;
        }
        int M = cm.M(f);
        if (this.H.e > 0.0f) {
            xi6 xi6Var = this.b.c.d;
            float f2 = xi6Var.c.a;
            int i3 = (int) xi6Var.f.a;
            int X1 = (bounds.right - M) - cm.X1(f2, cm.M(2.0f), cm.M(4.0f) + i3);
            if (f2 > 0.0f) {
                fe0 fe0Var = this.b;
                fe0Var.i = (int) (this.H.e * 255.0f);
                fe0Var.setBounds((bounds.right - M) - i3, bounds.bottom - cm.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - cm.M(21.33f);
            jo joVar = this.a;
            joVar.C = (int) (this.H.e * 255.0f);
            joVar.setBounds(bounds.left, cm.M(15.0f) + M2, X1, M2 - cm.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = cm.M(36.0f);
            Rect rect = cm.Q;
            rect.set(ny6.y(9.0f, bounds.right, M3), ny6.y(4.0f, bounds.bottom, M3), bounds.right - cm.M(9.0f), bounds.bottom - cm.M(4.0f));
            RectF rectF = cm.P;
            rectF.set(rect);
            RadialProgress2 radialProgress2 = this.I;
            radialProgress2.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.i0(rect);
            if (!this.n || this.r) {
                this.c.g(canvas);
            }
            if (this.w || this.n) {
                if (this.n && !this.r) {
                    Paint paint = this.y;
                    if (this.J.T3()) {
                        i = j6c.Qc;
                    } else {
                        i = j6c.Pc;
                    }
                    paint.setColor(lq2.o(j6c.v0(null, i, false), 16));
                    canvas.drawRoundRect(rectF, cm.M(5.0f), cm.M(5.0f), this.y);
                } else {
                    canvas.drawRoundRect(rectF, cm.M(5.0f), cm.M(5.0f), this.x);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = y40.e(a.b, 2131231757);
                    this.s = drawable;
                }
                lq lqVar = this.K;
                if (this.r) {
                    v0 = -1;
                } else {
                    if (this.J.T3()) {
                        i2 = j6c.dc;
                    } else {
                        i2 = j6c.Yd;
                    }
                    v0 = j6c.v0(null, i2, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                lqVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) lqVar.c;
                if (porterDuffColorFilter == null || lqVar.b != v0 || ((PorterDuff.Mode) lqVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, mode);
                    lqVar.c = porterDuffColorFilter;
                    lqVar.b = v0;
                    lqVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                rw3.e(this.s, rectF.centerX(), rectF.centerY(), cm.M(24.0f), cm.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.N) {
                this.I.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        fe0 fe0Var = this.b;
        float c = this.a.c() + fe0Var.c.d.f.a;
        float f2 = fe0Var.c.d.c.a;
        float f3 = this.H.e;
        return (f * f3) + (f2 * cm.M(4.0f) * f3) + c;
    }

    @Override
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    public final float e() {
        int i;
        float f = this.a.d;
        int i2 = this.O;
        if (i2 > 0) {
            i = cm.M((i2 * 9.34f) + 8.66f);
        } else {
            i = 0;
        }
        return f + i;
    }

    public final void f(int i, boolean z) {
        if (this.P != i) {
            this.P = i;
            this.I.setIcon(i, true, z);
        }
    }

    public final void g(defpackage.ug7 r27, org.telegram.tgnet.TLRPC.MessageMedia r28, defpackage.ug7 r29, java.lang.String r30, boolean r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yw8.g(ug7, org.telegram.tgnet.TLRPC$MessageMedia, ug7, java.lang.String, boolean):void");
    }

    @Override
    public final int getObserverTag() {
        return this.M;
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    public final void h(ArrayList arrayList, boolean z) {
        int i;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        this.O = i;
        this.b.d(arrayList, z);
    }

    @Override
    public final void i(long j, long j2) {
        float min;
        int i;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.I.n(true, min);
        if (min < 1.0f) {
            i = 3;
        } else if (this.w) {
            i = 0;
        } else {
            i = 4;
        }
        f(i, true);
        this.d.invalidate();
    }

    public final void j(int i, boolean z) {
        String str = null;
        if (i > 0) {
            str = on6.S(null, i);
        }
        this.a.t(str, z, true);
    }

    public final void k(int i) {
        this.a.u(i);
    }

    @Override
    public final void n(long j, long j2) {
        float min;
        int i;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.I.n(true, min);
        if (min < 1.0f) {
            i = 3;
        } else if (this.w) {
            i = 0;
        } else {
            i = 4;
        }
        f(i, true);
        this.d.invalidate();
    }

    @Override
    public final void F(boolean z) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}

package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RadialProgress2;
public final class yg5 {
    public int A;
    public int B;
    public boolean C;
    public final hc2 a;
    public wg5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final un j;
    public ge6 k;
    public final rsa l;
    public int m;
    public final a61 n;
    public xg5 o;
    public boolean p;
    public ore q;
    public ore r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public yg5(hc2 hc2Var) {
        this.a = hc2Var;
        this.l = rsa.e(hc2Var);
        this.j = new un(hc2Var, 0L, 350L, t43.h);
        this.n = new a61(hc2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((xg5) obj).f.U0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        hc2 hc2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        z77 z77Var;
        float f6;
        long[] jArr;
        waa waaVar;
        boolean z;
        int a;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z2 = this.i;
            un unVar = this.j;
            float e = unVar.e(z2);
            float e2 = unVar.e(this.i);
            hc2 hc2Var2 = this.a;
            z77 messageObject = hc2Var2.getMessageObject();
            this.u.rewind();
            float f7 = Float.MAX_VALUE;
            float f8 = Float.MIN_VALUE;
            float f9 = Float.MIN_VALUE;
            int i = 0;
            float f10 = Float.MAX_VALUE;
            while (true) {
                arrayList = this.c;
                if (i >= arrayList.size()) {
                    break;
                }
                xg5 xg5Var = (xg5) arrayList.get(i);
                ImageReceiver imageReceiver = xg5Var.f;
                RadialProgress2 radialProgress2 = xg5Var.L;
                int i2 = this.d;
                int i3 = xg5Var.a;
                int i4 = this.e;
                int i5 = xg5Var.b;
                float f11 = e;
                float f12 = e2;
                imageReceiver.g0(i2 + i3, i4 + i5, xg5Var.c - i3, xg5Var.d - i5);
                imageReceiver.g(canvas2);
                if (imageReceiver.l() != null) {
                    imageReceiver.l().getClass();
                    if (!xg5Var.H && xg5Var.P != (max = Math.max(0, xg5Var.O))) {
                        xg5Var.P = max;
                        xg5Var.Q = new ore(pm.h0(max, true, false), 12.0f, null);
                    }
                }
                if (f12 > 0.0f) {
                    float min = Math.min(this.d + xg5Var.a, f7);
                    float min2 = Math.min(this.e + xg5Var.b, f10);
                    f8 = Math.max(this.d + xg5Var.c, f8);
                    f9 = Math.max(this.e + xg5Var.d, f9);
                    RectF rectF2 = pm.P;
                    int i6 = this.d;
                    int i7 = this.e;
                    rectF2.set(xg5Var.a + i6, xg5Var.b + i7, i6 + xg5Var.c, i7 + xg5Var.d);
                    this.u.addRoundRect(rectF2, xg5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.f(ave.We, ave.Xe, ave.Ye, ave.Ze);
                RectF rectF3 = radialProgress2.a;
                float f13 = imageReceiver.O0;
                float f14 = imageReceiver.Q0 / 2.0f;
                float f15 = radialProgress2.x;
                float f16 = f7;
                float f17 = f10;
                float f18 = imageReceiver.P0;
                float f19 = imageReceiver.R0 / 2.0f;
                rectF3.set((f14 - f15) + f13, (f19 - f15) + f18, f14 + f15 + f13, f19 + f15 + f18);
                boolean B4 = messageObject.B4();
                int i8 = messageObject.K1;
                if (B4) {
                    hba B = hba.B(i8);
                    long[] t = sq5.z().t(xg5Var.K);
                    int j1 = messageObject.j1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        waa waaVar2 = null;
                        while (true) {
                            if (it.hasNext()) {
                                ArrayList arrayList2 = (ArrayList) it.next();
                                if (arrayList2 != null) {
                                    int size = arrayList2.size();
                                    z77Var = messageObject;
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 < size) {
                                            Object obj = arrayList2.get(i9);
                                            int i10 = i9 + 1;
                                            waa waaVar3 = (waa) obj;
                                            jArr = t;
                                            ArrayList arrayList3 = waaVar3.z;
                                            if (arrayList3 == null) {
                                                t = jArr;
                                                i9 = i10;
                                            } else {
                                                int size2 = arrayList3.size();
                                                f6 = f8;
                                                int i11 = 0;
                                                while (true) {
                                                    if (i11 >= size2) {
                                                        break;
                                                    }
                                                    Object obj2 = arrayList3.get(i11);
                                                    i11++;
                                                    int i12 = size2;
                                                    fac facVar = (fac) obj2;
                                                    if (facVar != null && facVar.id == j1) {
                                                        waaVar2 = waaVar3;
                                                        break;
                                                    }
                                                    size2 = i12;
                                                }
                                                if (waaVar2 != null) {
                                                    break;
                                                }
                                                t = jArr;
                                                i9 = i10;
                                                f8 = f6;
                                            }
                                        } else {
                                            jArr = t;
                                            f6 = f8;
                                            break;
                                        }
                                    }
                                    if (waaVar2 != null) {
                                        break;
                                    }
                                    t = jArr;
                                    messageObject = z77Var;
                                    f8 = f6;
                                }
                            } else {
                                z77Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                        }
                        waaVar = waaVar2;
                    } else {
                        z77Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        waaVar = null;
                    }
                    if (waaVar != null && i >= 0 && i < waaVar.z.size()) {
                        j1 = ((fac) waaVar.z.get(i)).id;
                    }
                    if (B.c.indexOfKey(j1) < 0 && B.d.indexOfKey(j1) < 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (jArr == null && z) {
                        radialProgress2.n(true, 1.0f);
                        if (xg5Var.y) {
                            a = 6;
                        } else {
                            a = xg5Var.a();
                        }
                        xg5Var.b(a);
                    }
                } else {
                    z77Var = messageObject;
                    f6 = f8;
                    if (le4.I(i8).V(xg5Var.x)) {
                        xg5Var.b(3);
                    } else {
                        xg5Var.b(xg5Var.a());
                    }
                }
                canvas2.saveLayerAlpha(rectF3, (int) ((1.0f - f12) * 255.0f), 31);
                radialProgress2.draw(canvas2);
                canvas2.restore();
                i++;
                f10 = f17;
                e2 = f12;
                e = f11;
                f7 = f16;
                messageObject = z77Var;
                f8 = f6;
            }
            float f20 = e;
            float f21 = e2;
            if (f21 > 0.0f) {
                canvas2.save();
                canvas2.clipPath(this.u);
                canvas2.translate(f7, f10);
                int i13 = (int) (f8 - f7);
                int i14 = (int) (f9 - f10);
                canvas2.saveLayerAlpha(0.0f, 0.0f, i13, i14, (int) (f21 * 255.0f), 31);
                this.l.c(canvas, hc2Var2, i13, i14, 1.0f, hc2Var2.Fd);
                canvas2 = canvas;
                hc2Var = hc2Var2;
                canvas2.restore();
                canvas2.restore();
                hc2Var.invalidate();
            } else {
                hc2Var = hc2Var2;
            }
            int i15 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i15 >= size3) {
                    break;
                }
                xg5 xg5Var2 = (xg5) arrayList.get(i15);
                if (xg5Var2.Q != null) {
                    float M = pm.M(11.4f) + xg5Var2.Q.c;
                    float M2 = pm.M(17.0f);
                    float M3 = pm.M(5.0f);
                    float f22 = this.d + xg5Var2.a + M3;
                    float f23 = this.e + xg5Var2.b + M3;
                    rectF.set(f22, f23, M + f22, f23 + M2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (pm.M(11.32f) + this.r.c)) - M3 || rectF.top > this.e + M3) {
                        this.t.rewind();
                        float f24 = M2 / 2.0f;
                        this.t.addRoundRect(rectF, f24, f24, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f21;
                        d(canvas2, f5);
                        canvas2.drawColor(ave.q1(1.0f, 1073741824));
                        xg5Var2.Q.c(this.d + xg5Var2.a + M3 + pm.M(5.66f), f24 + this.e + xg5Var2.b + M3, 1.0f, -1, canvas2);
                        canvas2.restore();
                        i15++;
                        f21 = f5;
                    }
                }
                f5 = f21;
                i15++;
                f21 = f5;
            }
            if (this.q != null && f20 > 0.0f) {
                float a2 = this.n.a(0.05f);
                float M4 = pm.M(28.0f) + this.q.c;
                float M5 = pm.M(32.0f);
                float f25 = this.d;
                float f26 = this.g;
                float x = vp1.x(f26, M4, 2.0f, f25);
                f = 5.66f;
                float f27 = this.e;
                f2 = 11.32f;
                float f28 = this.h;
                f3 = 5.0f;
                rectF.set(x, vp1.x(f28, M5, 2.0f, f27), of4.y(f26, M4, 2.0f, f25), of4.y(f28, M5, 2.0f, f27));
                this.t.rewind();
                float f29 = M5 / 2.0f;
                this.t.addRoundRect(rectF, f29, f29, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a2, a2, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f20;
                d(canvas2, f4);
                canvas2.drawColor(ave.q1(f4, 1342177280));
                this.q.c(pm.M(14.0f) + (((this.g / 2.0f) + this.d) - (M4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (hc2Var.getDelegate() != null && hc2Var.getDelegate().j1(hc2Var, 5)) {
                    ge6 ge6Var = this.k;
                    if (ge6Var == null) {
                        ge6 ge6Var2 = new ge6();
                        this.k = ge6Var2;
                        ge6Var2.setCallback(hc2Var);
                        this.k.g(ave.q1(0.1f, -1), ave.q1(0.3f, -1), ave.q1(0.35f, -1), ave.q1(0.8f, -1));
                        ge6 ge6Var3 = this.k;
                        ge6Var3.D = true;
                        ge6Var3.x.setStrokeWidth(pm.O(1.25f));
                    } else if (ge6Var.c() || this.k.d()) {
                        ge6 ge6Var4 = this.k;
                        ge6Var4.b = -1L;
                        ge6Var4.c = -1L;
                    }
                } else {
                    ge6 ge6Var5 = this.k;
                    if (ge6Var5 != null && !ge6Var5.d() && !this.k.c()) {
                        this.k.a();
                    }
                }
                ge6 ge6Var6 = this.k;
                if (ge6Var6 != null) {
                    ge6Var6.e(rectF);
                    this.k.j(f29);
                    this.k.setAlpha((int) (f4 * 255.0f));
                    this.k.draw(canvas2);
                }
                canvas2.restore();
            } else {
                f = 5.66f;
                f2 = 11.32f;
                f3 = 5.0f;
                f4 = f20;
            }
            if (this.r != null && f4 < 1.0f && a()) {
                float timeAlpha = hc2Var.getTimeAlpha() * (1.0f - f4);
                float M6 = pm.M(f2) + this.r.c;
                float M7 = pm.M(17.0f);
                float M8 = pm.M(f3);
                float f30 = this.d + this.g;
                float f31 = this.e + M8;
                rectF.set((f30 - M6) - M8, f31, f30 - M8, f31 + M7);
                this.t.rewind();
                float f32 = M7 / 2.0f;
                this.t.addRoundRect(rectF, f32, f32, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.t);
                canvas2.drawColor(ave.q1(timeAlpha, 1073741824));
                this.r.c(pm.M(f) + (((this.d + this.g) - M6) - M8), f32 + this.e + M8, timeAlpha, -1, canvas2);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, RectF rectF, float f) {
        canvas.save();
        this.t.rewind();
        this.t.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.t);
        canvas.drawColor(1073741824);
        canvas.restore();
    }

    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        ArrayList arrayList;
        int i2;
        int i3;
        if (this.b != null) {
            hc2 hc2Var = this.a;
            if (hc2Var.getMessageObject() != null) {
                i = hc2Var.getMessageObject().j1();
            } else {
                i = 0;
            }
            int i4 = this.g;
            int i5 = this.h;
            float f3 = 100.0f;
            if (i4 > i5) {
                f2 = 100.0f;
            } else {
                f2 = (i4 / i5) * 100.0f;
            }
            int max = (int) Math.max(1.0f, f2);
            int i6 = this.h;
            int i7 = this.g;
            if (i6 <= i7) {
                f3 = 100.0f * (i6 / i7);
            }
            int max2 = (int) Math.max(1.0f, f3);
            int i8 = 0;
            int i9 = 0;
            while (true) {
                arrayList = this.c;
                if (i8 >= arrayList.size()) {
                    break;
                }
                xg5 xg5Var = (xg5) arrayList.get(i8);
                if (xg5Var.f.C() && xg5Var.f.m() != null) {
                    i9 |= 1 << i8;
                }
                i8++;
            }
            Bitmap bitmap = this.w;
            if (bitmap == null || this.z != i || this.y != i9 || this.A != max || this.B != max2) {
                this.y = i9;
                this.z = i;
                this.A = max;
                this.B = max2;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.w = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(this.w);
                float f4 = max / this.g;
                canvas2.scale(f4, f4);
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    xg5 xg5Var2 = (xg5) arrayList.get(i10);
                    xg5Var2.f.g0(xg5Var2.a, xg5Var2.b, xg5Var2.c - i2, xg5Var2.d - i3);
                    xg5Var2.f.g(canvas2);
                }
                Utilities.stackBlurBitmap(this.w, 12);
                if (this.x == null) {
                    this.x = new Paint(3);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(1.5f);
                    this.x.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                }
            }
            if (this.w != null) {
                canvas.save();
                canvas.translate(this.d, this.e);
                canvas.scale(this.g / this.w.getWidth(), this.g / this.w.getWidth());
                this.x.setAlpha((int) (f * 255.0f));
                canvas.drawBitmap(this.w, 0.0f, 0.0f, this.x);
                canvas.restore();
            }
        }
    }

    public final xg5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                if (((xg5) arrayList.get(i)).f.G(f, f2)) {
                    return (xg5) arrayList.get(i);
                }
                i++;
            } else {
                return null;
            }
        }
    }

    public final void f() {
        if (this.C) {
            this.C = false;
            rsa rsaVar = this.l;
            if (rsaVar != null) {
                rsaVar.a(this.a);
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = this.c;
                if (i < arrayList.size()) {
                    xg5 xg5Var = (xg5) arrayList.get(i);
                    if (xg5Var.R) {
                        xg5Var.R = false;
                        xg5Var.f.J();
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final boolean g(MotionEvent motionEvent) {
        boolean z;
        xg5 xg5Var;
        hc2 hc2Var;
        boolean z2;
        boolean z3;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            xg5 e = e(x, y);
            this.o = e;
            if (e != null) {
                RadialProgress2 radialProgress2 = e.L;
                if (radialProgress2.i.q != 4 && radialProgress2.a.contains(x, y)) {
                    z3 = true;
                    this.p = z3;
                }
            }
            z3 = false;
            this.p = z3;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            xg5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.L;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    xg5Var = this.o;
                    if (xg5Var != null && xg5Var == e2) {
                        hc2Var = this.a;
                        if (hc2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            z77 messageObject = hc2Var.getMessageObject();
                            if (!this.p && z && e2.L.i.q == 3 && messageObject != null) {
                                if (messageObject.B4()) {
                                    hba.B(messageObject.K1).f(messageObject);
                                }
                            } else {
                                ac2 delegate = hc2Var.getDelegate();
                                xg5 xg5Var2 = this.o;
                                ImageReceiver imageReceiver = xg5Var2.f;
                                gfc gfcVar = xg5Var2.J;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.t(hc2Var, gfcVar);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            xg5Var = this.o;
            if (xg5Var != null) {
                hc2Var = this.a;
                if (hc2Var.getDelegate() != null) {
                    z77 messageObject2 = hc2Var.getMessageObject();
                    if (!this.p) {
                    }
                    ac2 delegate2 = hc2Var.getDelegate();
                    xg5 xg5Var22 = this.o;
                    ImageReceiver imageReceiver2 = xg5Var22.f;
                    gfc gfcVar2 = xg5Var22.J;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.t(hc2Var, gfcVar2);
                }
            }
            this.p = false;
            this.o = null;
        }
        if (this.o != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.n.c(z2);
        if (this.o == null) {
            return false;
        }
        return true;
    }

    public final void h(defpackage.z77 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yg5.h(z77):void");
    }

    public final void i(z77 z77Var) {
        boolean z;
        boolean z2;
        int i;
        int compactAvatarColumnWidth;
        float f;
        int i2;
        int i3;
        egc egcVar;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z5;
        hc2 hc2Var = this.a;
        boolean z6 = false;
        if (hc2Var.Gb <= 0 && (!hc2Var.z1 || TextUtils.isEmpty(z77Var.z))) {
            z = false;
        } else {
            z = true;
        }
        if ((hc2Var.z1 || TextUtils.isEmpty(z77Var.z)) && hc2Var.R.p && !hc2Var.F7) {
            z2 = false;
        } else {
            z2 = true;
        }
        int i9 = this.m;
        float f2 = 1000.0f;
        if (i9 > 0) {
            f = 1000.0f / this.b.d;
            this.f = i9;
        } else {
            if (pm.S1()) {
                this.f = pm.S0() - pm.M(122.0f);
            } else {
                int min = Math.min(hc2Var.getParentWidth(), pm.q.y);
                if (hc2Var.R(z77Var)) {
                    i = 10;
                } else {
                    i = 0;
                }
                this.f = min - pm.M(i + 64);
            }
            boolean q3 = hc2Var.q3();
            int i10 = this.f;
            if (q3) {
                compactAvatarColumnWidth = i10 - pm.M(52.0f);
                this.f = compactAvatarColumnWidth;
            } else {
                compactAvatarColumnWidth = i10 - hc2Var.getCompactAvatarColumnWidth();
                this.f = compactAvatarColumnWidth;
            }
            i9 = compactAvatarColumnWidth;
            f = 1.0f;
        }
        wg5 wg5Var = this.b;
        this.g = (int) ((wg5Var.d / 1000.0f) * f * i9);
        this.h = (int) (wg5Var.g * wg5Var.i);
        this.i = false;
        int M = pm.M(1.0f);
        int M2 = pm.M(4.0f);
        char c = 2;
        if (oia.U0 > 2) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        int M3 = pm.M(i2 - i3);
        int min2 = Math.min(pm.M(3.0f), M3);
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            r77 r77Var = null;
            if (i11 >= arrayList.size()) {
                break;
            }
            xg5 xg5Var = (xg5) arrayList.get(i11);
            wg5 wg5Var2 = this.b;
            char c2 = c;
            gfc gfcVar = xg5Var.J;
            boolean z7 = z6;
            ImageReceiver imageReceiver = xg5Var.f;
            if (gfcVar == null) {
                wg5Var2.getClass();
            } else {
                r77Var = (r77) wg5Var2.c.get(gfcVar);
            }
            if (r77Var == null) {
                z3 = z;
                z4 = z2;
                i4 = M;
            } else {
                float f4 = this.f;
                int i12 = (int) ((r77Var.o / f3) * f * f4);
                z3 = z;
                float f5 = r77Var.n;
                float f6 = this.b.i;
                int i13 = (int) (f5 * f6);
                int i14 = (int) (r77Var.f * f6);
                int i15 = (int) ((r77Var.e / f3) * f * f4);
                int i16 = r77Var.l;
                if ((i16 & 1) == 0) {
                    i12 += M;
                    i15 -= M;
                }
                if ((i16 & 4) == 0) {
                    i13 += M;
                    i14 -= M;
                }
                int i17 = i13;
                int i18 = i14;
                if ((i16 & 2) == 0) {
                    i15 -= M;
                }
                int i19 = i15;
                if ((i16 & 8) == 0) {
                    i18 -= M;
                }
                z4 = z2;
                int i20 = i18;
                xg5Var.a = i12;
                xg5Var.b = i17;
                i4 = M;
                xg5Var.c = i12 + i19;
                xg5Var.d = i17 + i20;
                imageReceiver.g0(i12, i17, i19, i20);
                int i21 = r77Var.l;
                int i22 = i21 & 4;
                if (i22 != 0 && (i21 & 1) != 0 && !z3) {
                    i5 = M3;
                } else {
                    i5 = M2;
                }
                if (i22 != 0 && (i21 & 2) != 0 && !z3) {
                    i6 = M3;
                } else {
                    i6 = M2;
                }
                int i23 = i21 & 8;
                if (i23 != 0 && (i21 & 1) != 0 && !z4) {
                    i7 = M3;
                } else {
                    i7 = M2;
                }
                if (i23 != 0 && (i21 & 2) != 0 && !z4) {
                    i8 = M3;
                } else {
                    i8 = M2;
                }
                if (!z4) {
                    if (z77Var.c4()) {
                        i8 = M2;
                    } else {
                        i7 = M2;
                    }
                }
                if (!z3 && hc2Var.H) {
                    if (z77Var.c4()) {
                        i6 = min2;
                    } else {
                        i5 = min2;
                    }
                }
                imageReceiver.p0(i5, i6, i8, i7);
                float[] fArr = xg5Var.s;
                float f7 = i5;
                fArr[1] = f7;
                fArr[z7 ? 1 : 0] = f7;
                float f8 = i6;
                fArr[3] = f8;
                fArr[c2] = f8;
                float f9 = i8;
                fArr[5] = f9;
                fArr[4] = f9;
                float f10 = i7;
                fArr[7] = f10;
                fArr[6] = f10;
                if (z77Var.B4()) {
                    xg5Var.b(3);
                }
                if (!this.i && !xg5Var.h) {
                    z5 = z7 ? 1 : 0;
                } else {
                    z5 = true;
                }
                this.i = z5;
            }
            i11++;
            f2 = f3;
            c = c2;
            z6 = z7 ? 1 : 0;
            z = z3;
            M = i4;
            z2 = z4;
        }
        boolean z8 = z6;
        if (this.i && (egcVar = (egc) z77Var.k.media) != null) {
            ore oreVar = new ore(n2b.j1(z8, rf6.H(',', "UnlockPaidContent", (int) egcVar.stars_amount), 0.7f, null), 14.0f, pm.o());
            this.q = oreVar;
            if (oreVar.c > this.g - pm.M(30.0f)) {
                this.q = new ore(n2b.j1(false, rf6.H(',', "UnlockPaidContentShort", (int) egcVar.stars_amount), 0.7f, null), 14.0f, pm.o());
            }
        }
    }
}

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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class xj5 {
    public int A;
    public int B;
    public boolean C;
    public final pd2 a;
    public vj5 b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public final sn j;
    public uh6 k;
    public final jza l;
    public int m;
    public final m61 n;
    public wj5 o;
    public boolean p;
    public mie q;
    public mie r;
    public long s;
    public Bitmap w;
    public Paint x;
    public int y;
    public int z;
    public final ArrayList c = new ArrayList();
    private Path t = new Path();
    private Path u = new Path();
    public final RectF v = new RectF();

    public xj5(pd2 pd2Var) {
        this.a = pd2Var;
        this.l = jza.e(pd2Var);
        this.j = new sn(pd2Var, 0L, 350L, i63.h);
        this.n = new m61(pd2Var);
    }

    public final boolean a() {
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!((wj5) obj).f.U0) {
                return false;
            }
        }
        return true;
    }

    public final void b(Canvas canvas) {
        ArrayList arrayList;
        pd2 pd2Var;
        RectF rectF;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        dc7 dc7Var;
        float f6;
        long[] jArr;
        aha ahaVar;
        boolean z;
        int a;
        int max;
        Canvas canvas2 = canvas;
        if (this.b != null) {
            boolean z2 = this.i;
            sn snVar = this.j;
            float e = snVar.e(z2);
            float e2 = snVar.e(this.i);
            pd2 pd2Var2 = this.a;
            dc7 messageObject = pd2Var2.getMessageObject();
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
                wj5 wj5Var = (wj5) arrayList.get(i);
                ImageReceiver imageReceiver = wj5Var.f;
                RadialProgress2 radialProgress2 = wj5Var.L;
                int i2 = this.d;
                int i3 = wj5Var.a;
                int i4 = this.e;
                int i5 = wj5Var.b;
                float f11 = e;
                float f12 = e2;
                imageReceiver.g0(i2 + i3, i4 + i5, wj5Var.c - i3, wj5Var.d - i5);
                imageReceiver.g(canvas2);
                if (imageReceiver.l() != null) {
                    imageReceiver.l().getClass();
                    if (!wj5Var.H && wj5Var.P != (max = Math.max(0, wj5Var.O))) {
                        wj5Var.P = max;
                        wj5Var.Q = new mie(nm.h0(max, true, false), 12.0f, null);
                    }
                }
                if (f12 > 0.0f) {
                    float min = Math.min(this.d + wj5Var.a, f7);
                    float min2 = Math.min(this.e + wj5Var.b, f10);
                    f8 = Math.max(this.d + wj5Var.c, f8);
                    f9 = Math.max(this.e + wj5Var.d, f9);
                    RectF rectF2 = nm.P;
                    int i6 = this.d;
                    int i7 = this.e;
                    rectF2.set(wj5Var.a + i6, wj5Var.b + i7, i6 + wj5Var.c, i7 + wj5Var.d);
                    this.u.addRoundRect(rectF2, wj5Var.s, Path.Direction.CW);
                    f7 = min;
                    f10 = min2;
                }
                radialProgress2.f(yle.We, yle.Xe, yle.Ye, yle.Ze);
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
                    oha B = oha.B(i8);
                    long[] t = zt5.z().t(wj5Var.K);
                    int j1 = messageObject.j1();
                    HashMap hashMap = B.a;
                    if (hashMap != null) {
                        Iterator it = hashMap.values().iterator();
                        aha ahaVar2 = null;
                        while (true) {
                            if (it.hasNext()) {
                                ArrayList arrayList2 = (ArrayList) it.next();
                                if (arrayList2 != null) {
                                    int size = arrayList2.size();
                                    dc7Var = messageObject;
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 < size) {
                                            Object obj = arrayList2.get(i9);
                                            int i10 = i9 + 1;
                                            aha ahaVar3 = (aha) obj;
                                            jArr = t;
                                            ArrayList arrayList3 = ahaVar3.z;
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
                                                    TLRPC.Message message = (TLRPC.Message) obj2;
                                                    if (message != null && message.id == j1) {
                                                        ahaVar2 = ahaVar3;
                                                        break;
                                                    }
                                                    size2 = i12;
                                                }
                                                if (ahaVar2 != null) {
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
                                    if (ahaVar2 != null) {
                                        break;
                                    }
                                    t = jArr;
                                    messageObject = dc7Var;
                                    f8 = f6;
                                }
                            } else {
                                dc7Var = messageObject;
                                jArr = t;
                                f6 = f8;
                                break;
                            }
                        }
                        ahaVar = ahaVar2;
                    } else {
                        dc7Var = messageObject;
                        jArr = t;
                        f6 = f8;
                        ahaVar = null;
                    }
                    if (ahaVar != null && i >= 0 && i < ahaVar.z.size()) {
                        j1 = ((TLRPC.Message) ahaVar.z.get(i)).id;
                    }
                    if (B.c.indexOfKey(j1) < 0 && B.d.indexOfKey(j1) < 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (jArr == null && z) {
                        radialProgress2.n(true, 1.0f);
                        if (wj5Var.y) {
                            a = 6;
                        } else {
                            a = wj5Var.a();
                        }
                        wj5Var.b(a);
                    }
                } else {
                    dc7Var = messageObject;
                    f6 = f8;
                    if (pg4.I(i8).V(wj5Var.x)) {
                        wj5Var.b(3);
                    } else {
                        wj5Var.b(wj5Var.a());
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
                messageObject = dc7Var;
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
                this.l.c(canvas, pd2Var2, i13, i14, 1.0f, pd2Var2.Fd);
                canvas2 = canvas;
                pd2Var = pd2Var2;
                canvas2.restore();
                canvas2.restore();
                pd2Var.invalidate();
            } else {
                pd2Var = pd2Var2;
            }
            int i15 = 0;
            while (true) {
                int size3 = arrayList.size();
                rectF = this.v;
                if (i15 >= size3) {
                    break;
                }
                wj5 wj5Var2 = (wj5) arrayList.get(i15);
                if (wj5Var2.Q != null) {
                    float M = nm.M(11.4f) + wj5Var2.Q.c;
                    float M2 = nm.M(17.0f);
                    float M3 = nm.M(5.0f);
                    float f22 = this.d + wj5Var2.a + M3;
                    float f23 = this.e + wj5Var2.b + M3;
                    rectF.set(f22, f23, M + f22, f23 + M2);
                    if (this.r == null || rectF.right <= ((this.d + this.g) - (nm.M(11.32f) + this.r.c)) - M3 || rectF.top > this.e + M3) {
                        this.t.rewind();
                        float f24 = M2 / 2.0f;
                        this.t.addRoundRect(rectF, f24, f24, Path.Direction.CW);
                        canvas2.save();
                        canvas2.clipPath(this.t);
                        f5 = f21;
                        d(canvas2, f5);
                        canvas2.drawColor(yle.q1(1.0f, 1073741824));
                        wj5Var2.Q.c(this.d + wj5Var2.a + M3 + nm.M(5.66f), f24 + this.e + wj5Var2.b + M3, 1.0f, -1, canvas2);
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
                float M4 = nm.M(28.0f) + this.q.c;
                float M5 = nm.M(32.0f);
                float f25 = this.d;
                float f26 = this.g;
                float x = oq1.x(f26, M4, 2.0f, f25);
                f = 5.66f;
                float f27 = this.e;
                f2 = 11.32f;
                float f28 = this.h;
                f3 = 5.0f;
                rectF.set(x, oq1.x(f28, M5, 2.0f, f27), sh4.x(f26, M4, 2.0f, f25), sh4.x(f28, M5, 2.0f, f27));
                this.t.rewind();
                float f29 = M5 / 2.0f;
                this.t.addRoundRect(rectF, f29, f29, Path.Direction.CW);
                canvas2.save();
                canvas2.scale(a2, a2, (this.g / 2.0f) + this.d, (this.h / 2.0f) + this.e);
                canvas2.save();
                canvas2.clipPath(this.t);
                f4 = f20;
                d(canvas2, f4);
                canvas2.drawColor(yle.q1(f4, 1342177280));
                this.q.c(nm.M(14.0f) + (((this.g / 2.0f) + this.d) - (M4 / 2.0f)), this.e + (this.h / 2.0f), f4, -1, canvas2);
                canvas2.restore();
                if (pd2Var.getDelegate() != null && pd2Var.getDelegate().p1(pd2Var, 5)) {
                    uh6 uh6Var = this.k;
                    if (uh6Var == null) {
                        uh6 uh6Var2 = new uh6();
                        this.k = uh6Var2;
                        uh6Var2.setCallback(pd2Var);
                        this.k.g(yle.q1(0.1f, -1), yle.q1(0.3f, -1), yle.q1(0.35f, -1), yle.q1(0.8f, -1));
                        uh6 uh6Var3 = this.k;
                        uh6Var3.D = true;
                        uh6Var3.x.setStrokeWidth(nm.O(1.25f));
                    } else if (uh6Var.c() || this.k.d()) {
                        uh6 uh6Var4 = this.k;
                        uh6Var4.b = -1L;
                        uh6Var4.c = -1L;
                    }
                } else {
                    uh6 uh6Var5 = this.k;
                    if (uh6Var5 != null && !uh6Var5.d() && !this.k.c()) {
                        this.k.a();
                    }
                }
                uh6 uh6Var6 = this.k;
                if (uh6Var6 != null) {
                    uh6Var6.e(rectF);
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
                float timeAlpha = pd2Var.getTimeAlpha() * (1.0f - f4);
                float M6 = nm.M(f2) + this.r.c;
                float M7 = nm.M(17.0f);
                float M8 = nm.M(f3);
                float f30 = this.d + this.g;
                float f31 = this.e + M8;
                rectF.set((f30 - M6) - M8, f31, f30 - M8, f31 + M7);
                this.t.rewind();
                float f32 = M7 / 2.0f;
                this.t.addRoundRect(rectF, f32, f32, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.t);
                canvas2.drawColor(yle.q1(timeAlpha, 1073741824));
                this.r.c(nm.M(f) + (((this.d + this.g) - M6) - M8), f32 + this.e + M8, timeAlpha, -1, canvas2);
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
            pd2 pd2Var = this.a;
            if (pd2Var.getMessageObject() != null) {
                i = pd2Var.getMessageObject().j1();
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
                wj5 wj5Var = (wj5) arrayList.get(i8);
                if (wj5Var.f.C() && wj5Var.f.m() != null) {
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
                    wj5 wj5Var2 = (wj5) arrayList.get(i10);
                    wj5Var2.f.g0(wj5Var2.a, wj5Var2.b, wj5Var2.c - i2, wj5Var2.d - i3);
                    wj5Var2.f.g(canvas2);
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

    public final wj5 e(float f, float f2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i < arrayList.size()) {
                if (((wj5) arrayList.get(i)).f.G(f, f2)) {
                    return (wj5) arrayList.get(i);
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
            jza jzaVar = this.l;
            if (jzaVar != null) {
                jzaVar.a(this.a);
            }
            int i = 0;
            while (true) {
                ArrayList arrayList = this.c;
                if (i < arrayList.size()) {
                    wj5 wj5Var = (wj5) arrayList.get(i);
                    if (wj5Var.R) {
                        wj5Var.R = false;
                        wj5Var.f.J();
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
        wj5 wj5Var;
        pd2 pd2Var;
        boolean z2;
        boolean z3;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            wj5 e = e(x, y);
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
            wj5 e2 = e(x, y);
            if (e2 != null) {
                RadialProgress2 radialProgress22 = e2.L;
                if (radialProgress22.i.q != 4 && radialProgress22.a.contains(x, y)) {
                    z = true;
                    wj5Var = this.o;
                    if (wj5Var != null && wj5Var == e2) {
                        pd2Var = this.a;
                        if (pd2Var.getDelegate() != null && motionEvent.getAction() == 1) {
                            dc7 messageObject = pd2Var.getMessageObject();
                            if (!this.p && z && e2.L.i.q == 3 && messageObject != null) {
                                if (messageObject.B4()) {
                                    oha.B(messageObject.K1).f(messageObject);
                                }
                            } else {
                                id2 delegate = pd2Var.getDelegate();
                                wj5 wj5Var2 = this.o;
                                ImageReceiver imageReceiver = wj5Var2.f;
                                whc whcVar = wj5Var2.J;
                                motionEvent.getX();
                                motionEvent.getY();
                                delegate.u(pd2Var, whcVar);
                            }
                        }
                    }
                    this.p = false;
                    this.o = null;
                }
            }
            z = false;
            wj5Var = this.o;
            if (wj5Var != null) {
                pd2Var = this.a;
                if (pd2Var.getDelegate() != null) {
                    dc7 messageObject2 = pd2Var.getMessageObject();
                    if (!this.p) {
                    }
                    id2 delegate2 = pd2Var.getDelegate();
                    wj5 wj5Var22 = this.o;
                    ImageReceiver imageReceiver2 = wj5Var22.f;
                    whc whcVar2 = wj5Var22.J;
                    motionEvent.getX();
                    motionEvent.getY();
                    delegate2.u(pd2Var, whcVar2);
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

    public final void h(defpackage.dc7 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xj5.h(dc7):void");
    }

    public final void i(dc7 dc7Var) {
        boolean z;
        boolean z2;
        int i;
        int compactAvatarColumnWidth;
        float f;
        int i2;
        int i3;
        TLRPC.TL_messageMediaPaidMedia tL_messageMediaPaidMedia;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z5;
        pd2 pd2Var = this.a;
        boolean z6 = false;
        if (pd2Var.Gb <= 0 && (!pd2Var.z1 || TextUtils.isEmpty(dc7Var.z))) {
            z = false;
        } else {
            z = true;
        }
        if ((pd2Var.z1 || TextUtils.isEmpty(dc7Var.z)) && pd2Var.R.p && !pd2Var.F7) {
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
            if (nm.S1()) {
                this.f = nm.S0() - nm.M(122.0f);
            } else {
                int min = Math.min(pd2Var.getParentWidth(), nm.q.y);
                if (pd2Var.U(dc7Var)) {
                    i = 10;
                } else {
                    i = 0;
                }
                this.f = min - nm.M(i + 64);
            }
            boolean q3 = pd2Var.q3();
            int i10 = this.f;
            if (q3) {
                compactAvatarColumnWidth = i10 - nm.M(52.0f);
                this.f = compactAvatarColumnWidth;
            } else {
                compactAvatarColumnWidth = i10 - pd2Var.getCompactAvatarColumnWidth();
                this.f = compactAvatarColumnWidth;
            }
            i9 = compactAvatarColumnWidth;
            f = 1.0f;
        }
        vj5 vj5Var = this.b;
        this.g = (int) ((vj5Var.d / 1000.0f) * f * i9);
        this.h = (int) (vj5Var.g * vj5Var.i);
        this.i = false;
        int M = nm.M(1.0f);
        int M2 = nm.M(4.0f);
        char c = 2;
        if (apa.U0 > 2) {
            i3 = 2;
        } else {
            i3 = 0;
        }
        int M3 = nm.M(i2 - i3);
        int min2 = Math.min(nm.M(3.0f), M3);
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            float f3 = f2;
            ub7 ub7Var = null;
            if (i11 >= arrayList.size()) {
                break;
            }
            wj5 wj5Var = (wj5) arrayList.get(i11);
            vj5 vj5Var2 = this.b;
            char c2 = c;
            whc whcVar = wj5Var.J;
            boolean z7 = z6;
            ImageReceiver imageReceiver = wj5Var.f;
            if (whcVar == null) {
                vj5Var2.getClass();
            } else {
                ub7Var = (ub7) vj5Var2.c.get(whcVar);
            }
            if (ub7Var == null) {
                z3 = z;
                z4 = z2;
                i4 = M;
            } else {
                float f4 = this.f;
                int i12 = (int) ((ub7Var.o / f3) * f * f4);
                z3 = z;
                float f5 = ub7Var.n;
                float f6 = this.b.i;
                int i13 = (int) (f5 * f6);
                int i14 = (int) (ub7Var.f * f6);
                int i15 = (int) ((ub7Var.e / f3) * f * f4);
                int i16 = ub7Var.l;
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
                wj5Var.a = i12;
                wj5Var.b = i17;
                i4 = M;
                wj5Var.c = i12 + i19;
                wj5Var.d = i17 + i20;
                imageReceiver.g0(i12, i17, i19, i20);
                int i21 = ub7Var.l;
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
                    if (dc7Var.c4()) {
                        i8 = M2;
                    } else {
                        i7 = M2;
                    }
                }
                if (!z3 && pd2Var.H) {
                    if (dc7Var.c4()) {
                        i6 = min2;
                    } else {
                        i5 = min2;
                    }
                }
                imageReceiver.p0(i5, i6, i8, i7);
                float[] fArr = wj5Var.s;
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
                if (dc7Var != null && dc7Var.B4()) {
                    wj5Var.b(3);
                }
                if (!this.i && !wj5Var.h) {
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
        if (this.i) {
            if (dc7Var == null) {
                tL_messageMediaPaidMedia = null;
            } else {
                tL_messageMediaPaidMedia = (TLRPC.TL_messageMediaPaidMedia) dc7Var.k.media;
            }
            if (tL_messageMediaPaidMedia != null) {
                mie mieVar = new mie(l9b.j1(z8, fj6.H(',', "UnlockPaidContent", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, nm.o());
                this.q = mieVar;
                if (mieVar.c > this.g - nm.M(30.0f)) {
                    this.q = new mie(l9b.j1(false, fj6.H(',', "UnlockPaidContentShort", (int) tL_messageMediaPaidMedia.stars_amount), 0.7f, null), 14.0f, nm.o());
                }
            }
        }
    }
}

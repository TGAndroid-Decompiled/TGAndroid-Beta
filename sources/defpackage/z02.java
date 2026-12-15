package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.SystemClock;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class z02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public es1 F;
    public de4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final hp1 f;
    public ne4 h;
    public final me4 n;
    public gw1 r;
    public bb7 s;
    public long w;
    public boolean x;
    public String y;

    public z02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new hp1(this, (byte) 20);
        this.n = new Object();
        this.a = hoa.c1;
    }

    public final void a(bb7 bb7Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        fe4 fe4Var;
        bb7 bb7Var2 = bb7Var;
        if (bb7Var2 != null && bb7.B0(bb7Var2.k) == this.w) {
            jArr = g(bb7Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = bb7Var2.k.grouped_id;
        boolean z2 = true;
        uo6 uo6Var = this.r.P6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < uo6Var.m(); i2++) {
            wa7 wa7Var = (wa7) uo6Var.n(i2);
            if (!wa7Var.d.isEmpty() && ((bb7) wa7Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(wa7Var));
            }
        }
        TLRPC.Chat M0 = mj7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        c01 c01Var = this.r.Kb;
        if (c01Var != null) {
            fe4Var = c01Var.a(i, j);
        } else {
            fe4Var = null;
        }
        he4 he4Var = new he4(j3, j2, i, str, str2, str4, fe4Var, ee4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            he4Var.k = this.w;
            he4Var.l = bb7Var2.f1();
        }
        if (!z) {
            bb7Var2 = null;
        }
        this.s = bb7Var2;
        ne4 ne4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        ne4Var.a(he4Var, equals, z2);
        ee4.c(this.r.getCurrentAccount(), he4Var, str3);
        h(100L);
    }

    public final void b(final bb7 bb7Var, String str) {
        boolean z;
        if (str != null && v11.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = mwe.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            me4 me4Var = this.n;
            if (str != null && str.equals(me4Var.a) && uptimeMillis - me4Var.b < 1000) {
                return;
            }
            me4Var.a = str;
            me4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = v11.C(Uri.parse(str)).toString();
                vj2 vj2Var = ee4.g;
                Runnable runnable = new Runnable(this) {
                    public final z02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(bb7Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(bb7Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                vj2Var.b = str;
                vj2Var.c = runnable;
            } else if ("external".equals(b)) {
                vj2 vj2Var2 = ee4.g;
                Runnable runnable2 = new Runnable(this) {
                    public final z02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(bb7Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(bb7Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                vj2Var2.b = str;
                vj2Var2.c = runnable2;
            } else {
                a(bb7Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(gw1 gw1Var, long j, ViewGroup viewGroup, es1 es1Var) {
        String str;
        this.r = gw1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = es1Var;
        this.h = new ne4(new wu3((byte) 23), new yd4(ee4.i(gw1Var.getCurrentAccount()), (byte) 0));
        boolean V = bf2.V(gw1Var.e);
        this.x = V;
        boolean z = gw1Var.v4;
        boolean v = tlc.v(gw1Var.h());
        if (j == glc.h(gw1Var.getCurrentAccount()).e()) {
            str = "saved";
        } else if (j > 0) {
            if (v) {
                str = "bot";
            } else {
                str = "chat";
            }
        } else if (V) {
            str = "channel";
        } else if (z) {
            str = "discussion";
        } else {
            str = "group";
        }
        this.y = str;
        if (!str.equals("saved")) {
            this.G = new de4(gw1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(wa7 wa7Var) {
        ArrayList arrayList = wa7Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((bb7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        fe4 fe4Var;
        float f;
        yd2 yd2Var;
        bb7 bb7Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long f1;
        wa7 wa7Var;
        yd2 yd2Var2;
        wa7 wa7Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        wa7 wa7Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        yd2 yd2Var3;
        long f12;
        if (this.E != null && this.F != null && this.G != null) {
            gw1 gw1Var = this.r;
            yd2 yd2Var4 = null;
            if (gw1Var.Kb != null) {
                int currentAccount = gw1Var.getCurrentAccount();
                gw1 gw1Var2 = this.r;
                c01 c01Var = gw1Var2.Kb;
                if (((HashMap) ee4.a.b).get(Integer.valueOf(currentAccount)) != gw1Var2 || ee4.c > c01Var.b) {
                    this.r.Kb = null;
                }
            }
            LongSparseArray longSparseArray2 = this.e;
            longSparseArray2.clear();
            int childCount = this.F.getChildCount();
            char c = 0;
            int i8 = 0;
            while (i8 < childCount) {
                View childAt = this.F.getChildAt(i8);
                if (childAt instanceof yd2) {
                    yd2Var = (yd2) childAt;
                } else {
                    yd2Var = yd2Var4;
                }
                if (yd2Var != null) {
                    bb7Var = yd2Var.getMessageObject();
                } else {
                    bb7Var = yd2Var4;
                }
                if (bb7Var != null && bb7.B0(bb7Var.k) == this.w) {
                    jArr = g(bb7Var);
                } else {
                    jArr = yd2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.E;
                    RectF rectF = this.d;
                    if (itc.c(childAt, viewGroup, rectF)) {
                        long j = bb7Var.k.grouped_id;
                        int i9 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        if (i9 != 0) {
                            view = childAt;
                            f1 = j;
                            f2 = 0.0f;
                            b = 1;
                        } else {
                            f2 = 0.0f;
                            view = childAt;
                            b = 1;
                            f1 = bb7Var.f1();
                        }
                        y02 y02Var = (y02) longSparseArray2.get(f1);
                        if (y02Var == null) {
                            if (i9 != 0) {
                                f12 = j;
                            } else {
                                f12 = bb7Var.f1();
                            }
                            y02 y02Var2 = new y02();
                            longSparseArray2.put(f12, y02Var2);
                            y02Var2.a.set(rectF);
                            y02Var2.c = j;
                            y02Var2.d = jArr[c];
                            y02Var2.e = bb7Var.f1();
                            y02Var = y02Var2;
                        }
                        HashMap hashMap = y02Var.j;
                        y02Var.a.union(rectF);
                        y02Var.f = (int) Math.min(y02Var.f, jArr[b]);
                        wa7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
                        ta7 currentPosition = yd2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (y02Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                uo6 uo6Var = this.r.P6;
                                int i10 = 0;
                                while (i10 < uo6Var.m()) {
                                    wa7 wa7Var4 = (wa7) uo6Var.n(i10);
                                    if (!arrayList.contains(wa7Var4) && !wa7Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        yd2Var3 = yd2Var;
                                        if (((bb7) wa7Var4.d.get(0)).k.grouped_id == y02Var.c) {
                                            arrayList.add(wa7Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        yd2Var3 = yd2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    yd2Var = yd2Var3;
                                }
                                i = childCount;
                                yd2Var2 = yd2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                y02Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new s01(this, b));
                                    y02Var.f = Math.min(y02Var.f, d((wa7) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((wa7) obj).e;
                                        int size2 = arrayList2.size();
                                        int i12 = 0;
                                        while (i12 < size2) {
                                            Object obj2 = arrayList2.get(i12);
                                            i12++;
                                            int i13 = size;
                                            float f7 = ((ta7) obj2).s;
                                            if (f7 > f2) {
                                                f6 = f7;
                                            }
                                            size = i13;
                                        }
                                    }
                                    int size3 = arrayList.size();
                                    int i14 = 0;
                                    while (i14 < size3) {
                                        Object obj3 = arrayList.get(i14);
                                        i14++;
                                        wa7 wa7Var5 = (wa7) obj3;
                                        int length = y02Var.i.length;
                                        hashMap.put(wa7Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = wa7Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            wa7Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(y02Var.i, length + 1);
                                            y02Var.i = copyOf;
                                            bb7 bb7Var2 = (bb7) wa7Var5.d.get(0);
                                            if (!bb7Var2.W2() && !bb7Var2.K3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize x = xf4.x(bb7Var2.p0, bm.a1(false), false, null, false);
                                                if (x != null && (i5 = x.w) > 0 && (i6 = x.h) > 0) {
                                                    f5 = Math.min(1.0f, (i6 * 0.98280096f) / i5);
                                                } else {
                                                    f5 = 1.0f;
                                                }
                                                f4 = f5 * f6;
                                            } else {
                                                fArr = copyOf;
                                                i4 = i8;
                                                f4 = 100.0f;
                                            }
                                            fArr[length] = f4;
                                        } else {
                                            i3 = size3;
                                            wa7Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            Object obj4 = arrayList3.get(i15);
                                            i15++;
                                            int i16 = ((ta7) obj4).d + length;
                                            float[] fArr2 = y02Var.i;
                                            int i17 = size4;
                                            if (i16 >= fArr2.length) {
                                                y02Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                            }
                                            size4 = i17;
                                        }
                                        int size5 = arrayList3.size();
                                        int i18 = 0;
                                        while (i18 < size5) {
                                            Object obj5 = arrayList3.get(i18);
                                            i18++;
                                            ta7 ta7Var = (ta7) obj5;
                                            int i19 = ta7Var.c;
                                            int i20 = size5;
                                            while (true) {
                                                if (i19 <= ta7Var.d) {
                                                    float[] fArr3 = y02Var.i;
                                                    int i21 = length + i19;
                                                    float f8 = fArr3[i21];
                                                    int i22 = i18;
                                                    float f9 = ta7Var.f;
                                                    float f10 = ta7Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i21] = Math.max(f8, (f10 * f9) / ((b4 - ta7Var.c) + 1));
                                                    i19++;
                                                    i18 = i22;
                                                }
                                            }
                                            size5 = i20;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = wa7Var3;
                                        i8 = i4;
                                    }
                                }
                                wa7Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                wa7Var = currentMessagesGroup;
                                i2 = i8;
                                yd2Var2 = yd2Var;
                            }
                            if (wa7Var != null) {
                                wa7Var2 = wa7Var;
                            } else {
                                int f13 = bb7Var.f1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        wa7 wa7Var6 = (wa7) it.next();
                                        ArrayList arrayList4 = wa7Var6.d;
                                        int size6 = arrayList4.size();
                                        int i23 = 0;
                                        while (i23 < size6) {
                                            Object obj6 = arrayList4.get(i23);
                                            i23++;
                                            if (((bb7) obj6).f1() == f13) {
                                                wa7Var2 = wa7Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        wa7Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (wa7Var2 != null) {
                                num = (Integer) hashMap.get(wa7Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || wa7Var2.e.isEmpty())) {
                                ImageReceiver photoImage = yd2Var2.getPhotoImage();
                                if (!wa7Var2.i && !bb7Var.W2() && !bb7Var.K3() && photoImage.O0 > f2 && photoImage.M0 >= f2 && photoImage.x() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.M0;
                                }
                                RectF rectF2 = y02Var.b;
                                float f14 = rectF.left;
                                float f15 = rectF.right;
                                if (z) {
                                    f3 = photoImage.O0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f14, f11, f15, f3);
                                int i24 = y02Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                y02Var.g = Math.min(i24, intValue + b2);
                                int i25 = y02Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                y02Var.h = Math.max(i25, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            yd2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                yd2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i26 = 0;
            while (i26 < longSparseArray2.size()) {
                y02 y02Var3 = (y02) longSparseArray2.valueAt(i26);
                int i27 = y02Var3.h;
                RectF rectF3 = y02Var3.a;
                if (i27 >= 0) {
                    float f16 = rectF3.top;
                    float f17 = rectF3.bottom;
                    RectF rectF4 = y02Var3.b;
                    float f18 = rectF4.top;
                    float f19 = rectF4.bottom;
                    float[] fArr4 = y02Var3.i;
                    int i28 = y02Var3.g;
                    longSparseArray = longSparseArray2;
                    float f20 = 0.0f;
                    float f21 = 0.0f;
                    float f22 = 0.0f;
                    for (int i29 = 0; i29 < fArr4.length; i29++) {
                        if (i29 < i28) {
                            f21 += fArr4[i29];
                        } else if (i29 > i27) {
                            f22 += fArr4[i29];
                        } else {
                            f20 += fArr4[i29];
                        }
                    }
                    if (f20 > 0.0f) {
                        f = (f19 - f18) / f20;
                    } else {
                        f = 0.0f;
                    }
                    float[] fArr5 = {Math.min(f16, f18 - (f21 * f)), Math.max(f17, (f22 * f) + f19)};
                    rectF3.top = fArr5[0];
                    rectF3.bottom = fArr5[1];
                } else {
                    longSparseArray = longSparseArray2;
                }
                long j2 = y02Var3.d;
                int i30 = y02Var3.f;
                long j3 = y02Var3.c;
                float f23 = rectF3.top;
                float f24 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f25 = rectF5.top;
                float f26 = rectF5.bottom;
                c01 c01Var2 = this.r.Kb;
                if (c01Var2 != null) {
                    fe4Var = c01Var2.a(i30, j3);
                } else {
                    fe4Var = null;
                }
                ge4 a = mwe.a(j2, i30, j3, f23, f24, f25, f26, fe4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = y02Var3.e;
                    }
                    arrayList5.add(a);
                }
                i26++;
                longSparseArray2 = longSparseArray;
            }
            this.G.a.d(arrayList5);
            if (this.a) {
                invalidate();
            }
        }
    }

    public final void f() {
        de4 de4Var = this.G;
        if (de4Var != null) {
            de4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.bb7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z02.g(bb7):long[]");
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        bm.g3(this.f, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.J = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
        this.J.addOnGlobalLayoutListener(this);
        this.J.addOnScrollChangedListener(this);
        h(100L);
    }

    @Override
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.J;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.J.removeOnPreDrawListener(this);
            this.J.removeOnGlobalLayoutListener(this);
            this.J.removeOnScrollChangedListener(this);
        }
        this.J = null;
        bm.r(this.f);
        this.I = false;
        de4 de4Var = this.G;
        if (de4Var != null) {
            de4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, eyb.Am);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((y02) longSparseArray.valueAt(i)).a, eyb.Bm);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final void onGlobalLayout() {
        this.H = true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = this.b;
        this.c.set(rectF.left, rectF.top, getMeasuredWidth() - rectF.right, getMeasuredHeight() - rectF.bottom);
    }

    @Override
    public final boolean onPreDraw() {
        if (this.H) {
            e();
            this.H = false;
            if (this.e.size() > 0) {
                h(100L);
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void onScrollChanged() {
        this.H = true;
    }
}

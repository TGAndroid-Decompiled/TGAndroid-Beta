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
public final class y02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public cs1 F;
    public jd4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final hp1 f;
    public td4 h;
    public final sd4 n;
    public gw1 r;
    public k97 s;
    public long w;
    public boolean x;
    public String y;

    public y02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new hp1(this, (byte) 20);
        this.n = new Object();
        this.a = fma.b1;
    }

    public final void a(k97 k97Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        ld4 ld4Var;
        k97 k97Var2 = k97Var;
        if (k97Var2 != null && k97.B0(k97Var2.k) == this.w) {
            jArr = g(k97Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = k97Var2.k.grouped_id;
        boolean z2 = true;
        qm6 qm6Var = this.r.P6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < qm6Var.m(); i2++) {
            f97 f97Var = (f97) qm6Var.n(i2);
            if (!f97Var.d.isEmpty() && ((k97) f97Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(f97Var));
            }
        }
        TLRPC.Chat M0 = qh7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        xz0 xz0Var = this.r.Hb;
        if (xz0Var != null) {
            ld4Var = xz0Var.a(i, j);
        } else {
            ld4Var = null;
        }
        nd4 nd4Var = new nd4(j3, j2, i, str, str2, str4, ld4Var, kd4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            nd4Var.k = this.w;
            nd4Var.l = k97Var2.f1();
        }
        if (!z) {
            k97Var2 = null;
        }
        this.s = k97Var2;
        td4 td4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        td4Var.a(nd4Var, equals, z2);
        kd4.c(this.r.getCurrentAccount(), nd4Var, str3);
        h(100L);
    }

    public final void b(final k97 k97Var, String str) {
        boolean z;
        if (str != null && q11.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = ste.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            sd4 sd4Var = this.n;
            if (str != null && str.equals(sd4Var.a) && uptimeMillis - sd4Var.b < 1000) {
                return;
            }
            sd4Var.a = str;
            sd4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = q11.C(Uri.parse(str)).toString();
                fj2 fj2Var = kd4.g;
                Runnable runnable = new Runnable(this) {
                    public final y02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(k97Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(k97Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                fj2Var.b = str;
                fj2Var.c = runnable;
            } else if ("external".equals(b)) {
                fj2 fj2Var2 = kd4.g;
                Runnable runnable2 = new Runnable(this) {
                    public final y02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(k97Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(k97Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                fj2Var2.b = str;
                fj2Var2.c = runnable2;
            } else {
                a(k97Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(gw1 gw1Var, long j, ViewGroup viewGroup, cs1 cs1Var) {
        String str;
        this.r = gw1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = cs1Var;
        this.h = new td4(new du3((byte) 23), new ed4(kd4.i(gw1Var.getCurrentAccount()), (byte) 0));
        boolean V = se2.V(gw1Var.e);
        this.x = V;
        boolean z = gw1Var.v4;
        boolean v = ijc.v(gw1Var.i());
        if (j == uic.h(gw1Var.getCurrentAccount()).e()) {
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
            this.G = new jd4(gw1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(f97 f97Var) {
        ArrayList arrayList = f97Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((k97) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        ld4 ld4Var;
        float f;
        qd2 qd2Var;
        k97 k97Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long f1;
        f97 f97Var;
        qd2 qd2Var2;
        f97 f97Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        f97 f97Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        qd2 qd2Var3;
        long f12;
        if (this.E != null && this.F != null && this.G != null) {
            gw1 gw1Var = this.r;
            qd2 qd2Var4 = null;
            if (gw1Var.Hb != null) {
                int currentAccount = gw1Var.getCurrentAccount();
                gw1 gw1Var2 = this.r;
                xz0 xz0Var = gw1Var2.Hb;
                if (kd4.a.a.get(Integer.valueOf(currentAccount)) != gw1Var2 || kd4.c > xz0Var.b) {
                    this.r.Hb = null;
                }
            }
            LongSparseArray longSparseArray2 = this.e;
            longSparseArray2.clear();
            int childCount = this.F.getChildCount();
            char c = 0;
            int i8 = 0;
            while (i8 < childCount) {
                View childAt = this.F.getChildAt(i8);
                if (childAt instanceof qd2) {
                    qd2Var = (qd2) childAt;
                } else {
                    qd2Var = qd2Var4;
                }
                if (qd2Var != null) {
                    k97Var = qd2Var.getMessageObject();
                } else {
                    k97Var = qd2Var4;
                }
                if (k97Var != null && k97.B0(k97Var.k) == this.w) {
                    jArr = g(k97Var);
                } else {
                    jArr = qd2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.E;
                    RectF rectF = this.d;
                    if (wqc.c(childAt, viewGroup, rectF)) {
                        long j = k97Var.k.grouped_id;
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
                            f1 = k97Var.f1();
                        }
                        x02 x02Var = (x02) longSparseArray2.get(f1);
                        if (x02Var == null) {
                            if (i9 != 0) {
                                f12 = j;
                            } else {
                                f12 = k97Var.f1();
                            }
                            x02 x02Var2 = new x02();
                            longSparseArray2.put(f12, x02Var2);
                            x02Var2.a.set(rectF);
                            x02Var2.c = j;
                            x02Var2.d = jArr[c];
                            x02Var2.e = k97Var.f1();
                            x02Var = x02Var2;
                        }
                        HashMap hashMap = x02Var.j;
                        x02Var.a.union(rectF);
                        x02Var.f = (int) Math.min(x02Var.f, jArr[b]);
                        f97 currentMessagesGroup = qd2Var.getCurrentMessagesGroup();
                        c97 currentPosition = qd2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (x02Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                qm6 qm6Var = this.r.P6;
                                int i10 = 0;
                                while (i10 < qm6Var.m()) {
                                    f97 f97Var4 = (f97) qm6Var.n(i10);
                                    if (!arrayList.contains(f97Var4) && !f97Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        qd2Var3 = qd2Var;
                                        if (((k97) f97Var4.d.get(0)).k.grouped_id == x02Var.c) {
                                            arrayList.add(f97Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        qd2Var3 = qd2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    qd2Var = qd2Var3;
                                }
                                i = childCount;
                                qd2Var2 = qd2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                x02Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new n01(this, b));
                                    x02Var.f = Math.min(x02Var.f, d((f97) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((f97) obj).e;
                                        int size2 = arrayList2.size();
                                        int i12 = 0;
                                        while (i12 < size2) {
                                            Object obj2 = arrayList2.get(i12);
                                            i12++;
                                            int i13 = size;
                                            float f7 = ((c97) obj2).s;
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
                                        f97 f97Var5 = (f97) obj3;
                                        int length = x02Var.i.length;
                                        hashMap.put(f97Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = f97Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            f97Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(x02Var.i, length + 1);
                                            x02Var.i = copyOf;
                                            k97 k97Var2 = (k97) f97Var5.d.get(0);
                                            if (!k97Var2.V2() && !k97Var2.J3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize x = df4.x(k97Var2.p0, ul.Z0(false), false, null, false);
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
                                            f97Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            Object obj4 = arrayList3.get(i15);
                                            i15++;
                                            int i16 = ((c97) obj4).d + length;
                                            float[] fArr2 = x02Var.i;
                                            int i17 = size4;
                                            if (i16 >= fArr2.length) {
                                                x02Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                            }
                                            size4 = i17;
                                        }
                                        int size5 = arrayList3.size();
                                        int i18 = 0;
                                        while (i18 < size5) {
                                            Object obj5 = arrayList3.get(i18);
                                            i18++;
                                            c97 c97Var = (c97) obj5;
                                            int i19 = c97Var.c;
                                            int i20 = size5;
                                            while (true) {
                                                if (i19 <= c97Var.d) {
                                                    float[] fArr3 = x02Var.i;
                                                    int i21 = length + i19;
                                                    float f8 = fArr3[i21];
                                                    int i22 = i18;
                                                    float f9 = c97Var.f;
                                                    float f10 = c97Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i21] = Math.max(f8, (f10 * f9) / ((b4 - c97Var.c) + 1));
                                                    i19++;
                                                    i18 = i22;
                                                }
                                            }
                                            size5 = i20;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = f97Var3;
                                        i8 = i4;
                                    }
                                }
                                f97Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                f97Var = currentMessagesGroup;
                                i2 = i8;
                                qd2Var2 = qd2Var;
                            }
                            if (f97Var != null) {
                                f97Var2 = f97Var;
                            } else {
                                int f13 = k97Var.f1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        f97 f97Var6 = (f97) it.next();
                                        ArrayList arrayList4 = f97Var6.d;
                                        int size6 = arrayList4.size();
                                        int i23 = 0;
                                        while (i23 < size6) {
                                            Object obj6 = arrayList4.get(i23);
                                            i23++;
                                            if (((k97) obj6).f1() == f13) {
                                                f97Var2 = f97Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        f97Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (f97Var2 != null) {
                                num = (Integer) hashMap.get(f97Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || f97Var2.e.isEmpty())) {
                                ImageReceiver photoImage = qd2Var2.getPhotoImage();
                                if (!f97Var2.i && !k97Var.V2() && !k97Var.J3() && photoImage.O0 > f2 && photoImage.M0 >= f2 && photoImage.x() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.M0;
                                }
                                RectF rectF2 = x02Var.b;
                                float f14 = rectF.left;
                                float f15 = rectF.right;
                                if (z) {
                                    f3 = photoImage.O0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f14, f11, f15, f3);
                                int i24 = x02Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                x02Var.g = Math.min(i24, intValue + b2);
                                int i25 = x02Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                x02Var.h = Math.max(i25, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            qd2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                qd2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i26 = 0;
            while (i26 < longSparseArray2.size()) {
                x02 x02Var3 = (x02) longSparseArray2.valueAt(i26);
                int i27 = x02Var3.h;
                RectF rectF3 = x02Var3.a;
                if (i27 >= 0) {
                    float f16 = rectF3.top;
                    float f17 = rectF3.bottom;
                    RectF rectF4 = x02Var3.b;
                    float f18 = rectF4.top;
                    float f19 = rectF4.bottom;
                    float[] fArr4 = x02Var3.i;
                    int i28 = x02Var3.g;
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
                long j2 = x02Var3.d;
                int i30 = x02Var3.f;
                long j3 = x02Var3.c;
                float f23 = rectF3.top;
                float f24 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f25 = rectF5.top;
                float f26 = rectF5.bottom;
                xz0 xz0Var2 = this.r.Hb;
                if (xz0Var2 != null) {
                    ld4Var = xz0Var2.a(i30, j3);
                } else {
                    ld4Var = null;
                }
                md4 a = ste.a(j2, i30, j3, f23, f24, f25, f26, ld4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = x02Var3.e;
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
        jd4 jd4Var = this.G;
        if (jd4Var != null) {
            jd4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.k97 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y02.g(k97):long[]");
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        ul.f3(this.f, j);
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
        ul.r(this.f);
        this.I = false;
        jd4 jd4Var = this.G;
        if (jd4Var != null) {
            jd4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, svb.Gm);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((x02) longSparseArray.valueAt(i)).a, svb.Hm);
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

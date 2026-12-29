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
public final class x02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup H;
    public es1 I;
    public ue4 J;
    public boolean K;
    public boolean L;
    public ViewTreeObserver M;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final jp1 f;
    public ff4 h;
    public final ef4 n;
    public yv1 r;
    public dc7 s;
    public long w;
    public boolean x;
    public String y;

    public x02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new jp1(this, (byte) 22);
        this.n = new Object();
        this.a = apa.c1;
    }

    public final void a(dc7 dc7Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        we4 we4Var;
        dc7 dc7Var2 = dc7Var;
        if (dc7Var2 != null && dc7.E0(dc7Var2.k) == this.w) {
            jArr = g(dc7Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = dc7Var2.k.grouped_id;
        boolean z2 = true;
        sp6 sp6Var = this.r.U6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < sp6Var.m(); i2++) {
            xb7 xb7Var = (xb7) sp6Var.n(i2);
            if (!xb7Var.d.isEmpty() && ((dc7) xb7Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(xb7Var));
            }
        }
        bxb O0 = mk7.w1(this.r.getCurrentAccount()).O0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (O0 != null && !O0.min) {
            j2 = O0.access_hash;
        }
        String str4 = this.y;
        j01 j01Var = this.r.Rb;
        if (j01Var != null) {
            we4Var = j01Var.a(i, j);
        } else {
            we4Var = null;
        }
        ye4 ye4Var = new ye4(j3, j2, i, str, str2, str4, we4Var, ve4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            ye4Var.k = this.w;
            ye4Var.l = dc7Var2.j1();
        }
        if (!z) {
            dc7Var2 = null;
        }
        this.s = dc7Var2;
        ff4 ff4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.D0() || !PhotoViewer.s0().W0())) {
            z2 = false;
        }
        ff4Var.a(ye4Var, equals, z2);
        ve4.c(this.r.getCurrentAccount(), ye4Var, str3);
        h(100L);
    }

    public final void b(final dc7 dc7Var, String str) {
        boolean z;
        if (str != null && f21.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = koh.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            ef4 ef4Var = this.n;
            if (str != null && str.equals(ef4Var.a) && uptimeMillis - ef4Var.b < 1000) {
                return;
            }
            ef4Var.a = str;
            ef4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = f21.C(Uri.parse(str)).toString();
                ey3 ey3Var = ve4.h;
                Runnable runnable = new Runnable(this) {
                    public final x02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(dc7Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(dc7Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                ey3Var.b = str;
                ey3Var.c = runnable;
            } else if ("external".equals(b)) {
                ey3 ey3Var2 = ve4.h;
                Runnable runnable2 = new Runnable(this) {
                    public final x02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(dc7Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(dc7Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                ey3Var2.b = str;
                ey3Var2.c = runnable2;
            } else {
                a(dc7Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(yv1 yv1Var, long j, ViewGroup viewGroup, es1 es1Var) {
        String str;
        this.r = yv1Var;
        this.w = j;
        this.H = viewGroup;
        this.I = es1Var;
        this.h = new ff4(new bs3((byte) 27), new ld3(ve4.i(yv1Var.getCurrentAccount()), (byte) 1));
        boolean V = qe2.V(yv1Var.e);
        this.x = V;
        boolean z = yv1Var.z4;
        boolean v = faf.v(yv1Var.i());
        if (j == t9f.h(yv1Var.getCurrentAccount()).e()) {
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
            this.J = new ue4(yv1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(xb7 xb7Var) {
        ArrayList arrayList = xb7Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((dc7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        we4 we4Var;
        float f;
        pd2 pd2Var;
        dc7 dc7Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long j1;
        xb7 xb7Var;
        pd2 pd2Var2;
        xb7 xb7Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        xb7 xb7Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        pd2 pd2Var3;
        long j12;
        if (this.H != null && this.I != null && this.J != null) {
            yv1 yv1Var = this.r;
            pd2 pd2Var4 = null;
            if (yv1Var.Rb != null) {
                int currentAccount = yv1Var.getCurrentAccount();
                yv1 yv1Var2 = this.r;
                j01 j01Var = yv1Var2.Rb;
                if (ve4.a.a.get(Integer.valueOf(currentAccount)) != yv1Var2 || ve4.c > j01Var.b) {
                    this.r.Rb = null;
                }
            }
            LongSparseArray longSparseArray2 = this.e;
            longSparseArray2.clear();
            int childCount = this.I.getChildCount();
            char c = 0;
            int i8 = 0;
            while (i8 < childCount) {
                View childAt = this.I.getChildAt(i8);
                if (childAt instanceof pd2) {
                    pd2Var = (pd2) childAt;
                } else {
                    pd2Var = pd2Var4;
                }
                if (pd2Var != null) {
                    dc7Var = pd2Var.getMessageObject();
                } else {
                    dc7Var = pd2Var4;
                }
                if (dc7Var != null && dc7.E0(dc7Var.k) == this.w) {
                    jArr = g(dc7Var);
                } else {
                    jArr = pd2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.H;
                    RectF rectF = this.d;
                    if (tjf.c(childAt, viewGroup, rectF)) {
                        long j = dc7Var.k.grouped_id;
                        int i9 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        if (i9 != 0) {
                            view = childAt;
                            j1 = j;
                            f2 = 0.0f;
                            b = 1;
                        } else {
                            f2 = 0.0f;
                            view = childAt;
                            b = 1;
                            j1 = dc7Var.j1();
                        }
                        w02 w02Var = (w02) longSparseArray2.get(j1);
                        if (w02Var == null) {
                            if (i9 != 0) {
                                j12 = j;
                            } else {
                                j12 = dc7Var.j1();
                            }
                            w02 w02Var2 = new w02();
                            longSparseArray2.put(j12, w02Var2);
                            w02Var2.a.set(rectF);
                            w02Var2.c = j;
                            w02Var2.d = jArr[c];
                            w02Var2.e = dc7Var.j1();
                            w02Var = w02Var2;
                        }
                        HashMap hashMap = w02Var.j;
                        w02Var.a.union(rectF);
                        w02Var.f = (int) Math.min(w02Var.f, jArr[b]);
                        xb7 currentMessagesGroup = pd2Var.getCurrentMessagesGroup();
                        ub7 currentPosition = pd2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (w02Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                sp6 sp6Var = this.r.U6;
                                int i10 = 0;
                                while (i10 < sp6Var.m()) {
                                    xb7 xb7Var4 = (xb7) sp6Var.n(i10);
                                    if (!arrayList.contains(xb7Var4) && !xb7Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        pd2Var3 = pd2Var;
                                        if (((dc7) xb7Var4.d.get(0)).k.grouped_id == w02Var.c) {
                                            arrayList.add(xb7Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        pd2Var3 = pd2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    pd2Var = pd2Var3;
                                }
                                i = childCount;
                                pd2Var2 = pd2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                w02Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new b11(this, b));
                                    w02Var.f = Math.min(w02Var.f, d((xb7) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((xb7) obj).e;
                                        int size2 = arrayList2.size();
                                        int i12 = 0;
                                        while (i12 < size2) {
                                            Object obj2 = arrayList2.get(i12);
                                            i12++;
                                            int i13 = size;
                                            float f7 = ((ub7) obj2).s;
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
                                        xb7 xb7Var5 = (xb7) obj3;
                                        int length = w02Var.i.length;
                                        hashMap.put(xb7Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = xb7Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            xb7Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(w02Var.i, length + 1);
                                            w02Var.i = copyOf;
                                            dc7 dc7Var2 = (dc7) xb7Var5.d.get(0);
                                            if (!dc7Var2.i3() && !dc7Var2.W3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize y = pg4.y(dc7Var2.p0, nm.b1(false), false, null, false);
                                                if (y != null && (i5 = y.w) > 0 && (i6 = y.h) > 0) {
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
                                            xb7Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            Object obj4 = arrayList3.get(i15);
                                            i15++;
                                            int i16 = ((ub7) obj4).d + length;
                                            float[] fArr2 = w02Var.i;
                                            int i17 = size4;
                                            if (i16 >= fArr2.length) {
                                                w02Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                            }
                                            size4 = i17;
                                        }
                                        int size5 = arrayList3.size();
                                        int i18 = 0;
                                        while (i18 < size5) {
                                            Object obj5 = arrayList3.get(i18);
                                            i18++;
                                            ub7 ub7Var = (ub7) obj5;
                                            int i19 = ub7Var.c;
                                            int i20 = size5;
                                            while (true) {
                                                if (i19 <= ub7Var.d) {
                                                    float[] fArr3 = w02Var.i;
                                                    int i21 = length + i19;
                                                    float f8 = fArr3[i21];
                                                    int i22 = i18;
                                                    float f9 = ub7Var.f;
                                                    float f10 = ub7Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i21] = Math.max(f8, (f10 * f9) / ((b4 - ub7Var.c) + 1));
                                                    i19++;
                                                    i18 = i22;
                                                }
                                            }
                                            size5 = i20;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = xb7Var3;
                                        i8 = i4;
                                    }
                                }
                                xb7Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                xb7Var = currentMessagesGroup;
                                i2 = i8;
                                pd2Var2 = pd2Var;
                            }
                            if (xb7Var != null) {
                                xb7Var2 = xb7Var;
                            } else {
                                int j13 = dc7Var.j1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        xb7 xb7Var6 = (xb7) it.next();
                                        ArrayList arrayList4 = xb7Var6.d;
                                        int size6 = arrayList4.size();
                                        int i23 = 0;
                                        while (i23 < size6) {
                                            Object obj6 = arrayList4.get(i23);
                                            i23++;
                                            if (((dc7) obj6).j1() == j13) {
                                                xb7Var2 = xb7Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        xb7Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (xb7Var2 != null) {
                                num = (Integer) hashMap.get(xb7Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || xb7Var2.e.isEmpty())) {
                                ImageReceiver photoImage = pd2Var2.getPhotoImage();
                                if (!xb7Var2.i && !dc7Var.i3() && !dc7Var.W3() && photoImage.R0 > f2 && photoImage.P0 >= f2 && photoImage.w() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.P0;
                                }
                                RectF rectF2 = w02Var.b;
                                float f12 = rectF.left;
                                float f13 = rectF.right;
                                if (z) {
                                    f3 = photoImage.R0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f12, f11, f13, f3);
                                int i24 = w02Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                w02Var.g = Math.min(i24, intValue + b2);
                                int i25 = w02Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                w02Var.h = Math.max(i25, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            pd2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                pd2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i26 = 0;
            while (i26 < longSparseArray2.size()) {
                w02 w02Var3 = (w02) longSparseArray2.valueAt(i26);
                int i27 = w02Var3.h;
                RectF rectF3 = w02Var3.a;
                if (i27 >= 0) {
                    float f14 = rectF3.top;
                    float f15 = rectF3.bottom;
                    RectF rectF4 = w02Var3.b;
                    float f16 = rectF4.top;
                    float f17 = rectF4.bottom;
                    float[] fArr4 = w02Var3.i;
                    int i28 = w02Var3.g;
                    longSparseArray = longSparseArray2;
                    float f18 = 0.0f;
                    float f19 = 0.0f;
                    float f20 = 0.0f;
                    for (int i29 = 0; i29 < fArr4.length; i29++) {
                        if (i29 < i28) {
                            f19 += fArr4[i29];
                        } else if (i29 > i27) {
                            f20 += fArr4[i29];
                        } else {
                            f18 += fArr4[i29];
                        }
                    }
                    if (f18 > 0.0f) {
                        f = (f17 - f16) / f18;
                    } else {
                        f = 0.0f;
                    }
                    float[] fArr5 = {Math.min(f14, f16 - (f19 * f)), Math.max(f15, (f20 * f) + f17)};
                    rectF3.top = fArr5[0];
                    rectF3.bottom = fArr5[1];
                } else {
                    longSparseArray = longSparseArray2;
                }
                long j2 = w02Var3.d;
                int i30 = w02Var3.f;
                long j3 = w02Var3.c;
                float f21 = rectF3.top;
                float f22 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f23 = rectF5.top;
                float f24 = rectF5.bottom;
                j01 j01Var2 = this.r.Rb;
                if (j01Var2 != null) {
                    we4Var = j01Var2.a(i30, j3);
                } else {
                    we4Var = null;
                }
                xe4 a = koh.a(j2, i30, j3, f21, f22, f23, f24, we4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = w02Var3.e;
                    }
                    arrayList5.add(a);
                }
                i26++;
                longSparseArray2 = longSparseArray;
            }
            this.J.a.d(arrayList5);
            if (this.a) {
                invalidate();
            }
        }
    }

    public final void f() {
        ue4 ue4Var = this.J;
        if (ue4Var != null) {
            ue4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.dc7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x02.g(dc7):long[]");
    }

    public final void h(long j) {
        if (this.L) {
            return;
        }
        this.L = true;
        nm.i3(this.f, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        this.M = viewTreeObserver;
        viewTreeObserver.addOnPreDrawListener(this);
        this.M.addOnGlobalLayoutListener(this);
        this.M.addOnScrollChangedListener(this);
        h(100L);
    }

    @Override
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver = this.M;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.M.removeOnPreDrawListener(this);
            this.M.removeOnGlobalLayoutListener(this);
            this.M.removeOnScrollChangedListener(this);
        }
        this.M = null;
        nm.r(this.f);
        this.L = false;
        ue4 ue4Var = this.J;
        if (ue4Var != null) {
            ue4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, yle.Am);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((w02) longSparseArray.valueAt(i)).a, yle.Bm);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final void onGlobalLayout() {
        this.K = true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        RectF rectF = this.b;
        this.c.set(rectF.left, rectF.top, getMeasuredWidth() - rectF.right, getMeasuredHeight() - rectF.bottom);
    }

    @Override
    public final boolean onPreDraw() {
        if (this.K) {
            e();
            this.K = false;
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
        this.K = true;
    }
}

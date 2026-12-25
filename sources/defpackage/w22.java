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
public final class w22 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup H;
    public tt1 I;
    public ri4 J;
    public boolean K;
    public boolean L;
    public ViewTreeObserver M;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final xq1 f;
    public cj4 h;
    public final bj4 n;
    public wx1 r;
    public qh7 s;
    public long w;
    public boolean x;
    public String y;

    public w22(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new xq1(this, (byte) 22);
        this.n = new Object();
        this.a = xwa.c1;
    }

    public final void a(qh7 qh7Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        ti4 ti4Var;
        qh7 qh7Var2 = qh7Var;
        if (qh7Var2 != null && qh7.E0(qh7Var2.k) == this.w) {
            jArr = g(qh7Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = qh7Var2.k.grouped_id;
        boolean z2 = true;
        jv6 jv6Var = this.r.T6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < jv6Var.m(); i2++) {
            lh7 lh7Var = (lh7) jv6Var.n(i2);
            if (!lh7Var.d.isEmpty() && ((qh7) lh7Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(lh7Var));
            }
        }
        TLRPC.Chat O0 = cq7.w1(this.r.getCurrentAccount()).O0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (O0 != null && !O0.min) {
            j2 = O0.access_hash;
        }
        String str4 = this.y;
        p11 p11Var = this.r.Qb;
        if (p11Var != null) {
            ti4Var = p11Var.a(i, j);
        } else {
            ti4Var = null;
        }
        vi4 vi4Var = new vi4(j3, j2, i, str, str2, str4, ti4Var, si4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            vi4Var.k = this.w;
            vi4Var.l = qh7Var2.i1();
        }
        if (!z) {
            qh7Var2 = null;
        }
        this.s = qh7Var2;
        cj4 cj4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.D0() || !PhotoViewer.r0().W0())) {
            z2 = false;
        }
        cj4Var.a(vi4Var, equals, z2);
        si4.c(this.r.getCurrentAccount(), vi4Var, str3);
        h(100L);
    }

    public final void b(final qh7 qh7Var, String str) {
        boolean z;
        if (str != null && k31.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = h9f.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            bj4 bj4Var = this.n;
            if (str != null && str.equals(bj4Var.a) && uptimeMillis - bj4Var.b < 1000) {
                return;
            }
            bj4Var.a = str;
            bj4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = k31.C(Uri.parse(str)).toString();
                yi4 yi4Var = si4.h;
                Runnable runnable = new Runnable(this) {
                    public final w22 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(qh7Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(qh7Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                yi4Var.b = str;
                yi4Var.c = runnable;
            } else if ("external".equals(b)) {
                yi4 yi4Var2 = si4.h;
                Runnable runnable2 = new Runnable(this) {
                    public final w22 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(qh7Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(qh7Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                yi4Var2.b = str;
                yi4Var2.c = runnable2;
            } else {
                a(qh7Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(wx1 wx1Var, long j, ViewGroup viewGroup, tt1 tt1Var) {
        String str;
        this.r = wx1Var;
        this.w = j;
        this.H = viewGroup;
        this.I = tt1Var;
        this.h = new cj4(new fv3((byte) 28), new ng3(si4.i(wx1Var.getCurrentAccount()), (byte) 1));
        boolean V = fh2.V(wx1Var.e);
        this.x = V;
        boolean z = wx1Var.z4;
        boolean v = lvc.v(wx1Var.j());
        if (j == yuc.h(wx1Var.getCurrentAccount()).e()) {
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
            this.J = new ri4(wx1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(lh7 lh7Var) {
        ArrayList arrayList = lh7Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((qh7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        ti4 ti4Var;
        float f;
        dg2 dg2Var;
        qh7 qh7Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long i1;
        lh7 lh7Var;
        dg2 dg2Var2;
        lh7 lh7Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        lh7 lh7Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        dg2 dg2Var3;
        long i12;
        if (this.H != null && this.I != null && this.J != null) {
            wx1 wx1Var = this.r;
            dg2 dg2Var4 = null;
            if (wx1Var.Qb != null) {
                int currentAccount = wx1Var.getCurrentAccount();
                wx1 wx1Var2 = this.r;
                p11 p11Var = wx1Var2.Qb;
                if (((HashMap) si4.a.a).get(Integer.valueOf(currentAccount)) != wx1Var2 || si4.c > p11Var.b) {
                    this.r.Qb = null;
                }
            }
            LongSparseArray longSparseArray2 = this.e;
            longSparseArray2.clear();
            int childCount = this.I.getChildCount();
            char c = 0;
            int i8 = 0;
            while (i8 < childCount) {
                View childAt = this.I.getChildAt(i8);
                if (childAt instanceof dg2) {
                    dg2Var = (dg2) childAt;
                } else {
                    dg2Var = dg2Var4;
                }
                if (dg2Var != null) {
                    qh7Var = dg2Var.getMessageObject();
                } else {
                    qh7Var = dg2Var4;
                }
                if (qh7Var != null && qh7.E0(qh7Var.k) == this.w) {
                    jArr = g(qh7Var);
                } else {
                    jArr = dg2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.H;
                    RectF rectF = this.d;
                    if (r4d.c(childAt, viewGroup, rectF)) {
                        long j = qh7Var.k.grouped_id;
                        int i9 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        if (i9 != 0) {
                            view = childAt;
                            i1 = j;
                            f2 = 0.0f;
                            b = 1;
                        } else {
                            f2 = 0.0f;
                            view = childAt;
                            b = 1;
                            i1 = qh7Var.i1();
                        }
                        v22 v22Var = (v22) longSparseArray2.get(i1);
                        if (v22Var == null) {
                            if (i9 != 0) {
                                i12 = j;
                            } else {
                                i12 = qh7Var.i1();
                            }
                            v22 v22Var2 = new v22();
                            longSparseArray2.put(i12, v22Var2);
                            v22Var2.a.set(rectF);
                            v22Var2.c = j;
                            v22Var2.d = jArr[c];
                            v22Var2.e = qh7Var.i1();
                            v22Var = v22Var2;
                        }
                        HashMap hashMap = v22Var.j;
                        v22Var.a.union(rectF);
                        v22Var.f = (int) Math.min(v22Var.f, jArr[b]);
                        lh7 currentMessagesGroup = dg2Var.getCurrentMessagesGroup();
                        ih7 currentPosition = dg2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (v22Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                jv6 jv6Var = this.r.T6;
                                int i10 = 0;
                                while (i10 < jv6Var.m()) {
                                    lh7 lh7Var4 = (lh7) jv6Var.n(i10);
                                    if (!arrayList.contains(lh7Var4) && !lh7Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        dg2Var3 = dg2Var;
                                        if (((qh7) lh7Var4.d.get(0)).k.grouped_id == v22Var.c) {
                                            arrayList.add(lh7Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        dg2Var3 = dg2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    dg2Var = dg2Var3;
                                }
                                i = childCount;
                                dg2Var2 = dg2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                v22Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new g21(this, b));
                                    v22Var.f = Math.min(v22Var.f, d((lh7) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((lh7) obj).e;
                                        int size2 = arrayList2.size();
                                        int i13 = 0;
                                        while (i13 < size2) {
                                            Object obj2 = arrayList2.get(i13);
                                            i13++;
                                            int i14 = size;
                                            float f7 = ((ih7) obj2).s;
                                            if (f7 > f2) {
                                                f6 = f7;
                                            }
                                            size = i14;
                                        }
                                    }
                                    int size3 = arrayList.size();
                                    int i15 = 0;
                                    while (i15 < size3) {
                                        Object obj3 = arrayList.get(i15);
                                        i15++;
                                        lh7 lh7Var5 = (lh7) obj3;
                                        int length = v22Var.i.length;
                                        hashMap.put(lh7Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = lh7Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            lh7Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(v22Var.i, length + 1);
                                            v22Var.i = copyOf;
                                            qh7 qh7Var2 = (qh7) lh7Var5.d.get(0);
                                            if (!qh7Var2.g3() && !qh7Var2.U3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize y = mk4.y(qh7Var2.p0, cn.b1(false), false, null, false);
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
                                            lh7Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i16 = 0;
                                        while (i16 < size4) {
                                            Object obj4 = arrayList3.get(i16);
                                            i16++;
                                            int i17 = ((ih7) obj4).d + length;
                                            float[] fArr2 = v22Var.i;
                                            int i18 = size4;
                                            if (i17 >= fArr2.length) {
                                                v22Var.i = Arrays.copyOf(fArr2, i17 + 1);
                                            }
                                            size4 = i18;
                                        }
                                        int size5 = arrayList3.size();
                                        int i19 = 0;
                                        while (i19 < size5) {
                                            Object obj5 = arrayList3.get(i19);
                                            i19++;
                                            ih7 ih7Var = (ih7) obj5;
                                            int i20 = ih7Var.c;
                                            int i21 = size5;
                                            while (true) {
                                                if (i20 <= ih7Var.d) {
                                                    float[] fArr3 = v22Var.i;
                                                    int i22 = length + i20;
                                                    float f8 = fArr3[i22];
                                                    int i23 = i19;
                                                    float f9 = ih7Var.f;
                                                    float f10 = ih7Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i22] = Math.max(f8, (f10 * f9) / ((b4 - ih7Var.c) + 1));
                                                    i20++;
                                                    i19 = i23;
                                                }
                                            }
                                            size5 = i21;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = lh7Var3;
                                        i8 = i4;
                                    }
                                }
                                lh7Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                lh7Var = currentMessagesGroup;
                                i2 = i8;
                                dg2Var2 = dg2Var;
                            }
                            if (lh7Var != null) {
                                lh7Var2 = lh7Var;
                            } else {
                                int i110 = qh7Var.i1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        lh7 lh7Var6 = (lh7) it.next();
                                        ArrayList arrayList4 = lh7Var6.d;
                                        int size6 = arrayList4.size();
                                        int i24 = 0;
                                        while (i24 < size6) {
                                            Object obj6 = arrayList4.get(i24);
                                            i24++;
                                            if (((qh7) obj6).i1() == i110) {
                                                lh7Var2 = lh7Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        lh7Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (lh7Var2 != null) {
                                num = (Integer) hashMap.get(lh7Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || lh7Var2.e.isEmpty())) {
                                ImageReceiver photoImage = dg2Var2.getPhotoImage();
                                if (!lh7Var2.i && !qh7Var.g3() && !qh7Var.U3() && photoImage.R0 > f2 && photoImage.P0 >= f2 && photoImage.w() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.P0;
                                }
                                RectF rectF2 = v22Var.b;
                                float f12 = rectF.left;
                                float f13 = rectF.right;
                                if (z) {
                                    f3 = photoImage.R0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f12, f11, f13, f3);
                                int i25 = v22Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                v22Var.g = Math.min(i25, intValue + b2);
                                int i26 = v22Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                v22Var.h = Math.max(i26, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            dg2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                dg2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i27 = 0;
            while (i27 < longSparseArray2.size()) {
                v22 v22Var3 = (v22) longSparseArray2.valueAt(i27);
                int i28 = v22Var3.h;
                RectF rectF3 = v22Var3.a;
                if (i28 >= 0) {
                    float f14 = rectF3.top;
                    float f15 = rectF3.bottom;
                    RectF rectF4 = v22Var3.b;
                    float f16 = rectF4.top;
                    float f17 = rectF4.bottom;
                    float[] fArr4 = v22Var3.i;
                    int i29 = v22Var3.g;
                    longSparseArray = longSparseArray2;
                    float f18 = 0.0f;
                    float f19 = 0.0f;
                    float f20 = 0.0f;
                    for (int i30 = 0; i30 < fArr4.length; i30++) {
                        if (i30 < i29) {
                            f19 += fArr4[i30];
                        } else if (i30 > i28) {
                            f20 += fArr4[i30];
                        } else {
                            f18 += fArr4[i30];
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
                long j2 = v22Var3.d;
                int i31 = v22Var3.f;
                long j3 = v22Var3.c;
                float f21 = rectF3.top;
                float f22 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f23 = rectF5.top;
                float f24 = rectF5.bottom;
                p11 p11Var2 = this.r.Qb;
                if (p11Var2 != null) {
                    ti4Var = p11Var2.a(i31, j3);
                } else {
                    ti4Var = null;
                }
                ui4 a = h9f.a(j2, i31, j3, f21, f22, f23, f24, ti4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = v22Var3.e;
                    }
                    arrayList5.add(a);
                }
                i27++;
                longSparseArray2 = longSparseArray;
            }
            this.J.a.d(arrayList5);
            if (this.a) {
                invalidate();
            }
        }
    }

    public final void f() {
        ri4 ri4Var = this.J;
        if (ri4Var != null) {
            ri4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.qh7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w22.g(qh7):long[]");
    }

    public final void h(long j) {
        if (this.L) {
            return;
        }
        this.L = true;
        cn.h3(this.f, j);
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
        cn.r(this.f);
        this.L = false;
        ri4 ri4Var = this.J;
        if (ri4Var != null) {
            ri4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, d7c.Am);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((v22) longSparseArray.valueAt(i)).a, d7c.Bm);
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

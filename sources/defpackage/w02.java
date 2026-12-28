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
public final class w02 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup H;
    public cs1 I;
    public te4 J;
    public boolean K;
    public boolean L;
    public ViewTreeObserver M;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final ep1 f;
    public ef4 h;
    public final df4 n;
    public yv1 r;
    public xa7 s;
    public long w;
    public boolean x;
    public String y;

    public w02(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new ep1(this, (byte) 22);
        this.n = new Object();
        this.a = fna.c1;
    }

    public final void a(xa7 xa7Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        ve4 ve4Var;
        xa7 xa7Var2 = xa7Var;
        if (xa7Var2 != null && xa7.E0(xa7Var2.k) == this.w) {
            jArr = g(xa7Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = xa7Var2.k.grouped_id;
        boolean z2 = true;
        xo6 xo6Var = this.r.U6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < xo6Var.m(); i2++) {
            ra7 ra7Var = (ra7) xo6Var.n(i2);
            if (!ra7Var.d.isEmpty() && ((xa7) ra7Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(ra7Var));
            }
        }
        tub O0 = gj7.w1(this.r.getCurrentAccount()).O0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (O0 != null && !O0.min) {
            j2 = O0.access_hash;
        }
        String str4 = this.y;
        j01 j01Var = this.r.Rb;
        if (j01Var != null) {
            ve4Var = j01Var.a(i, j);
        } else {
            ve4Var = null;
        }
        xe4 xe4Var = new xe4(j3, j2, i, str, str2, str4, ve4Var, ue4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            xe4Var.k = this.w;
            xe4Var.l = xa7Var2.j1();
        }
        if (!z) {
            xa7Var2 = null;
        }
        this.s = xa7Var2;
        ef4 ef4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.D0() || !PhotoViewer.s0().W0())) {
            z2 = false;
        }
        ef4Var.a(xe4Var, equals, z2);
        ue4.c(this.r.getCurrentAccount(), xe4Var, str3);
        h(100L);
    }

    public final void b(final xa7 xa7Var, String str) {
        boolean z;
        if (str != null && e21.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = ukh.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            df4 df4Var = this.n;
            if (str != null && str.equals(df4Var.a) && uptimeMillis - df4Var.b < 1000) {
                return;
            }
            df4Var.a = str;
            df4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = e21.C(Uri.parse(str)).toString();
                dy3 dy3Var = ue4.h;
                Runnable runnable = new Runnable(this) {
                    public final w02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(xa7Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(xa7Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                dy3Var.b = str;
                dy3Var.c = runnable;
            } else if ("external".equals(b)) {
                dy3 dy3Var2 = ue4.h;
                Runnable runnable2 = new Runnable(this) {
                    public final w02 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(xa7Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(xa7Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                dy3Var2.b = str;
                dy3Var2.c = runnable2;
            } else {
                a(xa7Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(yv1 yv1Var, long j, ViewGroup viewGroup, cs1 cs1Var) {
        String str;
        this.r = yv1Var;
        this.w = j;
        this.H = viewGroup;
        this.I = cs1Var;
        this.h = new ef4(new as3((byte) 28), new kd3(ue4.i(yv1Var.getCurrentAccount()), (byte) 1));
        boolean V = pe2.V(yv1Var.e);
        this.x = V;
        boolean z = yv1Var.z4;
        boolean v = n6f.v(yv1Var.i());
        if (j == b6f.h(yv1Var.getCurrentAccount()).e()) {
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
            this.J = new te4(yv1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(ra7 ra7Var) {
        ArrayList arrayList = ra7Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((xa7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        ve4 ve4Var;
        float f;
        od2 od2Var;
        xa7 xa7Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long j1;
        ra7 ra7Var;
        od2 od2Var2;
        ra7 ra7Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        ra7 ra7Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        od2 od2Var3;
        long j12;
        if (this.H != null && this.I != null && this.J != null) {
            yv1 yv1Var = this.r;
            od2 od2Var4 = null;
            if (yv1Var.Rb != null) {
                int currentAccount = yv1Var.getCurrentAccount();
                yv1 yv1Var2 = this.r;
                j01 j01Var = yv1Var2.Rb;
                if (ue4.a.a.get(Integer.valueOf(currentAccount)) != yv1Var2 || ue4.c > j01Var.b) {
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
                if (childAt instanceof od2) {
                    od2Var = (od2) childAt;
                } else {
                    od2Var = od2Var4;
                }
                if (od2Var != null) {
                    xa7Var = od2Var.getMessageObject();
                } else {
                    xa7Var = od2Var4;
                }
                if (xa7Var != null && xa7.E0(xa7Var.k) == this.w) {
                    jArr = g(xa7Var);
                } else {
                    jArr = od2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.H;
                    RectF rectF = this.d;
                    if (wff.c(childAt, viewGroup, rectF)) {
                        long j = xa7Var.k.grouped_id;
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
                            j1 = xa7Var.j1();
                        }
                        v02 v02Var = (v02) longSparseArray2.get(j1);
                        if (v02Var == null) {
                            if (i9 != 0) {
                                j12 = j;
                            } else {
                                j12 = xa7Var.j1();
                            }
                            v02 v02Var2 = new v02();
                            longSparseArray2.put(j12, v02Var2);
                            v02Var2.a.set(rectF);
                            v02Var2.c = j;
                            v02Var2.d = jArr[c];
                            v02Var2.e = xa7Var.j1();
                            v02Var = v02Var2;
                        }
                        HashMap hashMap = v02Var.j;
                        v02Var.a.union(rectF);
                        v02Var.f = (int) Math.min(v02Var.f, jArr[b]);
                        ra7 currentMessagesGroup = od2Var.getCurrentMessagesGroup();
                        oa7 currentPosition = od2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (v02Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                xo6 xo6Var = this.r.U6;
                                int i10 = 0;
                                while (i10 < xo6Var.m()) {
                                    ra7 ra7Var4 = (ra7) xo6Var.n(i10);
                                    if (!arrayList.contains(ra7Var4) && !ra7Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        od2Var3 = od2Var;
                                        if (((xa7) ra7Var4.d.get(0)).k.grouped_id == v02Var.c) {
                                            arrayList.add(ra7Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        od2Var3 = od2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    od2Var = od2Var3;
                                }
                                i = childCount;
                                od2Var2 = od2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                v02Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new a11(this, b));
                                    v02Var.f = Math.min(v02Var.f, d((ra7) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((ra7) obj).e;
                                        int size2 = arrayList2.size();
                                        int i12 = 0;
                                        while (i12 < size2) {
                                            Object obj2 = arrayList2.get(i12);
                                            i12++;
                                            int i13 = size;
                                            float f7 = ((oa7) obj2).s;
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
                                        ra7 ra7Var5 = (ra7) obj3;
                                        int length = v02Var.i.length;
                                        hashMap.put(ra7Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = ra7Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            ra7Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(v02Var.i, length + 1);
                                            v02Var.i = copyOf;
                                            xa7 xa7Var2 = (xa7) ra7Var5.d.get(0);
                                            if (!xa7Var2.h3() && !xa7Var2.V3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize y = og4.y(xa7Var2.p0, nm.b1(false), false, null, false);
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
                                            ra7Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            Object obj4 = arrayList3.get(i15);
                                            i15++;
                                            int i16 = ((oa7) obj4).d + length;
                                            float[] fArr2 = v02Var.i;
                                            int i17 = size4;
                                            if (i16 >= fArr2.length) {
                                                v02Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                            }
                                            size4 = i17;
                                        }
                                        int size5 = arrayList3.size();
                                        int i18 = 0;
                                        while (i18 < size5) {
                                            Object obj5 = arrayList3.get(i18);
                                            i18++;
                                            oa7 oa7Var = (oa7) obj5;
                                            int i19 = oa7Var.c;
                                            int i20 = size5;
                                            while (true) {
                                                if (i19 <= oa7Var.d) {
                                                    float[] fArr3 = v02Var.i;
                                                    int i21 = length + i19;
                                                    float f8 = fArr3[i21];
                                                    int i22 = i18;
                                                    float f9 = oa7Var.f;
                                                    float f10 = oa7Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i21] = Math.max(f8, (f10 * f9) / ((b4 - oa7Var.c) + 1));
                                                    i19++;
                                                    i18 = i22;
                                                }
                                            }
                                            size5 = i20;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = ra7Var3;
                                        i8 = i4;
                                    }
                                }
                                ra7Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                ra7Var = currentMessagesGroup;
                                i2 = i8;
                                od2Var2 = od2Var;
                            }
                            if (ra7Var != null) {
                                ra7Var2 = ra7Var;
                            } else {
                                int j13 = xa7Var.j1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        ra7 ra7Var6 = (ra7) it.next();
                                        ArrayList arrayList4 = ra7Var6.d;
                                        int size6 = arrayList4.size();
                                        int i23 = 0;
                                        while (i23 < size6) {
                                            Object obj6 = arrayList4.get(i23);
                                            i23++;
                                            if (((xa7) obj6).j1() == j13) {
                                                ra7Var2 = ra7Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        ra7Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (ra7Var2 != null) {
                                num = (Integer) hashMap.get(ra7Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || ra7Var2.e.isEmpty())) {
                                ImageReceiver photoImage = od2Var2.getPhotoImage();
                                if (!ra7Var2.i && !xa7Var.h3() && !xa7Var.V3() && photoImage.R0 > f2 && photoImage.P0 >= f2 && photoImage.w() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.P0;
                                }
                                RectF rectF2 = v02Var.b;
                                float f12 = rectF.left;
                                float f13 = rectF.right;
                                if (z) {
                                    f3 = photoImage.R0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f12, f11, f13, f3);
                                int i24 = v02Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                v02Var.g = Math.min(i24, intValue + b2);
                                int i25 = v02Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                v02Var.h = Math.max(i25, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            od2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                od2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i26 = 0;
            while (i26 < longSparseArray2.size()) {
                v02 v02Var3 = (v02) longSparseArray2.valueAt(i26);
                int i27 = v02Var3.h;
                RectF rectF3 = v02Var3.a;
                if (i27 >= 0) {
                    float f14 = rectF3.top;
                    float f15 = rectF3.bottom;
                    RectF rectF4 = v02Var3.b;
                    float f16 = rectF4.top;
                    float f17 = rectF4.bottom;
                    float[] fArr4 = v02Var3.i;
                    int i28 = v02Var3.g;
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
                long j2 = v02Var3.d;
                int i30 = v02Var3.f;
                long j3 = v02Var3.c;
                float f21 = rectF3.top;
                float f22 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f23 = rectF5.top;
                float f24 = rectF5.bottom;
                j01 j01Var2 = this.r.Rb;
                if (j01Var2 != null) {
                    ve4Var = j01Var2.a(i30, j3);
                } else {
                    ve4Var = null;
                }
                we4 a = ukh.a(j2, i30, j3, f21, f22, f23, f24, ve4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = v02Var3.e;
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
        te4 te4Var = this.J;
        if (te4Var != null) {
            te4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.xa7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w02.g(xa7):long[]");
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
        te4 te4Var = this.J;
        if (te4Var != null) {
            te4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, aje.Am);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((v02) longSparseArray.valueAt(i)).a, aje.Bm);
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

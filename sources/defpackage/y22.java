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
public final class y22 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup H;
    public vt1 I;
    public ti4 J;
    public boolean K;
    public boolean L;
    public ViewTreeObserver M;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final zq1 f;
    public ej4 h;
    public final dj4 n;
    public yx1 r;
    public fi7 s;
    public long w;
    public boolean x;
    public String y;

    public y22(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new zq1(this, (byte) 21);
        this.n = new Object();
        this.a = yxa.c1;
    }

    public final void a(fi7 fi7Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        vi4 vi4Var;
        fi7 fi7Var2 = fi7Var;
        if (fi7Var2 != null && fi7.E0(fi7Var2.k) == this.w) {
            jArr = g(fi7Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = fi7Var2.k.grouped_id;
        boolean z2 = true;
        mv6 mv6Var = this.r.T6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < mv6Var.m(); i2++) {
            ai7 ai7Var = (ai7) mv6Var.n(i2);
            if (!ai7Var.d.isEmpty() && ((fi7) ai7Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(ai7Var));
            }
        }
        TLRPC.Chat N0 = pq7.v1(this.r.getCurrentAccount()).N0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (N0 != null && !N0.min) {
            j2 = N0.access_hash;
        }
        String str4 = this.y;
        q11 q11Var = this.r.Qb;
        if (q11Var != null) {
            vi4Var = q11Var.a(i, j);
        } else {
            vi4Var = null;
        }
        xi4 xi4Var = new xi4(j3, j2, i, str, str2, str4, vi4Var, ui4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            xi4Var.k = this.w;
            xi4Var.l = fi7Var2.i1();
        }
        if (!z) {
            fi7Var2 = null;
        }
        this.s = fi7Var2;
        ej4 ej4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.D0() || !PhotoViewer.r0().W0())) {
            z2 = false;
        }
        ej4Var.a(xi4Var, equals, z2);
        ui4.c(this.r.getCurrentAccount(), xi4Var, str3);
        h(100L);
    }

    public final void b(final fi7 fi7Var, String str) {
        boolean z;
        if (str != null && m31.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = naf.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            dj4 dj4Var = this.n;
            if (str != null && str.equals(dj4Var.a) && uptimeMillis - dj4Var.b < 1000) {
                return;
            }
            dj4Var.a = str;
            dj4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = m31.C(Uri.parse(str)).toString();
                aj4 aj4Var = ui4.h;
                Runnable runnable = new Runnable(this) {
                    public final y22 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(fi7Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(fi7Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                aj4Var.b = str;
                aj4Var.c = runnable;
            } else if ("external".equals(b)) {
                aj4 aj4Var2 = ui4.h;
                Runnable runnable2 = new Runnable(this) {
                    public final y22 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(fi7Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(fi7Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                aj4Var2.b = str;
                aj4Var2.c = runnable2;
            } else {
                a(fi7Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(yx1 yx1Var, long j, ViewGroup viewGroup, vt1 vt1Var) {
        String str;
        this.r = yx1Var;
        this.w = j;
        this.H = viewGroup;
        this.I = vt1Var;
        this.h = new ej4(new hv3((byte) 27), new pg3(ui4.i(yx1Var.getCurrentAccount()), (byte) 1));
        boolean V = hh2.V(yx1Var.e);
        this.x = V;
        boolean z = yx1Var.z4;
        boolean v = uwc.v(yx1Var.j());
        if (j == hwc.h(yx1Var.getCurrentAccount()).e()) {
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
            this.J = new ti4(yx1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(ai7 ai7Var) {
        ArrayList arrayList = ai7Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((fi7) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        vi4 vi4Var;
        float f;
        eg2 eg2Var;
        fi7 fi7Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long i1;
        ai7 ai7Var;
        eg2 eg2Var2;
        ai7 ai7Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        ai7 ai7Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        eg2 eg2Var3;
        long i12;
        if (this.H != null && this.I != null && this.J != null) {
            yx1 yx1Var = this.r;
            eg2 eg2Var4 = null;
            if (yx1Var.Qb != null) {
                int currentAccount = yx1Var.getCurrentAccount();
                yx1 yx1Var2 = this.r;
                q11 q11Var = yx1Var2.Qb;
                if (((HashMap) ui4.a.a).get(Integer.valueOf(currentAccount)) != yx1Var2 || ui4.c > q11Var.b) {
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
                if (childAt instanceof eg2) {
                    eg2Var = (eg2) childAt;
                } else {
                    eg2Var = eg2Var4;
                }
                if (eg2Var != null) {
                    fi7Var = eg2Var.getMessageObject();
                } else {
                    fi7Var = eg2Var4;
                }
                if (fi7Var != null && fi7.E0(fi7Var.k) == this.w) {
                    jArr = g(fi7Var);
                } else {
                    jArr = eg2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.H;
                    RectF rectF = this.d;
                    if (c6d.c(childAt, viewGroup, rectF)) {
                        long j = fi7Var.k.grouped_id;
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
                            i1 = fi7Var.i1();
                        }
                        x22 x22Var = (x22) longSparseArray2.get(i1);
                        if (x22Var == null) {
                            if (i9 != 0) {
                                i12 = j;
                            } else {
                                i12 = fi7Var.i1();
                            }
                            x22 x22Var2 = new x22();
                            longSparseArray2.put(i12, x22Var2);
                            x22Var2.a.set(rectF);
                            x22Var2.c = j;
                            x22Var2.d = jArr[c];
                            x22Var2.e = fi7Var.i1();
                            x22Var = x22Var2;
                        }
                        HashMap hashMap = x22Var.j;
                        x22Var.a.union(rectF);
                        x22Var.f = (int) Math.min(x22Var.f, jArr[b]);
                        ai7 currentMessagesGroup = eg2Var.getCurrentMessagesGroup();
                        xh7 currentPosition = eg2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (x22Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                mv6 mv6Var = this.r.T6;
                                int i10 = 0;
                                while (i10 < mv6Var.m()) {
                                    ai7 ai7Var4 = (ai7) mv6Var.n(i10);
                                    if (!arrayList.contains(ai7Var4) && !ai7Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        eg2Var3 = eg2Var;
                                        if (((fi7) ai7Var4.d.get(0)).k.grouped_id == x22Var.c) {
                                            arrayList.add(ai7Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        eg2Var3 = eg2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    eg2Var = eg2Var3;
                                }
                                i = childCount;
                                eg2Var2 = eg2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                x22Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new i21(this, b));
                                    x22Var.f = Math.min(x22Var.f, d((ai7) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((ai7) obj).e;
                                        int size2 = arrayList2.size();
                                        int i13 = 0;
                                        while (i13 < size2) {
                                            Object obj2 = arrayList2.get(i13);
                                            i13++;
                                            int i14 = size;
                                            float f7 = ((xh7) obj2).s;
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
                                        ai7 ai7Var5 = (ai7) obj3;
                                        int length = x22Var.i.length;
                                        hashMap.put(ai7Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = ai7Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            ai7Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(x22Var.i, length + 1);
                                            x22Var.i = copyOf;
                                            fi7 fi7Var2 = (fi7) ai7Var5.d.get(0);
                                            if (!fi7Var2.g3() && !fi7Var2.U3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize y = ok4.y(fi7Var2.p0, cn.b1(false), false, null, false);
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
                                            ai7Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i16 = 0;
                                        while (i16 < size4) {
                                            Object obj4 = arrayList3.get(i16);
                                            i16++;
                                            int i17 = ((xh7) obj4).d + length;
                                            float[] fArr2 = x22Var.i;
                                            int i18 = size4;
                                            if (i17 >= fArr2.length) {
                                                x22Var.i = Arrays.copyOf(fArr2, i17 + 1);
                                            }
                                            size4 = i18;
                                        }
                                        int size5 = arrayList3.size();
                                        int i19 = 0;
                                        while (i19 < size5) {
                                            Object obj5 = arrayList3.get(i19);
                                            i19++;
                                            xh7 xh7Var = (xh7) obj5;
                                            int i20 = xh7Var.c;
                                            int i21 = size5;
                                            while (true) {
                                                if (i20 <= xh7Var.d) {
                                                    float[] fArr3 = x22Var.i;
                                                    int i22 = length + i20;
                                                    float f8 = fArr3[i22];
                                                    int i23 = i19;
                                                    float f9 = xh7Var.f;
                                                    float f10 = xh7Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i22] = Math.max(f8, (f10 * f9) / ((b4 - xh7Var.c) + 1));
                                                    i20++;
                                                    i19 = i23;
                                                }
                                            }
                                            size5 = i21;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = ai7Var3;
                                        i8 = i4;
                                    }
                                }
                                ai7Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                ai7Var = currentMessagesGroup;
                                i2 = i8;
                                eg2Var2 = eg2Var;
                            }
                            if (ai7Var != null) {
                                ai7Var2 = ai7Var;
                            } else {
                                int i110 = fi7Var.i1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        ai7 ai7Var6 = (ai7) it.next();
                                        ArrayList arrayList4 = ai7Var6.d;
                                        int size6 = arrayList4.size();
                                        int i24 = 0;
                                        while (i24 < size6) {
                                            Object obj6 = arrayList4.get(i24);
                                            i24++;
                                            if (((fi7) obj6).i1() == i110) {
                                                ai7Var2 = ai7Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        ai7Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (ai7Var2 != null) {
                                num = (Integer) hashMap.get(ai7Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || ai7Var2.e.isEmpty())) {
                                ImageReceiver photoImage = eg2Var2.getPhotoImage();
                                if (!ai7Var2.i && !fi7Var.g3() && !fi7Var.U3() && photoImage.R0 > f2 && photoImage.P0 >= f2 && photoImage.w() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.P0;
                                }
                                RectF rectF2 = x22Var.b;
                                float f12 = rectF.left;
                                float f13 = rectF.right;
                                if (z) {
                                    f3 = photoImage.R0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f12, f11, f13, f3);
                                int i25 = x22Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                x22Var.g = Math.min(i25, intValue + b2);
                                int i26 = x22Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                x22Var.h = Math.max(i26, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            eg2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                eg2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i27 = 0;
            while (i27 < longSparseArray2.size()) {
                x22 x22Var3 = (x22) longSparseArray2.valueAt(i27);
                int i28 = x22Var3.h;
                RectF rectF3 = x22Var3.a;
                if (i28 >= 0) {
                    float f14 = rectF3.top;
                    float f15 = rectF3.bottom;
                    RectF rectF4 = x22Var3.b;
                    float f16 = rectF4.top;
                    float f17 = rectF4.bottom;
                    float[] fArr4 = x22Var3.i;
                    int i29 = x22Var3.g;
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
                long j2 = x22Var3.d;
                int i31 = x22Var3.f;
                long j3 = x22Var3.c;
                float f21 = rectF3.top;
                float f22 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f23 = rectF5.top;
                float f24 = rectF5.bottom;
                q11 q11Var2 = this.r.Qb;
                if (q11Var2 != null) {
                    vi4Var = q11Var2.a(i31, j3);
                } else {
                    vi4Var = null;
                }
                wi4 a = naf.a(j2, i31, j3, f21, f22, f23, f24, vi4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = x22Var3.e;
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
        ti4 ti4Var = this.J;
        if (ti4Var != null) {
            ti4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.fi7 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y22.g(fi7):long[]");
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
        ti4 ti4Var = this.J;
        if (ti4Var != null) {
            ti4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, l8c.Am);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((x22) longSparseArray.valueAt(i)).a, l8c.Bm);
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

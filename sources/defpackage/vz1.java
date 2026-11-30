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
public final class vz1 extends View implements ViewTreeObserver.OnPreDrawListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public ViewGroup E;
    public yq1 F;
    public fb4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final io1 f;
    public pb4 h;
    public final ob4 n;
    public cv1 r;
    public a77 s;
    public long w;
    public boolean x;
    public String y;

    public vz1(Context context) {
        super(context);
        this.b = new RectF();
        this.c = new RectF();
        this.d = new RectF();
        this.e = new LongSparseArray();
        this.f = new io1(this, (byte) 18);
        this.n = new Object();
        this.a = qia.c1;
    }

    public final void a(a77 a77Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        hb4 hb4Var;
        a77 a77Var2 = a77Var;
        if (a77Var2 != null && a77.B0(a77Var2.k) == this.w) {
            jArr = g(a77Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = a77Var2.k.grouped_id;
        boolean z2 = true;
        ik6 ik6Var = this.r.P6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < ik6Var.m(); i2++) {
            v67 v67Var = (v67) ik6Var.n(i2);
            if (!v67Var.d.isEmpty() && ((a77) v67Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(v67Var));
            }
        }
        TLRPC.Chat M0 = ef7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        uy0 uy0Var = this.r.Cb;
        if (uy0Var != null) {
            hb4Var = uy0Var.a(i, j);
        } else {
            hb4Var = null;
        }
        jb4 jb4Var = new jb4(j3, j2, i, str, str2, str4, hb4Var, gb4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            jb4Var.k = this.w;
            jb4Var.l = a77Var2.e1();
        }
        if (!z) {
            a77Var2 = null;
        }
        this.s = a77Var2;
        pb4 pb4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.r0().V0())) {
            z2 = false;
        }
        pb4Var.a(jb4Var, equals, z2);
        gb4.c(this.r.getCurrentAccount(), jb4Var, str3);
        h(100L);
    }

    public final void b(final a77 a77Var, String str) {
        boolean z;
        if (str != null && n01.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = tpe.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            ob4 ob4Var = this.n;
            if (str != null && str.equals(ob4Var.a) && uptimeMillis - ob4Var.b < 1000) {
                return;
            }
            ob4Var.a = str;
            ob4Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = n01.C(Uri.parse(str)).toString();
                vz6 vz6Var = gb4.g;
                Runnable runnable = new Runnable(this) {
                    public final vz1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(a77Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(a77Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                vz6Var.b = str;
                vz6Var.c = runnable;
            } else if ("external".equals(b)) {
                vz6 vz6Var2 = gb4.g;
                Runnable runnable2 = new Runnable(this) {
                    public final vz1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(a77Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(a77Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                vz6Var2.b = str;
                vz6Var2.c = runnable2;
            } else {
                a(a77Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(cv1 cv1Var, long j, ViewGroup viewGroup, yq1 yq1Var) {
        String str;
        this.r = cv1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = yq1Var;
        this.h = new pb4(new js3((byte) 23), new ab4(gb4.i(cv1Var.getCurrentAccount()), (byte) 0));
        boolean V = gd2.V(cv1Var.e);
        this.x = V;
        boolean z = cv1Var.v4;
        boolean v = jfc.v(cv1Var.i());
        if (j == wec.h(cv1Var.getCurrentAccount()).e()) {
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
            this.G = new fb4(cv1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(v67 v67Var) {
        ArrayList arrayList = v67Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((a77) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        hb4 hb4Var;
        float f;
        fc2 fc2Var;
        a77 a77Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long e1;
        v67 v67Var;
        fc2 fc2Var2;
        v67 v67Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        v67 v67Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        fc2 fc2Var3;
        long e12;
        if (this.E != null && this.F != null && this.G != null) {
            cv1 cv1Var = this.r;
            fc2 fc2Var4 = null;
            if (cv1Var.Cb != null) {
                int currentAccount = cv1Var.getCurrentAccount();
                cv1 cv1Var2 = this.r;
                uy0 uy0Var = cv1Var2.Cb;
                if (((HashMap) gb4.a.a).get(Integer.valueOf(currentAccount)) != cv1Var2 || gb4.c > uy0Var.b) {
                    this.r.Cb = null;
                }
            }
            LongSparseArray longSparseArray2 = this.e;
            longSparseArray2.clear();
            int childCount = this.F.getChildCount();
            char c = 0;
            int i8 = 0;
            while (i8 < childCount) {
                View childAt = this.F.getChildAt(i8);
                if (childAt instanceof fc2) {
                    fc2Var = (fc2) childAt;
                } else {
                    fc2Var = fc2Var4;
                }
                if (fc2Var != null) {
                    a77Var = fc2Var.getMessageObject();
                } else {
                    a77Var = fc2Var4;
                }
                if (a77Var != null && a77.B0(a77Var.k) == this.w) {
                    jArr = g(a77Var);
                } else {
                    jArr = fc2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.E;
                    RectF rectF = this.d;
                    if (xmc.c(childAt, viewGroup, rectF)) {
                        long j = a77Var.k.grouped_id;
                        int i9 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        if (i9 != 0) {
                            view = childAt;
                            e1 = j;
                            f2 = 0.0f;
                            b = 1;
                        } else {
                            f2 = 0.0f;
                            view = childAt;
                            b = 1;
                            e1 = a77Var.e1();
                        }
                        uz1 uz1Var = (uz1) longSparseArray2.get(e1);
                        if (uz1Var == null) {
                            if (i9 != 0) {
                                e12 = j;
                            } else {
                                e12 = a77Var.e1();
                            }
                            uz1 uz1Var2 = new uz1();
                            longSparseArray2.put(e12, uz1Var2);
                            uz1Var2.a.set(rectF);
                            uz1Var2.c = j;
                            uz1Var2.d = jArr[c];
                            uz1Var2.e = a77Var.e1();
                            uz1Var = uz1Var2;
                        }
                        HashMap hashMap = uz1Var.j;
                        uz1Var.a.union(rectF);
                        uz1Var.f = (int) Math.min(uz1Var.f, jArr[b]);
                        v67 currentMessagesGroup = fc2Var.getCurrentMessagesGroup();
                        s67 currentPosition = fc2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (uz1Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                ik6 ik6Var = this.r.P6;
                                int i10 = 0;
                                while (i10 < ik6Var.m()) {
                                    v67 v67Var4 = (v67) ik6Var.n(i10);
                                    if (!arrayList.contains(v67Var4) && !v67Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        fc2Var3 = fc2Var;
                                        if (((a77) v67Var4.d.get(0)).k.grouped_id == uz1Var.c) {
                                            arrayList.add(v67Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        fc2Var3 = fc2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    fc2Var = fc2Var3;
                                }
                                i = childCount;
                                fc2Var2 = fc2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                uz1Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new kz0(this, b));
                                    uz1Var.f = Math.min(uz1Var.f, d((v67) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((v67) obj).e;
                                        int size2 = arrayList2.size();
                                        int i12 = 0;
                                        while (i12 < size2) {
                                            Object obj2 = arrayList2.get(i12);
                                            i12++;
                                            int i13 = size;
                                            float f7 = ((s67) obj2).s;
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
                                        v67 v67Var5 = (v67) obj3;
                                        int length = uz1Var.i.length;
                                        hashMap.put(v67Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = v67Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            v67Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(uz1Var.i, length + 1);
                                            uz1Var.i = copyOf;
                                            a77 a77Var2 = (a77) v67Var5.d.get(0);
                                            if (!a77Var2.U2() && !a77Var2.I3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize x = zc4.x(a77Var2.p0, hl.Z0(false), false, null, false);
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
                                            v67Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            Object obj4 = arrayList3.get(i15);
                                            i15++;
                                            int i16 = ((s67) obj4).d + length;
                                            float[] fArr2 = uz1Var.i;
                                            int i17 = size4;
                                            if (i16 >= fArr2.length) {
                                                uz1Var.i = Arrays.copyOf(fArr2, i16 + 1);
                                            }
                                            size4 = i17;
                                        }
                                        int size5 = arrayList3.size();
                                        int i18 = 0;
                                        while (i18 < size5) {
                                            Object obj5 = arrayList3.get(i18);
                                            i18++;
                                            s67 s67Var = (s67) obj5;
                                            int i19 = s67Var.c;
                                            int i20 = size5;
                                            while (true) {
                                                if (i19 <= s67Var.d) {
                                                    float[] fArr3 = uz1Var.i;
                                                    int i21 = length + i19;
                                                    float f8 = fArr3[i21];
                                                    int i22 = i18;
                                                    float f9 = s67Var.f;
                                                    float f10 = s67Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i21] = Math.max(f8, (f10 * f9) / ((b4 - s67Var.c) + 1));
                                                    i19++;
                                                    i18 = i22;
                                                }
                                            }
                                            size5 = i20;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = v67Var3;
                                        i8 = i4;
                                    }
                                }
                                v67Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                v67Var = currentMessagesGroup;
                                i2 = i8;
                                fc2Var2 = fc2Var;
                            }
                            if (v67Var != null) {
                                v67Var2 = v67Var;
                            } else {
                                int e13 = a77Var.e1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        v67 v67Var6 = (v67) it.next();
                                        ArrayList arrayList4 = v67Var6.d;
                                        int size6 = arrayList4.size();
                                        int i23 = 0;
                                        while (i23 < size6) {
                                            Object obj6 = arrayList4.get(i23);
                                            i23++;
                                            if (((a77) obj6).e1() == e13) {
                                                v67Var2 = v67Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        v67Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (v67Var2 != null) {
                                num = (Integer) hashMap.get(v67Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || v67Var2.e.isEmpty())) {
                                ImageReceiver photoImage = fc2Var2.getPhotoImage();
                                if (!v67Var2.i && !a77Var.U2() && !a77Var.I3() && photoImage.O0 > f2 && photoImage.M0 >= f2 && photoImage.x() <= view.getHeight()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                float f11 = rectF.top;
                                if (z) {
                                    f11 += photoImage.M0;
                                }
                                RectF rectF2 = uz1Var.b;
                                float f12 = rectF.left;
                                float f13 = rectF.right;
                                if (z) {
                                    f3 = photoImage.O0 + f11;
                                } else {
                                    f3 = rectF.bottom;
                                }
                                rectF2.union(f12, f11, f13, f3);
                                int i24 = uz1Var.g;
                                int intValue = num.intValue();
                                if (currentPosition != null) {
                                    b2 = currentPosition.c;
                                } else {
                                    b2 = 0;
                                }
                                uz1Var.g = Math.min(i24, intValue + b2);
                                int i25 = uz1Var.h;
                                int intValue2 = num.intValue();
                                if (currentPosition != null) {
                                    b3 = currentPosition.d;
                                } else {
                                    b3 = 0;
                                }
                                uz1Var.h = Math.max(i25, intValue2 + b3);
                            }
                            i8 = i2 + 1;
                            childCount = i;
                            fc2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                fc2Var4 = null;
                c = 0;
            }
            ArrayList arrayList5 = new ArrayList();
            int i26 = 0;
            while (i26 < longSparseArray2.size()) {
                uz1 uz1Var3 = (uz1) longSparseArray2.valueAt(i26);
                int i27 = uz1Var3.h;
                RectF rectF3 = uz1Var3.a;
                if (i27 >= 0) {
                    float f14 = rectF3.top;
                    float f15 = rectF3.bottom;
                    RectF rectF4 = uz1Var3.b;
                    float f16 = rectF4.top;
                    float f17 = rectF4.bottom;
                    float[] fArr4 = uz1Var3.i;
                    int i28 = uz1Var3.g;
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
                long j2 = uz1Var3.d;
                int i30 = uz1Var3.f;
                long j3 = uz1Var3.c;
                float f21 = rectF3.top;
                float f22 = rectF3.bottom;
                RectF rectF5 = this.c;
                float f23 = rectF5.top;
                float f24 = rectF5.bottom;
                uy0 uy0Var2 = this.r.Cb;
                if (uy0Var2 != null) {
                    hb4Var = uy0Var2.a(i30, j3);
                } else {
                    hb4Var = null;
                }
                ib4 a = tpe.a(j2, i30, j3, f21, f22, f23, f24, hb4Var);
                if (a != null) {
                    if (!this.x) {
                        a.a = this.w;
                        a.b = uz1Var3.e;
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
        fb4 fb4Var = this.G;
        if (fb4Var != null) {
            fb4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.a77 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz1.g(a77):long[]");
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        hl.e3(this.f, j);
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
        hl.r(this.f);
        this.I = false;
        fb4 fb4Var = this.G;
        if (fb4Var != null) {
            fb4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, xrb.Im);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((uz1) longSparseArray.valueAt(i)).a, xrb.Jm);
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

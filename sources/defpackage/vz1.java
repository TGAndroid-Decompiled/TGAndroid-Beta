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
    public za4 G;
    public boolean H;
    public boolean I;
    public ViewTreeObserver J;
    public final boolean a;
    public final RectF b;
    public final RectF c;
    public final RectF d;
    public final LongSparseArray e;
    public final io1 f;
    public jb4 h;
    public final hh2 n;
    public cv1 r;
    public y57 s;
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
        this.n = new hh2((byte) 2);
        this.a = kha.c1;
    }

    public final void a(y57 y57Var, String str, String str2, String str3, boolean z) {
        long[] jArr;
        bb4 bb4Var;
        y57 y57Var2 = y57Var;
        if (y57Var2 != null && y57.B0(y57Var2.k) == this.w) {
            jArr = g(y57Var);
        } else {
            jArr = null;
        }
        if (jArr == null) {
            return;
        }
        long j = y57Var2.k.grouped_id;
        boolean z2 = true;
        ej6 ej6Var = this.r.P6;
        int i = (int) jArr[1];
        for (int i2 = 0; j != 0 && i2 < ej6Var.m(); i2++) {
            t57 t57Var = (t57) ej6Var.n(i2);
            if (!t57Var.d.isEmpty() && ((y57) t57Var.d.get(0)).k.grouped_id == j) {
                i = Math.min(i, d(t57Var));
            }
        }
        TLRPC.Chat M0 = ce7.s1(this.r.getCurrentAccount()).M0(Long.valueOf(-jArr[0]));
        long j2 = 0;
        long j3 = jArr[0];
        if (M0 != null && !M0.min) {
            j2 = M0.access_hash;
        }
        String str4 = this.y;
        uy0 uy0Var = this.r.zb;
        if (uy0Var != null) {
            bb4Var = uy0Var.a(i, j);
        } else {
            bb4Var = null;
        }
        db4 db4Var = new db4(j3, j2, i, str, str2, str4, bb4Var, ab4.g(this.r.getCurrentAccount()), Utilities.b.nextLong());
        if (!this.x) {
            db4Var.k = this.w;
            db4Var.l = y57Var2.e1();
        }
        if (!z) {
            y57Var2 = null;
        }
        this.s = y57Var2;
        jb4 jb4Var = this.h;
        boolean equals = str.equals("open_media");
        if (!z && (!PhotoViewer.C0() || !PhotoViewer.q0().V0())) {
            z2 = false;
        }
        jb4Var.a(db4Var, equals, z2);
        ab4.c(this.r.getCurrentAccount(), db4Var, str3);
        h(100L);
    }

    public final void b(final y57 y57Var, String str) {
        boolean z;
        if (str != null && n01.h(str)) {
            z = true;
        } else {
            z = false;
        }
        final String b = sne.b(str, z);
        if (b != null) {
            long uptimeMillis = SystemClock.uptimeMillis();
            hh2 hh2Var = this.n;
            if (str != null && str.equals((String) hh2Var.c) && uptimeMillis - hh2Var.b < 1000) {
                return;
            }
            hh2Var.c = str;
            hh2Var.b = uptimeMillis;
            if ("iv".equals(b)) {
                final String uri = n01.C(Uri.parse(str)).toString();
                uy6 uy6Var = ab4.g;
                Runnable runnable = new Runnable(this) {
                    public final vz1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(y57Var, "open_iv", null, uri, false);
                                return;
                            default:
                                this.b.a(y57Var, "open_link", uri, null, false);
                                return;
                        }
                    }
                };
                uy6Var.b = str;
                uy6Var.c = runnable;
            } else if ("external".equals(b)) {
                uy6 uy6Var2 = ab4.g;
                Runnable runnable2 = new Runnable(this) {
                    public final vz1 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r4) {
                            case 0:
                                this.b.a(y57Var, "open_iv", null, b, false);
                                return;
                            default:
                                this.b.a(y57Var, "open_link", b, null, false);
                                return;
                        }
                    }
                };
                uy6Var2.b = str;
                uy6Var2.c = runnable2;
            } else {
                a(y57Var, "open_link", b, null, false);
            }
        }
    }

    public final void c(cv1 cv1Var, long j, ViewGroup viewGroup, yq1 yq1Var) {
        String str;
        this.r = cv1Var;
        this.w = j;
        this.E = viewGroup;
        this.F = yq1Var;
        this.h = new jb4(new bv3((byte) 21), new ua4(ab4.i(cv1Var.getCurrentAccount()), (byte) 0));
        boolean V = fd2.V(cv1Var.e);
        this.x = V;
        boolean z = cv1Var.v4;
        boolean v = cec.v(cv1Var.h());
        if (j == pdc.h(cv1Var.getCurrentAccount()).e()) {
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
            this.G = new za4(cv1Var.getCurrentAccount(), this.y);
        }
    }

    public final int d(t57 t57Var) {
        ArrayList arrayList = t57Var.d;
        int size = arrayList.size();
        int i = Integer.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            long[] g = g((y57) obj);
            if (g != null) {
                i = (int) Math.min(i, g[1]);
            }
        }
        return i;
    }

    public final void e() {
        LongSparseArray longSparseArray;
        bb4 bb4Var;
        float f;
        ec2 ec2Var;
        y57 y57Var;
        long[] jArr;
        int i;
        int i2;
        float f2;
        View view;
        byte b;
        long e1;
        t57 t57Var;
        ec2 ec2Var2;
        t57 t57Var2;
        Integer num;
        boolean z;
        float f3;
        byte b2;
        byte b3;
        int i3;
        t57 t57Var3;
        int i4;
        byte b4;
        float[] fArr;
        float f4;
        float f5;
        int i5;
        int i6;
        int i7;
        ec2 ec2Var3;
        long e12;
        if (this.E != null && this.F != null && this.G != null) {
            cv1 cv1Var = this.r;
            ec2 ec2Var4 = null;
            if (cv1Var.zb != null) {
                int currentAccount = cv1Var.getCurrentAccount();
                cv1 cv1Var2 = this.r;
                uy0 uy0Var = cv1Var2.zb;
                if (ab4.a.a.get(Integer.valueOf(currentAccount)) != cv1Var2 || ab4.c > uy0Var.b) {
                    this.r.zb = null;
                }
            }
            LongSparseArray longSparseArray2 = this.e;
            longSparseArray2.clear();
            int childCount = this.F.getChildCount();
            char c = 0;
            int i8 = 0;
            while (i8 < childCount) {
                View childAt = this.F.getChildAt(i8);
                if (childAt instanceof ec2) {
                    ec2Var = (ec2) childAt;
                } else {
                    ec2Var = ec2Var4;
                }
                if (ec2Var != null) {
                    y57Var = ec2Var.getMessageObject();
                } else {
                    y57Var = ec2Var4;
                }
                if (y57Var != null && y57.B0(y57Var.k) == this.w) {
                    jArr = g(y57Var);
                } else {
                    jArr = ec2Var4;
                }
                if (jArr != null) {
                    ViewGroup viewGroup = this.E;
                    RectF rectF = this.d;
                    if (plc.c(childAt, viewGroup, rectF)) {
                        long j = y57Var.k.grouped_id;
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
                            e1 = y57Var.e1();
                        }
                        uz1 uz1Var = (uz1) longSparseArray2.get(e1);
                        if (uz1Var == null) {
                            if (i9 != 0) {
                                e12 = j;
                            } else {
                                e12 = y57Var.e1();
                            }
                            uz1 uz1Var2 = new uz1();
                            longSparseArray2.put(e12, uz1Var2);
                            uz1Var2.a.set(rectF);
                            uz1Var2.c = j;
                            uz1Var2.d = jArr[c];
                            uz1Var2.e = y57Var.e1();
                            uz1Var = uz1Var2;
                        }
                        HashMap hashMap = uz1Var.j;
                        uz1Var.a.union(rectF);
                        uz1Var.f = (int) Math.min(uz1Var.f, jArr[b]);
                        t57 currentMessagesGroup = ec2Var.getCurrentMessagesGroup();
                        q57 currentPosition = ec2Var.getCurrentPosition();
                        if (i9 != 0) {
                            if (uz1Var.i == null) {
                                ArrayList arrayList = new ArrayList();
                                ej6 ej6Var = this.r.P6;
                                int i10 = 0;
                                while (i10 < ej6Var.m()) {
                                    t57 t57Var4 = (t57) ej6Var.n(i10);
                                    if (!arrayList.contains(t57Var4) && !t57Var4.d.isEmpty()) {
                                        i7 = childCount;
                                        ec2Var3 = ec2Var;
                                        if (((y57) t57Var4.d.get(0)).k.grouped_id == uz1Var.c) {
                                            arrayList.add(t57Var4);
                                        }
                                    } else {
                                        i7 = childCount;
                                        ec2Var3 = ec2Var;
                                    }
                                    i10++;
                                    childCount = i7;
                                    ec2Var = ec2Var3;
                                }
                                i = childCount;
                                ec2Var2 = ec2Var;
                                if (currentMessagesGroup != null && !currentMessagesGroup.d.isEmpty() && !arrayList.contains(currentMessagesGroup)) {
                                    arrayList.add(currentMessagesGroup);
                                }
                                uz1Var.i = new float[0];
                                if (!arrayList.isEmpty()) {
                                    Collections.sort(arrayList, new kz0(this, b));
                                    uz1Var.f = Math.min(uz1Var.f, d((t57) arrayList.get(0)));
                                    int size = arrayList.size();
                                    int i11 = 0;
                                    float f6 = 1.0f;
                                    while (i11 < size) {
                                        Object obj = arrayList.get(i11);
                                        i11++;
                                        ArrayList arrayList2 = ((t57) obj).e;
                                        int size2 = arrayList2.size();
                                        int i12 = 0;
                                        while (i12 < size2) {
                                            Object obj2 = arrayList2.get(i12);
                                            i12++;
                                            int i13 = size;
                                            float f7 = ((q57) obj2).s;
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
                                        t57 t57Var5 = (t57) obj3;
                                        int length = uz1Var.i.length;
                                        hashMap.put(t57Var5, Integer.valueOf(length));
                                        ArrayList arrayList3 = t57Var5.e;
                                        if (arrayList3.isEmpty()) {
                                            i3 = size3;
                                            t57Var3 = currentMessagesGroup;
                                            float[] copyOf = Arrays.copyOf(uz1Var.i, length + 1);
                                            uz1Var.i = copyOf;
                                            y57 y57Var2 = (y57) t57Var5.d.get(0);
                                            if (!y57Var2.U2() && !y57Var2.I3()) {
                                                fArr = copyOf;
                                                i4 = i8;
                                                TLRPC.PhotoSize x = tc4.x(y57Var2.p0, gl.Z0(false), false, null, false);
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
                                            t57Var3 = currentMessagesGroup;
                                            i4 = i8;
                                        }
                                        int size4 = arrayList3.size();
                                        int i15 = 0;
                                        while (i15 < size4) {
                                            Object obj4 = arrayList3.get(i15);
                                            i15++;
                                            int i16 = ((q57) obj4).d + length;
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
                                            q57 q57Var = (q57) obj5;
                                            int i19 = q57Var.c;
                                            int i20 = size5;
                                            while (true) {
                                                if (i19 <= q57Var.d) {
                                                    float[] fArr3 = uz1Var.i;
                                                    int i21 = length + i19;
                                                    float f8 = fArr3[i21];
                                                    int i22 = i18;
                                                    float f9 = q57Var.f;
                                                    float f10 = q57Var.s;
                                                    if (f10 <= f2) {
                                                        f10 = 1.0f;
                                                    }
                                                    fArr3[i21] = Math.max(f8, (f10 * f9) / ((b4 - q57Var.c) + 1));
                                                    i19++;
                                                    i18 = i22;
                                                }
                                            }
                                            size5 = i20;
                                        }
                                        size3 = i3;
                                        currentMessagesGroup = t57Var3;
                                        i8 = i4;
                                    }
                                }
                                t57Var = currentMessagesGroup;
                                i2 = i8;
                            } else {
                                i = childCount;
                                t57Var = currentMessagesGroup;
                                i2 = i8;
                                ec2Var2 = ec2Var;
                            }
                            if (t57Var != null) {
                                t57Var2 = t57Var;
                            } else {
                                int e13 = y57Var.e1();
                                Iterator it = hashMap.keySet().iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        t57 t57Var6 = (t57) it.next();
                                        ArrayList arrayList4 = t57Var6.d;
                                        int size6 = arrayList4.size();
                                        int i23 = 0;
                                        while (i23 < size6) {
                                            Object obj6 = arrayList4.get(i23);
                                            i23++;
                                            if (((y57) obj6).e1() == e13) {
                                                t57Var2 = t57Var6;
                                                break;
                                            }
                                        }
                                    } else {
                                        t57Var2 = null;
                                        break;
                                    }
                                }
                            }
                            if (t57Var2 != null) {
                                num = (Integer) hashMap.get(t57Var2);
                            } else {
                                num = null;
                            }
                            if (num != null && (currentPosition != null || t57Var2.e.isEmpty())) {
                                ImageReceiver photoImage = ec2Var2.getPhotoImage();
                                if (!t57Var2.i && !y57Var.U2() && !y57Var.I3() && photoImage.O0 > f2 && photoImage.M0 >= f2 && photoImage.x() <= view.getHeight()) {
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
                            ec2Var4 = null;
                            c = 0;
                        }
                    }
                }
                i = childCount;
                i2 = i8;
                i8 = i2 + 1;
                childCount = i;
                ec2Var4 = null;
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
                uy0 uy0Var2 = this.r.zb;
                if (uy0Var2 != null) {
                    bb4Var = uy0Var2.a(i30, j3);
                } else {
                    bb4Var = null;
                }
                cb4 a = sne.a(j2, i30, j3, f21, f22, f23, f24, bb4Var);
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
        za4 za4Var = this.G;
        if (za4Var != null) {
            za4Var.a.e();
        }
        this.h.d(SystemClock.uptimeMillis());
    }

    public final long[] g(defpackage.y57 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz1.g(y57):long[]");
    }

    public final void h(long j) {
        if (this.I) {
            return;
        }
        this.I = true;
        gl.e3(this.f, j);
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
        gl.r(this.f);
        this.I = false;
        za4 za4Var = this.G;
        if (za4Var != null) {
            za4Var.a.b(false);
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a) {
            canvas.drawRect(this.c, pqb.Im);
            int i = 0;
            while (true) {
                LongSparseArray longSparseArray = this.e;
                if (i < longSparseArray.size()) {
                    canvas.drawRect(((uz1) longSparseArray.valueAt(i)).a, pqb.Jm);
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

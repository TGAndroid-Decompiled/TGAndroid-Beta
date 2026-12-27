package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import j$.util.DesugarCollections;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class zl8 implements vu8, t83, aq8, xje, t41, s78, ple, tz5, nw9, kn2, cv4, hka, ie9, uga, OnCompleteListener, j45, gfa {
    public final byte a;
    public Object b;

    public zl8(Context context) {
        boolean isEmpty;
        this.a = (byte) 25;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    synchronized (this) {
                        isEmpty = sharedPreferences.getAll().isEmpty();
                    }
                    if (!isEmpty) {
                        Log.i("FirebaseMessaging", "App restored, clearing state");
                        j();
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public final void A0() {
        ap8 ap8Var = ((bp8) this.b).a;
        if (ap8Var != null) {
            PhotoViewer photoViewer = ((mr8) ap8Var).a;
            if (photoViewer.g2 == 1) {
                photoViewer.K2 = true;
                photoViewer.C2();
            }
        }
    }

    public final void C(ka kaVar) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        byte b = kaVar.a;
        if (b != 1) {
            if (b != 2) {
                if (b != 4) {
                    if (b != 8) {
                        return;
                    }
                    recyclerView.y.W(recyclerView, kaVar.b, kaVar.d);
                    return;
                }
                recyclerView.y.Z(recyclerView, kaVar.b, kaVar.d, kaVar.c);
                return;
            }
            recyclerView.y.X(recyclerView, kaVar.b, kaVar.d);
            return;
        }
        recyclerView.y.U(recyclerView, kaVar.b, kaVar.d);
    }

    @Override
    public final void C1() {
        pz9 pz9Var = ((cx9) this.b).W;
        if (pz9Var != null) {
            uz9 uz9Var = pz9Var.a;
            iy9 iy9Var = uz9Var.U3;
            if (iy9Var != null) {
                iy9Var.g();
            }
            uz9Var.s3.onContentChanged();
        }
    }

    @Override
    public final void D(vl3 vl3Var) {
        u3e u3eVar = ((q3e) this.b).z0;
        HashSet hashSet = u3e.v1;
        u3eVar.Y0(vl3Var);
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        switch (this.a) {
            case 5:
                fz8 fz8Var = (fz8) this.b;
                t26 g = w9fVar.a.g(519);
                fz8Var.r = g;
                fz8Var.d.setPadding(g.a, g.b, g.c, g.d);
                fz8Var.c.requestLayout();
                return w9f.b;
            default:
                nxd nxdVar = (nxd) this.b;
                t26 g2 = w9fVar.a.g(519);
                nxdVar.n = g2;
                nxdVar.c.setPadding(g2.a, g2.b, g2.c, g2.d);
                nxdVar.b.requestLayout();
                return w9f.b;
        }
    }

    public final void E(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int W = recyclerView.e.W();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < W; i6++) {
            View V = recyclerView.e.V(i6);
            pp9 X = RecyclerView.X(V);
            if (X != null && !X.r() && (i4 = X.c) >= i && i4 < i5) {
                X.a(2);
                if (obj == null) {
                    X.a(1024);
                } else if ((X.l & 1024) == 0) {
                    if (X.m == null) {
                        ArrayList arrayList = new ArrayList();
                        X.m = arrayList;
                        X.n = DesugarCollections.unmodifiableList(arrayList);
                    }
                    X.m.add(obj);
                }
                ((bp9) V.getLayoutParams()).c = true;
            }
        }
        vl2 vl2Var = recyclerView.b;
        ArrayList arrayList2 = (ArrayList) vl2Var.e;
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            pp9 pp9Var = (pp9) arrayList2.get(size);
            if (pp9Var != null && (i3 = pp9Var.c) >= i && i3 < i5) {
                pp9Var.a(2);
                vl2Var.g(size);
            }
        }
        recyclerView.C0 = true;
    }

    public final void F(int i, int i2) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        int W = recyclerView.e.W();
        for (int i3 = 0; i3 < W; i3++) {
            pp9 X = RecyclerView.X(recyclerView.e.V(i3));
            if (X != null && !X.r() && X.c >= i) {
                X.n(i2, false);
                recyclerView.y0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            pp9 pp9Var = (pp9) arrayList.get(i4);
            if (pp9Var != null && pp9Var.c >= i) {
                pp9Var.n(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override
    public final qpd F0() {
        pz9 pz9Var = ((cx9) this.b).W;
        if (pz9Var == null) {
            return null;
        }
        return pz9Var.a.getTextSelectionHelper();
    }

    @Override
    public final boolean G(float f, float f2) {
        k1a k1aVar = (k1a) this.b;
        j1a j0 = k1aVar.j0(f, f2);
        j0 = (j0 == null || j0.b) ? null : null;
        k1aVar.g0 = j0;
        if (j0 != null) {
            return true;
        }
        return false;
    }

    public final void H(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = (RecyclerView) this.b;
        int W = recyclerView.e.W();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < W; i11++) {
            pp9 X = RecyclerView.X(recyclerView.e.V(i11));
            if (X != null && (i9 = X.c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    X.n(i2 - i, false);
                } else {
                    X.n(i5, false);
                }
                recyclerView.y0.f = true;
            }
        }
        ArrayList arrayList = (ArrayList) recyclerView.b.e;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            pp9 pp9Var = (pp9) arrayList.get(i12);
            if (pp9Var != null && (i8 = pp9Var.c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    pp9Var.n(i2 - i, false);
                } else {
                    pp9Var.n(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.B0 = true;
    }

    @Override
    public final boolean I(View view, float f, float f2) {
        k1a k1aVar = (k1a) this.b;
        if (k1aVar.g0 != null) {
            j1a j0 = k1aVar.j0(f, f2);
            j1a j1aVar = k1aVar.g0;
            if (j0 == j1aVar) {
                m2a m2aVar = k1aVar.a;
                pf2 pf2Var = m2aVar.F;
                if (pf2Var != null) {
                    pf2Var.l0(m2aVar.E, j1aVar.c);
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void L(int i) {
        boolean z;
        TLRPC.TL_exportedNoPaidMessagesToken c;
        lh9 lh9Var = ((hh9) this.b).e;
        if (lh9Var != null && lh9Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (lh9Var.c.d && i == 2) {
                b = 1;
            }
            lh9Var.d = b;
            SharedPreferences.Editor edit = lh9Var.f().edit();
            if (lh9Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = lh9Var.d;
            if (b2 == 0) {
                if (lh9Var.n != 0) {
                    ConnectionsManager.getInstance(lh9Var.a).cancelRequest(lh9Var.n, true);
                    lh9Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = lh9Var.c()) != null) {
                lh9Var.f = c;
                lh9Var.b.setFreeLink(lh9Var.d(c));
            }
            if (lh9Var.d != 1) {
                z2 = false;
            }
            lh9Var.n(false, z2);
        }
    }

    @Override
    public final void M(vh7 vh7Var) {
        switch (this.a) {
            case 0:
                ((vvb) ((fn8) this.b).u1).f(false);
                return;
            default:
                da9 da9Var = ((ProfileActivity) this.b).q0;
                if (da9Var != null && da9Var.a) {
                    da9Var.O.f(true, 0.0f);
                    da9Var.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final void N(int i, Drawable drawable) {
        byte b = this.a;
    }

    @Override
    public final void N0(CharSequence charSequence) {
        pz9 pz9Var = ((cx9) this.b).W;
        if (pz9Var != null && charSequence != null && charSequence.length() > 0) {
            pz9Var.a.D4(charSequence.toString());
        }
    }

    @Override
    public final void O() {
        ap8 ap8Var = ((bp8) this.b).a;
        if (ap8Var != null) {
            ((mr8) ap8Var).a.i0.invalidate();
        }
    }

    @Override
    public final boolean Q() {
        return true;
    }

    @Override
    public final void Y(boolean z) {
        ((bp8) this.b).c.setAspectLock(z);
    }

    @Override
    public final ppd Y0() {
        return (cx9) this.b;
    }

    @Override
    public final void a() {
        jq8 jq8Var = (jq8) this.b;
        jq8Var.a.k0();
        jq8Var.b.k0();
    }

    public final int b(int[] iArr, int i) {
        int[] iArr2;
        int b;
        f45 f45Var;
        int b2;
        short s;
        int[] iArr3;
        int i2;
        int length = iArr.length;
        e45 e45Var = (e45) this.b;
        short s2 = e45Var.e;
        f45 f45Var2 = e45Var.c;
        boolean z = e45Var.g;
        short s3 = e45Var.e;
        if (length < s2) {
            if (i >= 0 && i <= iArr.length) {
                int i3 = 0;
                for (int i4 : iArr) {
                    if (i4 < 0 || i4 >= s3) {
                        throw new Exception("Invalid codeword value");
                    }
                }
                int i5 = s3 - 1;
                int i6 = (z ? 1 : 0) % i5;
                if (i6 < 0) {
                    i6 += i5;
                }
                int[] iArr4 = null;
                for (int i7 = 0; i7 < i; i7++) {
                    int b3 = e45Var.b(iArr, i6);
                    if (b3 != 0) {
                        if (iArr4 == null) {
                            iArr4 = new int[i];
                        }
                        iArr4[(i - 1) - i7] = b3;
                    }
                    i6++;
                    if (i6 == i5) {
                        i6 = 0;
                    }
                }
                if (iArr4 == null) {
                    return 0;
                }
                f45 f45Var3 = new f45(e45Var, iArr4);
                int i8 = 1;
                f45 a = e45Var.a(i, 1);
                if (a.c() >= f45Var3.c()) {
                    f45 f45Var4 = e45Var.d;
                    f45 f45Var5 = f45Var2;
                    while (!f45Var3.d() && (f45Var3.c() << i8) >= i) {
                        if (!f45Var3.d()) {
                            int c = e45Var.c(f45Var3.b(f45Var3.c()));
                            f45 f45Var6 = f45Var2;
                            while (a.c() >= f45Var3.c() && !a.d()) {
                                int c2 = a.c() - f45Var3.c();
                                int e = e45Var.e(a.b(a.c()), c);
                                f45Var6 = f45Var6.a(e45Var.a(c2, e));
                                a = a.a(f45Var3.g(c2, e));
                                i8 = i8;
                            }
                            int i9 = i8;
                            f45 a2 = f45Var6.f(f45Var4).a(f45Var5);
                            if (!a.d() && a.c() >= f45Var3.c()) {
                                throw new IllegalStateException("Division algorithm failed to reduce polynomial? r: " + a + ", rLast: " + f45Var3);
                            }
                            f45 f45Var7 = a;
                            a = f45Var3;
                            f45Var3 = f45Var7;
                            f45Var5 = f45Var4;
                            f45Var4 = a2;
                            i8 = i9;
                        } else {
                            throw new Exception("r_{i-1} was zero");
                        }
                    }
                    int i10 = i8;
                    int b4 = f45Var4.b(0);
                    if (b4 != 0) {
                        int c3 = e45Var.c(b4);
                        f45 e2 = f45Var4.e(c3);
                        f45 e3 = f45Var3.e(c3);
                        if (!e3.d() && e3.c() < e2.c()) {
                            f45[] f45VarArr = new f45[2];
                            f45VarArr[0] = e2;
                            f45VarArr[i10] = e3;
                            f45 f45Var8 = f45VarArr[0];
                            f45 f45Var9 = f45VarArr[i10];
                            int c4 = f45Var8.c();
                            if (c4 == i10) {
                                iArr2 = new int[]{f45Var8.b(i10)};
                            } else {
                                int[] iArr5 = new int[c4];
                                int i11 = 0;
                                for (int i12 = 1; i12 < s3 && i11 < c4; i12++) {
                                    if (i12 == 0) {
                                        b = f45Var8.b(0);
                                    } else {
                                        e45 e45Var2 = f45Var8.a;
                                        b = e45Var2.b(f45Var8.b, e45Var2.d(i12));
                                    }
                                    if (b == 0) {
                                        iArr5[i11] = e45Var.c(i12);
                                        i11++;
                                    }
                                }
                                if (i11 == c4) {
                                    iArr2 = iArr5;
                                } else {
                                    throw new Exception("Error locator degree does not match number of roots");
                                }
                            }
                            int length2 = iArr2.length;
                            int[] iArr6 = new int[length2];
                            for (int i13 = 0; i13 < iArr2.length; i13++) {
                                int length3 = (iArr.length - 1) - e45Var.d(iArr2[i13]);
                                if (length3 >= 0) {
                                    iArr6[i13] = length3;
                                } else {
                                    throw new Exception("Bad error location");
                                }
                            }
                            int length4 = iArr2.length;
                            int[] iArr7 = new int[length4];
                            int i14 = s3 - 1;
                            int i15 = (z ? 1 : 0) % i14;
                            if (i15 < 0) {
                                i15 += i14;
                            }
                            int i16 = 0;
                            while (i16 < length4) {
                                int c5 = e45Var.c(iArr2[i16]);
                                int d = e45Var.d(c5);
                                int i17 = 1;
                                while (i3 < length4) {
                                    if (i16 != i3) {
                                        i17 = e45Var.e(i17, e45Var.f(iArr2[i3], d) ^ 1);
                                    }
                                    i3++;
                                }
                                if (c5 == 0) {
                                    b2 = f45Var9.b(0);
                                    f45Var = f45Var9;
                                } else {
                                    e45 e45Var3 = f45Var9.a;
                                    f45Var = f45Var9;
                                    b2 = e45Var3.b(f45Var9.b, e45Var3.d(c5));
                                }
                                int e4 = e45Var.e(b2, e45Var.c(i17));
                                iArr7[i16] = e4;
                                if (i15 != 0) {
                                    if (i15 == 1) {
                                        s = s3;
                                        iArr3 = iArr6;
                                    } else {
                                        s = s3;
                                        iArr3 = iArr6;
                                        int i18 = (int) ((d * i15) % i14);
                                        int[] iArr8 = e45Var.a;
                                        if (i18 >= 0 && i18 < iArr8.length) {
                                            i2 = iArr8[i18];
                                        } else {
                                            int i19 = s - 1;
                                            int i20 = i18 % i19;
                                            if (i20 < 0) {
                                                i20 += i19;
                                            }
                                            i2 = iArr8[i20];
                                        }
                                        c5 = i2;
                                    }
                                    iArr7[i16] = e45Var.e(e4, c5);
                                } else {
                                    s = s3;
                                    iArr3 = iArr6;
                                }
                                i16++;
                                s3 = s;
                                iArr6 = iArr3;
                                i3 = 0;
                                f45Var9 = f45Var;
                            }
                            int[] iArr9 = iArr6;
                            for (int i21 = 0; i21 < length2; i21++) {
                                int i22 = iArr9[i21];
                                iArr[i22] = iArr[i22] ^ iArr7[i21];
                            }
                            return iArr2.length;
                        }
                        throw new Exception("Error evaluator degree is not less than error locator degree");
                    }
                    throw new Exception("sigmaTilde(0) was zero");
                }
                lf8.d();
                return 0;
            }
            throw new Exception("Invalid number of error correction codewords");
        }
        throw new Exception("Received data length exceeds field maximum");
    }

    @Override
    public final jn0 c1() {
        return ((cx9) this.b).a;
    }

    @Override
    public final void d(u41 u41Var, e41 e41Var, lu0 lu0Var, h82 h82Var) {
        ((ru8) this.b).g(true, e41Var, lu0Var, h82Var);
    }

    @Override
    public final boolean d1() {
        pz9 pz9Var = ((cx9) this.b).W;
        if (pz9Var != null && pz9Var.a.e5()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(ix9 ix9Var) {
        pz9 pz9Var = ((cx9) this.b).W;
        if (pz9Var != null) {
            uz9 uz9Var = pz9Var.a;
            uz9Var.r4(ix9Var);
            uz9Var.s3.X(ix9Var, true);
        }
    }

    @Override
    public final java.lang.Object f(defpackage.dv4 r5, defpackage.p13 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl8.f(dv4, p13):java.lang.Object");
    }

    @Override
    public final void f2() {
        pz9 pz9Var = ((cx9) this.b).W;
        if (pz9Var != null) {
            pz9Var.a.f4();
        }
    }

    @Override
    public final void finish() {
        Point point = an.q;
        if (point.x > point.y) {
            ((q3e) this.b).z0.finishPreviewFragment();
        }
    }

    @Override
    public final void g(float f, float f2) {
        k1a k1aVar = (k1a) this.b;
        j1a j0 = k1aVar.j0(f, f2);
        j1a j1aVar = k1aVar.g0;
        if (j0 != j1aVar) {
            j1aVar = null;
        }
        k1aVar.m0(j1aVar);
    }

    @Override
    public final Object mo11get() {
        return new dsa((nsa) ((ie9) this.b).mo11get());
    }

    @Override
    public final CharSequence getContentDescription() {
        khe kheVar;
        g6b g6bVar = (g6b) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(g6bVar.s)) {
                sb.append(g6bVar.s);
            }
            f6b f6bVar = g6bVar.r;
            if (f6bVar != null && (kheVar = f6bVar.e) != null) {
                CharSequence charSequence = (CharSequence) kheVar.h(0, Integer.valueOf(g6bVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) g6bVar.r.e.h(-1, Integer.valueOf(g6bVar.r.b()));
                CharSequence charSequence3 = (CharSequence) g6bVar.r.e.h(1, Integer.valueOf(g6bVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            mk4.g(th, true);
            return g6bVar.s;
        }
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final int h0() {
        f6b f6bVar = ((g6b) this.b).r;
        if (f6bVar == null) {
            return 0;
        }
        int[] iArr = f6bVar.c;
        if (iArr != null) {
            return (iArr.length - 1) * f6bVar.d;
        }
        return f6bVar.a() - f6bVar.b();
    }

    @Override
    public final void i(String str) {
        ((jq8) this.b).u0(str);
    }

    @Override
    public final void invalidate() {
        ((PhotoViewer) this.b).i0.invalidate();
    }

    public final synchronized void j() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override
    public final void k(vh7 vh7Var) {
        switch (this.a) {
            case 0:
                ((vvb) ((fn8) this.b).u1).f(true);
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                profileActivity.a.P0(true);
                a79 a79Var = profileActivity.R;
                if (a79Var != null && a79Var.getCurrentListView() != null) {
                    profileActivity.R.getCurrentListView().P0(true);
                }
                profileActivity.g1.setBackgroundColor(gr2.f(0.1f, profileActivity.l2(profileActivity.h5.f), ord.u0(ord.U6, profileActivity.D0)));
                return;
        }
    }

    @Override
    public final void l(float f) {
        Point point = an.q;
        if (point.x > point.y) {
            ((q3e) this.b).z0.movePreviewFragment(f);
        }
    }

    @Override
    public final void m(u41 u41Var, e41 e41Var, f41 f41Var, ey eyVar) {
        ((ru8) this.b).g(false, e41Var, f41Var, eyVar);
    }

    @Override
    public final void n1(int i, int i2) {
        iy9 iy9Var;
        pz9 pz9Var = ((cx9) this.b).W;
        if (pz9Var != null && (iy9Var = pz9Var.a.U3) != null) {
            iy9Var.f(i, i2);
        }
    }

    @Override
    public final void o(boolean z, float f) {
        int[] iArr;
        int round;
        g6b g6bVar = (g6b) this.b;
        f6b f6bVar = g6bVar.r;
        if (f6bVar != null && g6bVar.n != null) {
            if (f6bVar.c != null) {
                double length = f * (iArr.length - 1);
                int j = Utilities.j((int) Math.floor(length), g6bVar.r.c.length - 1, 0);
                int j2 = Utilities.j((int) Math.ceil(length), g6bVar.r.c.length - 1, 0);
                int[] iArr2 = g6bVar.r.c;
                round = Math.round(an.Y1(Math.round(((float) (length - Math.floor(length))) * g6bVar.r.d) / g6bVar.r.d, iArr2[j], iArr2[j2]));
            } else {
                round = Math.round(((g6bVar.r.a() - g6bVar.r.b()) * f) + f6bVar.b());
            }
            int i = g6bVar.h;
            if (i != Integer.MIN_VALUE) {
                round = Math.max(round, i);
            }
            int i2 = g6bVar.f;
            if (i2 != round) {
                if (g6bVar.c(i2) != g6bVar.c(round)) {
                    an.c4(g6bVar.e);
                }
                g6bVar.f = round;
                g6bVar.e(round, true);
                qhe qheVar = g6bVar.n;
                if (qheVar != null) {
                    qheVar.a(Integer.valueOf(g6bVar.f));
                }
            }
        }
    }

    @Override
    public final void onComplete(Task task) {
        td1 td1Var = (td1) this.b;
        Exception exception = task.getException();
        if (exception == null) {
            if (task.isCanceled()) {
                td1Var.m(null);
                return;
            } else {
                td1Var.resumeWith(task.getResult());
                return;
            }
        }
        td1Var.resumeWith(new ov9(exception));
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((jud) this.b).c;
        if (scroller != null) {
            scroller.abortAnimation();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        jud judVar = (jud) this.b;
        Scroller scroller = judVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
            judVar.c.fling((int) judVar.c2, 0, Math.round(-f), Math.round(f2), 0, (int) judVar.b2, 0, Integer.MAX_VALUE);
            judVar.C0.postInvalidate();
            return true;
        }
        return true;
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        jud judVar = (jud) this.b;
        Scroller scroller = judVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        judVar.c2 = Utilities.i(judVar.c2 + f, judVar.b2, 0.0f);
        judVar.f1();
        judVar.C0.invalidate();
        return true;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        n39 n39Var = (n39) this.b;
        rle rleVar = n39Var.y;
        if (rleVar == null) {
            return;
        }
        boolean c0 = rleVar.c0();
        m39 m39Var = n39Var.Q;
        if (c0) {
            an.h3(m39Var);
        } else {
            an.r(m39Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        k7a k7aVar = ((n39) this.b).x;
        if (k7aVar != null) {
            float f2 = i / i2;
            if (Math.abs(k7aVar.D0 - f2) >= 1.0E-4f) {
                k7aVar.D0 = f2;
                k7aVar.requestLayout();
            }
        }
    }

    @Override
    public final void p(float f, float f2) {
        m2a m2aVar;
        pf2 pf2Var;
        k1a k1aVar = (k1a) this.b;
        j1a j1aVar = k1aVar.g0;
        if (j1aVar != null && (pf2Var = (m2aVar = k1aVar.a).F) != null) {
            pf2Var.I0(m2aVar.E, j1aVar.c);
        }
    }

    @Override
    public final boolean q() {
        return true;
    }

    @Override
    public final void s() {
        cx9 cx9Var = (cx9) this.b;
        pz9 pz9Var = cx9Var.W;
        if (pz9Var != null) {
            pz9Var.a.c4(cx9Var.a);
        }
    }

    @Override
    public final void u() {
        k1a k1aVar = (k1a) this.b;
        k1aVar.m0(k1aVar.g0);
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
        switch (this.a) {
            case 8:
                ha9 ha9Var = ((ka9) this.b).h.K0;
                if (ha9Var != null) {
                    ha9Var.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void v0(boolean z) {
        ap8 ap8Var = ((bp8) this.b).a;
        if (ap8Var != null) {
            ((mr8) ap8Var).b(z);
        }
    }

    @Override
    public final void w() {
        k1a k1aVar = (k1a) this.b;
        k1aVar.m0(null);
        k1aVar.g0 = null;
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        qj9 x;
        switch (this.a) {
            case 8:
                return;
            default:
                boolean[] zArr = (boolean[]) this.b;
                if (z && (x = imageReceiver.x()) != null && !zArr[0]) {
                    x.J(0, false, false);
                    an.h3(new i55(x, (byte) 0));
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    @Override
    public final TextureView z() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void onRenderedFirstFrame() {
    }

    @Override
    public final void A() {
    }

    @Override
    public final void x() {
    }

    private final void J(ImageReceiver imageReceiver) {
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override
    public final void onRenderedFirstFrame(nl nlVar) {
    }

    @Override
    public final void onSeekFinished(nl nlVar) {
    }

    @Override
    public final void onSeekStarted(nl nlVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    private final void B(int i, Drawable drawable) {
    }

    private final void t(int i, Drawable drawable) {
    }

    @Override
    public final void onError(rle rleVar, Exception exc) {
    }

    @Override
    public final void K(View view, float f, float f2) {
    }

    @Override
    public final void c(View view, float f, float f2) {
    }

    @Override
    public final void h(View view, float f, float f2) {
    }

    public zl8(kc5 kc5Var) {
        this.a = (byte) 10;
        this.b = (crf) kc5Var.b;
    }

    public zl8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public zl8(byte b) {
        this.a = b;
    }

    public zl8(ArrayList arrayList) {
        this.a = (byte) 23;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    private final void r(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}

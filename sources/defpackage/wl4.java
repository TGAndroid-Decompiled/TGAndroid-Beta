package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.google.firebase.messaging.FirebaseMessaging;
import j$.util.Objects;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
public final class wl4 implements aa3, yh8, eb4 {
    public static final vl4 e = new Object();
    public static wl4 f;
    public boolean a;
    public Object b;
    public Object c;
    public Object d;

    public wl4(View view) {
        ml[] mlVarArr = {new ml(), new ml(), new ml()};
        this.b = mlVarArr;
        this.c = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        this.d = animatorSet;
        animatorSet.playTogether(o(mlVarArr[0], 0, 255, 0, 300), o(mlVarArr[1], 0, 255, 150, 300), o(mlVarArr[2], 0, 255, 300, 300), o(mlVarArr[0], 255, 0, 1000, 400), o(mlVarArr[1], 255, 0, 1000, 400), o(mlVarArr[2], 255, 0, 1000, 400));
        animatorSet.addListener(new k8(this, view));
    }

    public static double K(ul4 ul4Var, ul4 ul4Var2) {
        double d = ul4Var.a - ul4Var2.a;
        double d2 = ul4Var.b - ul4Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void a(wm7[][][] wm7VarArr, int i, wm7 wm7Var) {
        wm7[] wm7VarArr2 = wm7VarArr[i + wm7Var.d][wm7Var.c];
        gn7 gn7Var = wm7Var.a;
        int ordinal = gn7Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        c = 0;
                    } else {
                        lm4.i(gn7Var, "Illegal mode ");
                        return;
                    }
                } else {
                    c = 3;
                }
            } else {
                c = 1;
            }
        }
        wm7 wm7Var2 = wm7VarArr2[c];
        if (wm7Var2 != null && wm7Var2.f <= wm7Var.f) {
            return;
        }
        wm7VarArr2[c] = wm7Var;
    }

    public static boolean g(gn7 gn7Var, char c) {
        int i;
        int ordinal = gn7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        return l64.c(String.valueOf(c));
                    }
                    return false;
                }
            } else {
                int[] iArr = l64.a;
                if (c < '`') {
                    i = iArr[c];
                } else {
                    i = -1;
                }
                if (i == -1) {
                    return false;
                }
            }
        } else if (c < '0' || c > '9') {
            return false;
        }
        return true;
    }

    public static boolean k(hd0 hd0Var) {
        if (hd0Var.a == null && hd0Var.b == null) {
            return false;
        }
        return true;
    }

    public static float m(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean s(int[] iArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i < 5) {
                int i3 = iArr[i];
                if (i3 == 0) {
                    break;
                }
                i2 += i3;
                i++;
            } else if (i2 >= 7) {
                float f2 = i2 / 7.0f;
                float f3 = f2 / 2.0f;
                if (Math.abs(f2 - iArr[0]) >= f3 || Math.abs(f2 - iArr[1]) >= f3 || Math.abs((f2 * 3.0f) - iArr[2]) >= 3.0f * f3 || Math.abs(f2 - iArr[3]) >= f3 || Math.abs(f2 - iArr[4]) >= f3) {
                    break;
                }
                return true;
            }
        }
        return false;
    }

    public static wl4 t() {
        wl4 wl4Var = f;
        if (wl4Var == null) {
            ?? obj = new Object();
            f = obj;
            return obj;
        }
        return wl4Var;
    }

    public static hoc v(int i) {
        int F = dt8.F(i);
        if (F != 0) {
            if (F != 1) {
                return hoc.c(40);
            }
            return hoc.c(26);
        }
        return hoc.c(9);
    }

    public final Boolean A() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        jm4 jm4Var = ((FirebaseMessaging) this.d).a;
        jm4Var.a();
        Context context = jm4Var.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final ks4 B() {
        ks4 ks4Var = (ks4) this.d;
        if (ks4Var != null) {
            return ks4Var;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = n(i3, 8, i2);
        }
        int n = n(8, 7, n(8, 8, n(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            n = n(8, i4, n);
        }
        int i5 = ((bl0) this.b).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = n(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = n(i8, 8, i);
        }
        ks4 a = ks4.a(n, i);
        if (a == null) {
            a = ks4.a(n ^ 21522, i ^ 21522);
        }
        this.d = a;
        if (a != null) {
            return a;
        }
        throw js4.a();
    }

    @Override
    public final void C() {
        SparseArray sparseArray = (SparseArray) this.d;
        ((eb4) this.b).C();
        if (this.a) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((xob) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    public final hoc D() {
        hoc hocVar = (hoc) this.c;
        if (hocVar != null) {
            return hocVar;
        }
        int i = ((bl0) this.b).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return hoc.c(i2);
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = n(i7, i6, i5);
            }
        }
        hoc b = hoc.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.c = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = n(i8, i9, i4);
            }
        }
        hoc b2 = hoc.b(i4);
        if (b2 != null && (b2.a << 2) + 17 == i) {
            this.c = b2;
            return b2;
        }
        throw js4.a();
    }

    public final void E() {
        if (((ks4) this.d) != null) {
            int i = dt8.G(8)[((ks4) this.d).b];
            bl0 bl0Var = (bl0) this.b;
            int i2 = bl0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (zu2.a(i, i3, i4)) {
                        bl0Var.a(i4, i3);
                    }
                }
            }
        }
    }

    public final void F(View view) {
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.remove(view);
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.d).cancel();
        }
    }

    public final void G() {
        if (!this.a) {
            return;
        }
        ((crb) this.d).e(new uz(this, (byte) 2));
        this.a = false;
    }

    public final boolean H(String str, String str2) {
        synchronized (this) {
            if (!((i46) ((AtomicMarkableReference) this.b).getReference()).c(str, str2)) {
                return false;
            }
            AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.b;
            atomicMarkableReference.set((i46) atomicMarkableReference.getReference(), true);
            fub fubVar = new fub(this, (byte) 29);
            AtomicReference atomicReference = (AtomicReference) this.c;
            while (!atomicReference.compareAndSet(null, fubVar)) {
                if (atomicReference.get() != null) {
                    return true;
                }
            }
            ((y23) ((w37) ((it2) this.d).b).c).a(fubVar);
            return true;
        }
    }

    public final void I(boolean z) {
        if (!((boolean[]) this.c)[0]) {
            yxc yxcVar = (yxc) ((oy) this.d).d;
            yxcVar.K3 = z;
            yxcVar.invalidate();
        }
    }

    public final void J(ViewGroup viewGroup, ayb aybVar, hd0 hd0Var, fd0 fd0Var) {
        Objects.requireNonNull(viewGroup);
        Context context = viewGroup.getContext();
        if (((ViewGroup) this.b) != viewGroup) {
            if (this.a) {
                int i = md0.G;
                ((cd0) this.d).b(false);
            }
            this.b = viewGroup;
            this.c = (WindowManager) context.getSystemService(WindowManager.class);
            cd0 cd0Var = new cd0(this, context, aybVar, fd0Var);
            this.d = cd0Var;
            m0 m0Var = new m0(this, (byte) 27);
            WeakHashMap weakHashMap = trc.a;
            lrc.i(cd0Var, m0Var);
        }
        ((cd0) this.d).a(hd0Var);
        if (!this.a) {
            if (((cd0) this.d).getParent() != null) {
                ((WindowManager) this.c).removeView((cd0) this.d);
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 0, -3);
            layoutParams.softInputMode = 16;
            layoutParams.flags |= -1945959040;
            bm.m(layoutParams);
            bm.v3((WindowManager) this.c, (cd0) this.d, layoutParams);
            ((WindowManager) this.c).addView((cd0) this.d, layoutParams);
            viewGroup.requestDisallowInterceptTouchEvent(true);
            this.a = true;
        }
    }

    public final void L(Runnable runnable, Executor executor) {
        synchronized (this.b) {
            if (this.a) {
                ((ArrayDeque) this.c).add(new yvf(runnable, executor));
                return;
            }
            this.a = true;
            O(runnable, executor);
        }
    }

    public final void M(SpannableString spannableString, int i) {
        ml[] mlVarArr = (ml[]) this.b;
        int i2 = i + 1;
        spannableString.setSpan(mlVarArr[0], i, i2, 0);
        int i3 = i + 2;
        spannableString.setSpan(mlVarArr[1], i2, i3, 0);
        spannableString.setSpan(mlVarArr[2], i3, i + 3, 0);
    }

    public final void N() {
        synchronized (this.b) {
            if (((ArrayDeque) this.c).isEmpty()) {
                this.a = false;
                return;
            }
            yvf yvfVar = (yvf) ((ArrayDeque) this.c).remove();
            O(yvfVar.b, yvfVar.a);
        }
    }

    public final void O(Runnable runnable, Executor executor) {
        try {
            executor.execute(new ww4(this, runnable, (byte) 24));
        } catch (RejectedExecutionException unused) {
            N();
        }
    }

    public final void b(defpackage.hoc r13, defpackage.wm7[][][] r14, int r15, defpackage.wm7 r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl4.b(hoc, wm7[][][], int, wm7):void");
    }

    public final void c(View view) {
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.d).start();
        }
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    @Override
    public final ca3 createDataSource() {
        le3 le3Var = new le3((String) this.d, 8000, 8000, this.a, (yt4) this.b);
        ddc ddcVar = (ddc) this.c;
        if (ddcVar != null) {
            le3Var.addTransferListener(ddcVar);
        }
        return le3Var;
    }

    public final void d(w9d w9dVar) {
        ArrayList arrayList = (ArrayList) u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y95 y95Var = (y95) obj;
            try {
                try {
                    bm.f3(new nv6(y95Var.c, (v9d) this.b, y95Var.a, "websocket error: ".concat(z95.b(w9dVar)), (byte) 25));
                } catch (Throwable unused) {
                    y95Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override
    public final boolean e() {
        return ((ju5) this.d).b.e();
    }

    public final void f() {
        ArrayList arrayList = (ArrayList) u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y95 y95Var = (y95) obj;
            try {
                try {
                    y95Var.getClass();
                } catch (Throwable unused) {
                    y95Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override
    public final void l(int i, boolean z, boolean z2) {
        String str;
        ArrayList arrayList = (ArrayList) this.c;
        ju5 ju5Var = (ju5) this.d;
        HashMap hashMap = (HashMap) this.b;
        if (!hashMap.isEmpty() && ju5Var.b != null && !this.a && !z) {
            this.a = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                if (obj instanceof yu6) {
                    yu6 yu6Var = (yu6) obj;
                    String str2 = yu6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.l = yu6Var;
                    }
                    obj2.k = yu6Var.s;
                    obj2.e = yu6Var.c;
                    CharSequence charSequence = yu6Var.I;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    } else {
                        str = null;
                    }
                    obj2.d = str;
                    obj2.i = yu6Var.n;
                    obj2.j = yu6Var.r;
                    obj2.h = yu6Var.x;
                }
            }
            ju5Var.e(arrayList2, false);
        }
    }

    @Override
    public final fcc m0(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.d;
        eb4 eb4Var = (eb4) this.b;
        if (i2 != 3 && i2 != 5) {
            this.a = true;
        }
        if (i2 != 3) {
            return eb4Var.m0(i, i2);
        }
        xob xobVar = (xob) sparseArray.get(i);
        if (xobVar != null) {
            return xobVar;
        }
        xob xobVar2 = new xob(eb4Var.m0(i, i2), (uob) this.c);
        sparseArray.put(i, xobVar2);
        return xobVar2;
    }

    public final int n(int i, int i2, int i3) {
        boolean b;
        boolean z = this.a;
        bl0 bl0Var = (bl0) this.b;
        if (z) {
            b = bl0Var.b(i2, i);
        } else {
            b = bl0Var.b(i, i2);
        }
        int i4 = i3 << 1;
        if (b) {
            return i4 | 1;
        }
        return i4;
    }

    public final ValueAnimator o(ml mlVar, int i, int i2, int i3, int i4) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new fl(this, mlVar, (byte) 15));
        ofInt.setDuration(i4);
        ofInt.setStartDelay(i3);
        ofInt.setInterpolator(f73.f);
        return ofInt;
    }

    public final lp3 p(hoc hocVar) {
        int i;
        String str = (String) this.b;
        int length = str.length();
        CharsetEncoder[] charsetEncoderArr = ((yv3) this.c).a;
        wm7[][][] wm7VarArr = (wm7[][][]) Array.newInstance(wm7.class, length + 1, charsetEncoderArr.length, 4);
        b(hocVar, wm7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    wm7 wm7Var = wm7VarArr[i2][i3][i4];
                    if (wm7Var != null && i2 < length) {
                        b(hocVar, wm7VarArr, i2, wm7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                wm7 wm7Var2 = wm7VarArr[length][i8][i9];
                if (wm7Var2 != null && (i = wm7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new lp3(this, hocVar, wm7VarArr[length][i5][i7]);
        }
        throw new Exception(jo4.x("Internal error: failed to encode \"", str, "\""));
    }

    public final uy6 q(UUID uuid, a94 a94Var) {
        String str;
        String str2 = a94Var.b;
        if (this.a || TextUtils.isEmpty(str2)) {
            str2 = (String) this.c;
        }
        if (!TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = a71.f;
            if (uuid2.equals(uuid)) {
                str = "text/xml";
            } else if (a71.d.equals(uuid)) {
                str = "application/json";
            } else {
                str = "application/octet-stream";
            }
            hashMap.put("Content-Type", str);
            if (uuid2.equals(uuid)) {
                hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
            }
            synchronized (((HashMap) this.d)) {
                hashMap.putAll((HashMap) this.d);
            }
            return wue.a(((wl4) this.b).createDataSource(), str2, a94Var.a, hashMap);
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = Uri.EMPTY;
        m7f.l(uri, "The uri must be set.");
        throw new vy6(new ia3(uri, 1, null, map, 0L, -1L, null, 0), uri, oi9.h, 0L, new IllegalStateException("No license URL"));
    }

    public final uy6 r(b94 b94Var) {
        boolean z;
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), b94Var.a, "\"}".getBytes(charset)};
        long j = 0;
        for (int i = 0; i < 3; i++) {
            j += bArr[i].length;
        }
        int i2 = (int) j;
        if (j == i2) {
            z = true;
        } else {
            z = false;
        }
        m7f.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        ca3 createDataSource = ((wl4) this.b).createDataSource();
        String str = b94Var.b;
        String u67Var = u67.i.toString();
        String valueOf = String.valueOf(i2);
        u7e.a("Content-Length", valueOf);
        return wue.a(createDataSource, str, bArr2, oi9.g(2, new Object[]{"Content-Type", u67Var, "Content-Length", valueOf}, null));
    }

    public final List u() {
        synchronized (((ArrayList) this.c)) {
            if (!this.a) {
                return (ArrayList) this.d;
            }
            ArrayList arrayList = new ArrayList(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList.add((y95) obj);
            }
            this.d = arrayList;
            this.a = false;
            return arrayList;
        }
    }

    public final boolean w(int i, int i2, int[] iArr) {
        float f2;
        char c;
        float f3;
        ?? r16;
        char c2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = (ArrayList) this.c;
        boolean z = false;
        char c3 = 2;
        char c4 = 3;
        int i6 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int m = (int) m(iArr, i2);
        int i7 = iArr[2];
        bl0 bl0Var = (bl0) this.b;
        int i8 = bl0Var.b;
        int i9 = bl0Var.a;
        int[] iArr2 = (int[]) this.d;
        Arrays.fill(iArr2, 0);
        int i10 = i;
        while (true) {
            f2 = Float.NaN;
            if (i10 >= 0) {
                if (bl0Var.b(m, i10)) {
                    iArr2[2] = iArr2[2] + 1;
                    i10--;
                } else {
                    while (i10 >= 0 && !bl0Var.b(m, i10)) {
                        c = c3;
                        int i11 = iArr2[1];
                        if (i11 > i7) {
                            break;
                        }
                        iArr2[1] = i11 + 1;
                        i10--;
                        c3 = c;
                    }
                    c = c3;
                    if (i10 >= 0 && iArr2[1] <= i7) {
                        while (i10 >= 0 && bl0Var.b(m, i10)) {
                            int i12 = iArr2[0];
                            if (i12 > i7) {
                                break;
                            }
                            iArr2[0] = i12 + 1;
                            i10--;
                        }
                        if (iArr2[0] <= i7) {
                            int i13 = i + 1;
                            while (i13 < i8 && bl0Var.b(m, i13)) {
                                iArr2[c] = iArr2[c] + 1;
                                i13++;
                            }
                            if (i13 != i8) {
                                while (i13 < i8 && !bl0Var.b(m, i13)) {
                                    int i14 = iArr2[3];
                                    if (i14 >= i7) {
                                        break;
                                    }
                                    iArr2[3] = i14 + 1;
                                    i13++;
                                }
                                if (i13 != i8 && iArr2[3] < i7) {
                                    while (i13 < i8 && bl0Var.b(m, i13)) {
                                        int i15 = iArr2[4];
                                        if (i15 >= i7) {
                                            break;
                                        }
                                        iArr2[4] = i15 + 1;
                                        i13++;
                                    }
                                    int i16 = iArr2[4];
                                    if (i16 < i7 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i16) - i6) * 5 < (i6 << 1) && s(iArr2)) {
                                        f3 = m(iArr2, i13);
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                c = 2;
                break;
            }
        }
        f3 = Float.NaN;
        if (!Float.isNaN(f3)) {
            int i17 = (int) f3;
            int i18 = iArr[c];
            Arrays.fill(iArr2, 0);
            int i19 = m;
            while (true) {
                if (i19 < 0) {
                    break;
                } else if (bl0Var.b(i19, i17)) {
                    iArr2[c] = iArr2[c] + 1;
                    i19--;
                } else {
                    while (i19 >= 0 && !bl0Var.b(i19, i17)) {
                        int i20 = iArr2[1];
                        if (i20 > i18) {
                            break;
                        }
                        iArr2[1] = i20 + 1;
                        i19--;
                    }
                    if (i19 >= 0 && iArr2[1] <= i18) {
                        while (i19 >= 0 && bl0Var.b(i19, i17)) {
                            int i21 = iArr2[0];
                            if (i21 > i18) {
                                break;
                            }
                            iArr2[0] = i21 + 1;
                            i19--;
                        }
                        if (iArr2[0] <= i18) {
                            int i22 = m + 1;
                            while (i22 < i9 && bl0Var.b(i22, i17)) {
                                iArr2[c] = iArr2[c] + 1;
                                i22++;
                            }
                            if (i22 != i9) {
                                while (i22 < i9 && !bl0Var.b(i22, i17)) {
                                    int i23 = iArr2[3];
                                    if (i23 >= i18) {
                                        break;
                                    }
                                    iArr2[3] = i23 + 1;
                                    i22++;
                                }
                                if (i22 != i9 && iArr2[3] < i18) {
                                    while (i22 < i9 && bl0Var.b(i22, i17)) {
                                        int i24 = iArr2[4];
                                        if (i24 >= i18) {
                                            break;
                                        }
                                        iArr2[4] = i24 + 1;
                                        i22++;
                                    }
                                    int i25 = iArr2[4];
                                    if (i25 < i18 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i25) - i6) * 5 < i6 && s(iArr2)) {
                                        f2 = m(iArr2, i22);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            float f4 = f2;
            if (!Float.isNaN(f4)) {
                int i26 = (int) f4;
                Arrays.fill(iArr2, 0);
                int i27 = 0;
                while (i17 >= i27 && i26 >= i27) {
                    r16 = z;
                    if (!bl0Var.b(i26 - i27, i17 - i27)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i27++;
                    z = r16 == true ? 1 : 0;
                }
                r16 = z;
                if (iArr2[c] != 0) {
                    while (i17 >= i27 && i26 >= i27 && !bl0Var.b(i26 - i27, i17 - i27)) {
                        iArr2[1] = iArr2[1] + 1;
                        i27++;
                    }
                    if (iArr2[1] != 0) {
                        while (i17 >= i27 && i26 >= i27 && bl0Var.b(i26 - i27, i17 - i27)) {
                            iArr2[r16] = iArr2[r16] + 1;
                            i27++;
                        }
                        if (iArr2[r16] != 0) {
                            int i28 = bl0Var.b;
                            int i29 = 1;
                            while (true) {
                                int i30 = i17 + i29;
                                c2 = c4;
                                if (i30 >= i28 || (i5 = i26 + i29) >= i9 || !bl0Var.b(i5, i30)) {
                                    break;
                                }
                                iArr2[c] = iArr2[c] + 1;
                                i29++;
                                c4 = c2;
                            }
                            while (true) {
                                int i31 = i17 + i29;
                                if (i31 >= i28 || (i4 = i26 + i29) >= i9 || bl0Var.b(i4, i31)) {
                                    break;
                                }
                                iArr2[c2] = iArr2[c2] + 1;
                                i29++;
                            }
                            if (iArr2[c2] != 0) {
                                while (true) {
                                    int i32 = i17 + i29;
                                    if (i32 >= i28 || (i3 = i26 + i29) >= i9 || !bl0Var.b(i3, i32)) {
                                        break;
                                    }
                                    iArr2[4] = iArr2[4] + 1;
                                    i29++;
                                }
                                if (iArr2[4] != 0) {
                                    int i33 = r16;
                                    int i34 = i33;
                                    while (i33 < 5) {
                                        int i35 = iArr2[i33];
                                        if (i35 != 0) {
                                            i34 += i35;
                                            i33++;
                                        } else {
                                            return r16;
                                        }
                                    }
                                    if (i34 >= 7) {
                                        float f5 = i34 / 7.0f;
                                        float f6 = f5 / 1.333f;
                                        if (Math.abs(f5 - iArr2[r16]) < f6 && Math.abs(f5 - iArr2[1]) < f6 && Math.abs((f5 * 3.0f) - iArr2[c]) < 3.0f * f6 && Math.abs(f5 - iArr2[c2]) < f6 && Math.abs(f5 - iArr2[4]) < f6) {
                                            float f7 = i6 / 7.0f;
                                            for (int i36 = r16; i36 < arrayList.size(); i36++) {
                                                ul4 ul4Var = (ul4) arrayList.get(i36);
                                                float f8 = ul4Var.c;
                                                float f9 = ul4Var.a;
                                                float f10 = ul4Var.b;
                                                if (Math.abs(f3 - f10) <= f7 && Math.abs(f4 - f9) <= f7) {
                                                    float abs = Math.abs(f7 - f8);
                                                    if (abs <= 1.0f || abs <= f8) {
                                                        int i37 = ul4Var.d;
                                                        int i38 = i37 + 1;
                                                        float f11 = i37;
                                                        float f12 = (f9 * f11) + f4;
                                                        float f13 = i38;
                                                        arrayList.set(i36, new ul4(f12 / f13, o40.A(f11, f10, f3, f13), o40.A(f11, ul4Var.c, f7, f13), i38));
                                                        return true;
                                                    }
                                                }
                                            }
                                            arrayList.add(new ul4(f4, f3, f7, 1));
                                            return true;
                                        }
                                        return r16;
                                    }
                                    return r16;
                                }
                                return r16;
                            }
                            return r16;
                        }
                        return r16;
                    }
                    return r16;
                }
                return r16;
            }
        }
        return false;
    }

    @Override
    public final void w0(y7a y7aVar) {
        ((eb4) this.b).w0(y7aVar);
    }

    public final boolean x() {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int size2 = arrayList.size();
        float f2 = 0.0f;
        int i = 0;
        int i2 = 0;
        float f3 = 0.0f;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ul4 ul4Var = (ul4) obj;
            if (ul4Var.d >= 2) {
                i++;
                f3 += ul4Var.c;
            }
        }
        if (i >= 3) {
            float f4 = f3 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f2 += Math.abs(((ul4) obj2).c - f4);
            }
            if (f2 <= f3 * 0.05f) {
                return true;
            }
        }
        return false;
    }

    public final synchronized void y() {
        if (this.a) {
            return;
        }
        Boolean A = A();
        this.c = A;
        if (A == null) {
            ((w74) ((kob) this.b)).a(new lm4((byte) 2));
        }
        this.a = true;
    }

    public final synchronized boolean z() {
        boolean h;
        y();
        Boolean bool = (Boolean) this.c;
        if (bool != null) {
            h = bool.booleanValue();
        } else {
            h = ((FirebaseMessaging) this.d).a.h();
        }
        return h;
    }

    @Override
    public final void h() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void i(Editable editable) {
    }

    public wl4(eb4 eb4Var, uob uobVar) {
        this.b = eb4Var;
        this.c = uobVar;
        this.d = new SparseArray();
    }

    public wl4(bl0 bl0Var, byte b) {
        switch (b) {
            case 3:
                int i = bl0Var.b;
                if (i >= 21 && (i & 3) == 1) {
                    this.b = bl0Var;
                    return;
                }
                throw js4.a();
            default:
                this.b = bl0Var;
                this.c = new ArrayList();
                this.d = new int[5];
                return;
        }
    }

    public wl4(byte b) {
        switch (b) {
            case 14:
                this.b = new Object();
                this.c = new ArrayDeque();
                this.d = new AtomicReference();
                return;
            default:
                this.b = new yt4((byte) 3);
                return;
        }
    }

    public wl4(it2 it2Var, boolean z) {
        this.d = it2Var;
        this.c = new AtomicReference(null);
        this.a = z;
        this.b = new AtomicMarkableReference(new i46(z ? 8192 : 1024), false);
    }
}

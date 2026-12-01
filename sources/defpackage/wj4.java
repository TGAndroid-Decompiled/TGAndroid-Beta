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
public final class wj4 implements l83, od8, m94 {
    public static final vj4 e = new Object();
    public static wj4 f;
    public boolean a;
    public Object b;
    public Object c;
    public Object d;

    public wj4(View view) {
        rk[] rkVarArr = {new rk(), new rk(), new rk()};
        this.b = rkVarArr;
        this.c = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        this.d = animatorSet;
        animatorSet.playTogether(m(rkVarArr[0], 0, 255, 0, 300), m(rkVarArr[1], 0, 255, 150, 300), m(rkVarArr[2], 0, 255, 300, 300), m(rkVarArr[0], 255, 0, 1000, 400), m(rkVarArr[1], 255, 0, 1000, 400), m(rkVarArr[2], 255, 0, 1000, 400));
        animatorSet.addListener(new i8(this, view));
    }

    public static double K(uj4 uj4Var, uj4 uj4Var2) {
        double d = uj4Var.a - uj4Var2.a;
        double d2 = uj4Var.b - uj4Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void a(qj7[][][] qj7VarArr, int i, qj7 qj7Var) {
        qj7[] qj7VarArr2 = qj7VarArr[i + qj7Var.d][qj7Var.c];
        ak7 ak7Var = qj7Var.a;
        int ordinal = ak7Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        c = 0;
                    } else {
                        kk4.h(ak7Var, "Illegal mode ");
                        return;
                    }
                } else {
                    c = 3;
                }
            } else {
                c = 1;
            }
        }
        qj7 qj7Var2 = qj7VarArr2[c];
        if (qj7Var2 != null && qj7Var2.f <= qj7Var.f) {
            return;
        }
        qj7VarArr2[c] = qj7Var;
    }

    public static boolean i(ak7 ak7Var, char c) {
        int i;
        int ordinal = ak7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 4) {
                    if (ordinal == 6) {
                        return s44.c(String.valueOf(c));
                    }
                    return false;
                }
            } else {
                int[] iArr = s44.a;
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

    public static boolean j(ic0 ic0Var) {
        if (ic0Var.a == null && ic0Var.b == null) {
            return false;
        }
        return true;
    }

    public static float k(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean r(int[] iArr) {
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

    public static wj4 t() {
        wj4 wj4Var = f;
        if (wj4Var == null) {
            ?? obj = new Object();
            f = obj;
            return obj;
        }
        return wj4Var;
    }

    public static yic v(int i) {
        int F = vo8.F(i);
        if (F != 0) {
            if (F != 1) {
                return yic.c(40);
            }
            return yic.c(26);
        }
        return yic.c(9);
    }

    public final Boolean A() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        ik4 ik4Var = ((FirebaseMessaging) this.d).a;
        ik4Var.a();
        Context context = ik4Var.a;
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

    @Override
    public final void B() {
        SparseArray sparseArray = (SparseArray) this.d;
        ((m94) this.b).B();
        if (this.a) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((sjb) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    public final lq4 C() {
        lq4 lq4Var = (lq4) this.d;
        if (lq4Var != null) {
            return lq4Var;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = l(i3, 8, i2);
        }
        int l = l(8, 7, l(8, 8, l(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            l = l(8, i4, l);
        }
        int i5 = ((ck0) this.b).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = l(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = l(i8, 8, i);
        }
        lq4 a = lq4.a(l, i);
        if (a == null) {
            a = lq4.a(l ^ 21522, i ^ 21522);
        }
        this.d = a;
        if (a != null) {
            return a;
        }
        throw kq4.a();
    }

    public final yic D() {
        yic yicVar = (yic) this.c;
        if (yicVar != null) {
            return yicVar;
        }
        int i = ((ck0) this.b).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return yic.c(i2);
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = l(i7, i6, i5);
            }
        }
        yic b = yic.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.c = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = l(i8, i9, i4);
            }
        }
        yic b2 = yic.b(i4);
        if (b2 != null && (b2.a << 2) + 17 == i) {
            this.c = b2;
            return b2;
        }
        throw kq4.a();
    }

    public final void E() {
        if (((lq4) this.d) != null) {
            int i = vo8.G(8)[((lq4) this.d).b];
            ck0 ck0Var = (ck0) this.b;
            int i2 = ck0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (et2.a(i, i3, i4)) {
                        ck0Var.a(i4, i3);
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
        ((wlb) this.d).e(new rz(this, (byte) 1));
        this.a = false;
    }

    public final boolean H(String str, String str2) {
        synchronized (this) {
            if (!((w06) ((AtomicMarkableReference) this.b).getReference()).c(str, str2)) {
                return false;
            }
            AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.b;
            atomicMarkableReference.set((w06) atomicMarkableReference.getReference(), true);
            cxb cxbVar = new cxb(this, (byte) 18);
            AtomicReference atomicReference = (AtomicReference) this.c;
            while (!atomicReference.compareAndSet(null, cxbVar)) {
                if (atomicReference.get() != null) {
                    return true;
                }
            }
            ((l13) ((u07) ((as2) this.d).b).c).a(cxbVar);
            return true;
        }
    }

    public final void I(boolean z) {
        if (!((boolean[]) this.c)[0]) {
            osc oscVar = (osc) ((px) this.d).d;
            oscVar.G3 = z;
            oscVar.invalidate();
        }
    }

    public final void J(ViewGroup viewGroup, vsb vsbVar, ic0 ic0Var, gc0 gc0Var) {
        Objects.requireNonNull(viewGroup);
        Context context = viewGroup.getContext();
        if (((ViewGroup) this.b) != viewGroup) {
            if (this.a) {
                int i = nc0.G;
                ((dc0) this.d).b(false);
            }
            this.b = viewGroup;
            this.c = (WindowManager) context.getSystemService(WindowManager.class);
            dc0 dc0Var = new dc0(this, context, vsbVar, gc0Var);
            this.d = dc0Var;
            m0 m0Var = new m0(this, (byte) 27);
            WeakHashMap weakHashMap = imc.a;
            amc.i(dc0Var, m0Var);
        }
        ((dc0) this.d).a(ic0Var);
        if (!this.a) {
            if (((dc0) this.d).getParent() != null) {
                ((WindowManager) this.c).removeView((dc0) this.d);
            }
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 0, -3);
            layoutParams.softInputMode = 16;
            layoutParams.flags |= -1945959040;
            gl.m(layoutParams);
            gl.t3((WindowManager) this.c, (dc0) this.d, layoutParams);
            ((WindowManager) this.c).addView((dc0) this.d, layoutParams);
            viewGroup.requestDisallowInterceptTouchEvent(true);
            this.a = true;
        }
    }

    public final void L(Runnable runnable, Executor executor) {
        synchronized (this.b) {
            if (this.a) {
                ((ArrayDeque) this.c).add(new kqf(runnable, executor));
                return;
            }
            this.a = true;
            O(runnable, executor);
        }
    }

    public final void M(SpannableString spannableString, int i) {
        rk[] rkVarArr = (rk[]) this.b;
        int i2 = i + 1;
        spannableString.setSpan(rkVarArr[0], i, i2, 0);
        int i3 = i + 2;
        spannableString.setSpan(rkVarArr[1], i2, i3, 0);
        spannableString.setSpan(rkVarArr[2], i3, i + 3, 0);
    }

    public final void N() {
        synchronized (this.b) {
            if (((ArrayDeque) this.c).isEmpty()) {
                this.a = false;
                return;
            }
            kqf kqfVar = (kqf) ((ArrayDeque) this.c).remove();
            O(kqfVar.b, kqfVar.a);
        }
    }

    public final void O(Runnable runnable, Executor executor) {
        try {
            executor.execute(new vu4(this, runnable, (byte) 24));
        } catch (RejectedExecutionException unused) {
            N();
        }
    }

    public final void c(defpackage.yic r13, defpackage.qj7[][][] r14, int r15, defpackage.qj7 r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj4.c(yic, qj7[][][], int, qj7):void");
    }

    @Override
    public final x6c c0(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.d;
        m94 m94Var = (m94) this.b;
        if (i2 != 3 && i2 != 5) {
            this.a = true;
        }
        if (i2 != 3) {
            return m94Var.c0(i, i2);
        }
        sjb sjbVar = (sjb) sparseArray.get(i);
        if (sjbVar != null) {
            return sjbVar;
        }
        sjb sjbVar2 = new sjb(m94Var.c0(i, i2), (pjb) this.c);
        sparseArray.put(i, sjbVar2);
        return sjbVar2;
    }

    @Override
    public final n83 createDataSource() {
        vc3 vc3Var = new vc3((String) this.d, 8000, 8000, this.a, (zo4) this.b);
        v7c v7cVar = (v7c) this.c;
        if (v7cVar != null) {
            vc3Var.addTransferListener(v7cVar);
        }
        return vc3Var;
    }

    @Override
    public final boolean d() {
        return ((yq5) this.d).b.d();
    }

    public final void e(View view) {
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.d).start();
        }
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    public final void f(g4d g4dVar) {
        ArrayList arrayList = (ArrayList) u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            q65 q65Var = (q65) obj;
            try {
                try {
                    gl.d3(new ks6(q65Var.c, (f4d) this.b, q65Var.a, "websocket error: ".concat(r65.b(g4dVar)), (byte) 25));
                } catch (Throwable unused) {
                    q65Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override
    public final void f0(q3a q3aVar) {
        ((m94) this.b).f0(q3aVar);
    }

    public final void g() {
        ArrayList arrayList = (ArrayList) u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            q65 q65Var = (q65) obj;
            try {
                try {
                    q65Var.getClass();
                } catch (Throwable unused) {
                    q65Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final int l(int i, int i2, int i3) {
        boolean b;
        boolean z = this.a;
        ck0 ck0Var = (ck0) this.b;
        if (z) {
            b = ck0Var.b(i2, i);
        } else {
            b = ck0Var.b(i, i2);
        }
        int i4 = i3 << 1;
        if (b) {
            return i4 | 1;
        }
        return i4;
    }

    public final ValueAnimator m(rk rkVar, int i, int i2, int i3, int i4) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new kk(this, rkVar, (byte) 15));
        ofInt.setDuration(i4);
        ofInt.setStartDelay(i3);
        ofInt.setInterpolator(q53.f);
        return ofInt;
    }

    public final un3 n(yic yicVar) {
        int i;
        String str = (String) this.b;
        int length = str.length();
        CharsetEncoder[] charsetEncoderArr = ((fu3) this.c).a;
        qj7[][][] qj7VarArr = (qj7[][][]) Array.newInstance(qj7.class, length + 1, charsetEncoderArr.length, 4);
        c(yicVar, qj7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    qj7 qj7Var = qj7VarArr[i2][i3][i4];
                    if (qj7Var != null && i2 < length) {
                        c(yicVar, qj7VarArr, i2, qj7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                qj7 qj7Var2 = qj7VarArr[length][i8][i9];
                if (qj7Var2 != null && (i = qj7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new un3(this, yicVar, qj7VarArr[length][i5][i7]);
        }
        throw new Exception(rw6.o("Internal error: failed to encode \"", str, "\""));
    }

    public final rv6 p(UUID uuid, h74 h74Var) {
        String str;
        String str2 = h74Var.b;
        if (this.a || TextUtils.isEmpty(str2)) {
            str2 = (String) this.c;
        }
        if (!TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap();
            UUID uuid2 = a61.f;
            if (uuid2.equals(uuid)) {
                str = "text/xml";
            } else if (a61.d.equals(uuid)) {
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
            return fpe.a(((wj4) this.b).createDataSource(), str2, h74Var.a, hashMap);
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = Uri.EMPTY;
        u1f.l(uri, "The uri must be set.");
        throw new sv6(new t83(uri, 1, null, map, 0L, -1L, null, 0), uri, ee9.h, 0L, new IllegalStateException("No license URL"));
    }

    public final rv6 q(i74 i74Var) {
        boolean z;
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), i74Var.a, "\"}".getBytes(charset)};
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
        u1f.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        n83 createDataSource = ((wj4) this.b).createDataSource();
        String str = i74Var.b;
        String s37Var = s37.i.toString();
        String valueOf = String.valueOf(i2);
        b2e.a("Content-Length", valueOf);
        return fpe.a(createDataSource, str, bArr2, ee9.g(2, new Object[]{"Content-Type", s37Var, "Content-Length", valueOf}, null));
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        String str;
        ArrayList arrayList = (ArrayList) this.c;
        yq5 yq5Var = (yq5) this.d;
        HashMap hashMap = (HashMap) this.b;
        if (!hashMap.isEmpty() && yq5Var.b != null && !this.a && !z) {
            this.a = true;
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Object obj = hashMap.get(arrayList.get(i2));
                ?? obj2 = new Object();
                arrayList2.add(obj2);
                if (obj instanceof vr6) {
                    vr6 vr6Var = (vr6) obj;
                    String str2 = vr6Var.h;
                    if (str2 != null) {
                        obj2.c = str2;
                    } else {
                        obj2.l = vr6Var;
                    }
                    obj2.k = vr6Var.s;
                    obj2.e = vr6Var.c;
                    CharSequence charSequence = vr6Var.I;
                    if (charSequence != null) {
                        str = charSequence.toString();
                    } else {
                        str = null;
                    }
                    obj2.d = str;
                    obj2.i = vr6Var.n;
                    obj2.j = vr6Var.r;
                    obj2.h = vr6Var.x;
                }
            }
            yq5Var.e(arrayList2, false);
        }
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
                arrayList.add((q65) obj);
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
        int k = (int) k(iArr, i2);
        int i7 = iArr[2];
        ck0 ck0Var = (ck0) this.b;
        int i8 = ck0Var.b;
        int i9 = ck0Var.a;
        int[] iArr2 = (int[]) this.d;
        Arrays.fill(iArr2, 0);
        int i10 = i;
        while (true) {
            f2 = Float.NaN;
            if (i10 >= 0) {
                if (ck0Var.b(k, i10)) {
                    iArr2[2] = iArr2[2] + 1;
                    i10--;
                } else {
                    while (i10 >= 0 && !ck0Var.b(k, i10)) {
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
                        while (i10 >= 0 && ck0Var.b(k, i10)) {
                            int i12 = iArr2[0];
                            if (i12 > i7) {
                                break;
                            }
                            iArr2[0] = i12 + 1;
                            i10--;
                        }
                        if (iArr2[0] <= i7) {
                            int i13 = i + 1;
                            while (i13 < i8 && ck0Var.b(k, i13)) {
                                iArr2[c] = iArr2[c] + 1;
                                i13++;
                            }
                            if (i13 != i8) {
                                while (i13 < i8 && !ck0Var.b(k, i13)) {
                                    int i14 = iArr2[3];
                                    if (i14 >= i7) {
                                        break;
                                    }
                                    iArr2[3] = i14 + 1;
                                    i13++;
                                }
                                if (i13 != i8 && iArr2[3] < i7) {
                                    while (i13 < i8 && ck0Var.b(k, i13)) {
                                        int i15 = iArr2[4];
                                        if (i15 >= i7) {
                                            break;
                                        }
                                        iArr2[4] = i15 + 1;
                                        i13++;
                                    }
                                    int i16 = iArr2[4];
                                    if (i16 < i7 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i16) - i6) * 5 < (i6 << 1) && r(iArr2)) {
                                        f3 = k(iArr2, i13);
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
            int i19 = k;
            while (true) {
                if (i19 < 0) {
                    break;
                } else if (ck0Var.b(i19, i17)) {
                    iArr2[c] = iArr2[c] + 1;
                    i19--;
                } else {
                    while (i19 >= 0 && !ck0Var.b(i19, i17)) {
                        int i20 = iArr2[1];
                        if (i20 > i18) {
                            break;
                        }
                        iArr2[1] = i20 + 1;
                        i19--;
                    }
                    if (i19 >= 0 && iArr2[1] <= i18) {
                        while (i19 >= 0 && ck0Var.b(i19, i17)) {
                            int i21 = iArr2[0];
                            if (i21 > i18) {
                                break;
                            }
                            iArr2[0] = i21 + 1;
                            i19--;
                        }
                        if (iArr2[0] <= i18) {
                            int i22 = k + 1;
                            while (i22 < i9 && ck0Var.b(i22, i17)) {
                                iArr2[c] = iArr2[c] + 1;
                                i22++;
                            }
                            if (i22 != i9) {
                                while (i22 < i9 && !ck0Var.b(i22, i17)) {
                                    int i23 = iArr2[3];
                                    if (i23 >= i18) {
                                        break;
                                    }
                                    iArr2[3] = i23 + 1;
                                    i22++;
                                }
                                if (i22 != i9 && iArr2[3] < i18) {
                                    while (i22 < i9 && ck0Var.b(i22, i17)) {
                                        int i24 = iArr2[4];
                                        if (i24 >= i18) {
                                            break;
                                        }
                                        iArr2[4] = i24 + 1;
                                        i22++;
                                    }
                                    int i25 = iArr2[4];
                                    if (i25 < i18 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i25) - i6) * 5 < i6 && r(iArr2)) {
                                        f2 = k(iArr2, i22);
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
                    if (!ck0Var.b(i26 - i27, i17 - i27)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i27++;
                    z = r16 == true ? 1 : 0;
                }
                r16 = z;
                if (iArr2[c] != 0) {
                    while (i17 >= i27 && i26 >= i27 && !ck0Var.b(i26 - i27, i17 - i27)) {
                        iArr2[1] = iArr2[1] + 1;
                        i27++;
                    }
                    if (iArr2[1] != 0) {
                        while (i17 >= i27 && i26 >= i27 && ck0Var.b(i26 - i27, i17 - i27)) {
                            iArr2[r16] = iArr2[r16] + 1;
                            i27++;
                        }
                        if (iArr2[r16] != 0) {
                            int i28 = ck0Var.b;
                            int i29 = 1;
                            while (true) {
                                int i30 = i17 + i29;
                                c2 = c4;
                                if (i30 >= i28 || (i5 = i26 + i29) >= i9 || !ck0Var.b(i5, i30)) {
                                    break;
                                }
                                iArr2[c] = iArr2[c] + 1;
                                i29++;
                                c4 = c2;
                            }
                            while (true) {
                                int i31 = i17 + i29;
                                if (i31 >= i28 || (i4 = i26 + i29) >= i9 || ck0Var.b(i4, i31)) {
                                    break;
                                }
                                iArr2[c2] = iArr2[c2] + 1;
                                i29++;
                            }
                            if (iArr2[c2] != 0) {
                                while (true) {
                                    int i32 = i17 + i29;
                                    if (i32 >= i28 || (i3 = i26 + i29) >= i9 || !ck0Var.b(i3, i32)) {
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
                                                uj4 uj4Var = (uj4) arrayList.get(i36);
                                                float f8 = uj4Var.c;
                                                float f9 = uj4Var.a;
                                                float f10 = uj4Var.b;
                                                if (Math.abs(f3 - f10) <= f7 && Math.abs(f4 - f9) <= f7) {
                                                    float abs = Math.abs(f7 - f8);
                                                    if (abs <= 1.0f || abs <= f8) {
                                                        int i37 = uj4Var.d;
                                                        int i38 = i37 + 1;
                                                        float f11 = i37;
                                                        float f12 = (f9 * f11) + f4;
                                                        float f13 = i38;
                                                        arrayList.set(i36, new uj4(f12 / f13, m00.z(f11, f10, f3, f13), m00.z(f11, uj4Var.c, f7, f13), i38));
                                                        return true;
                                                    }
                                                }
                                            }
                                            arrayList.add(new uj4(f4, f3, f7, 1));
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
            uj4 uj4Var = (uj4) obj;
            if (uj4Var.d >= 2) {
                i++;
                f3 += uj4Var.c;
            }
        }
        if (i >= 3) {
            float f4 = f3 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f2 += Math.abs(((uj4) obj2).c - f4);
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
            ((d64) ((fjb) this.b)).a(new kk4((byte) 2));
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
    public final void b() {
    }

    @Override
    public final void o() {
    }

    @Override
    public final void h(Editable editable) {
    }

    public wj4(m94 m94Var, pjb pjbVar) {
        this.b = m94Var;
        this.c = pjbVar;
        this.d = new SparseArray();
    }

    public wj4(ck0 ck0Var, byte b) {
        switch (b) {
            case 3:
                int i = ck0Var.b;
                if (i >= 21 && (i & 3) == 1) {
                    this.b = ck0Var;
                    return;
                }
                throw kq4.a();
            default:
                this.b = ck0Var;
                this.c = new ArrayList();
                this.d = new int[5];
                return;
        }
    }

    public wj4(byte b) {
        switch (b) {
            case 13:
                this.b = new Object();
                this.c = new ArrayDeque();
                this.d = new AtomicReference();
                return;
            default:
                this.b = new zo4();
                return;
        }
    }

    public wj4(as2 as2Var, boolean z) {
        this.d = as2Var;
        this.c = new AtomicReference(null);
        this.a = z;
        this.b = new AtomicMarkableReference(new w06(z ? 8192 : 1024), false);
    }
}

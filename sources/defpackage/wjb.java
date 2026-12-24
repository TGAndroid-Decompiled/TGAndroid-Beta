package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class wjb {
    public static String M;
    public static ue3 N;
    public boolean A;
    public boolean B;
    public boolean C;
    public final ArrayList D;
    public rjb E;
    public od1 F;
    public float G;
    public int H;
    public c7b I;
    public djb J;
    public final uva K;
    public final Set a;
    public final String b;
    public final ujb c;
    public int d;
    public final Runnable e;
    public ue3 f;
    public lp3 g;
    public int h;
    public boolean i;
    public final boolean j;
    public final n92 k;
    public final HashMap l;
    public int m;
    public boolean n;
    public AtomicBoolean o;
    public final AtomicBoolean p;
    public etc q;
    public ArrayList r;
    public boolean s;
    public final TreeMap t;
    public final HashMap u;
    public long v;
    public long w;
    public long x;
    public sjb y;
    public boolean z;
    public static final long[] L = {30000, 90000};
    public static final int O = Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() / 2));

    public wjb(ujb ujbVar, sjb sjbVar, String str, n92 n92Var, Runnable runnable) {
        Object obj;
        ue3 w0;
        String str2;
        np3 np3Var;
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.l = new HashMap();
        this.m = -1;
        this.p = new AtomicBoolean();
        this.s = true;
        this.t = new TreeMap();
        this.u = new HashMap();
        this.v = Long.MAX_VALUE;
        this.D = new ArrayList();
        this.H = 1;
        this.K = new uva(this, (byte) 7);
        this.c = ujbVar;
        this.e = runnable;
        this.k = n92Var;
        this.y = sjbVar;
        this.j = true;
        this.d = 1;
        this.b = ujbVar.g().concat("|0");
        if (str != null) {
            np3[] np3VarArr = DictationAsr.a;
            boolean[] zArr = {false};
            ue3 ue3Var = null;
            if (!TextUtils.isEmpty(str) && (w0 = DictationAsr.w0(null)) != null) {
                zArr[0] = true;
                boolean startsWith = str.startsWith("-");
                if (startsWith) {
                    str2 = str.substring(1);
                } else {
                    str2 = str;
                }
                String[] split = str2.split(",");
                ue3 A0 = DictationAsr.A0(split[0], w0, true);
                if (A0 != null && (!startsWith || (!"other".equals(split[0]) && !"nospeech".equals(split[0])))) {
                    StringBuilder sb = new StringBuilder((String) A0.c);
                    int i = 1;
                    while (true) {
                        int length = split.length;
                        np3Var = (np3) A0.b;
                        if (i >= length) {
                            break;
                        }
                        if (np3Var.c(split[i]) && !DictationAsr.K(sb.toString(), split[i])) {
                            sb.append(',');
                            sb.append(split[i]);
                        }
                        i++;
                    }
                    ue3Var = new ue3(np3Var, sb.toString(), (List) w0.d, (byte) 1);
                }
            }
            if (zArr[0]) {
                StringBuilder p = vu8.p("Dictation: captions: heard before, ", str, " → ");
                if (ue3Var != null) {
                    obj = ue3Var;
                } else {
                    obj = "no model";
                }
                p.append(obj);
                zf4.b(p.toString());
                if (ue3Var != null) {
                    bm.g3(new cjb(this, ue3Var, (byte) 0));
                    return;
                }
                return;
            }
        }
        if (this.b.equals(M)) {
            bm.g3(new cjb(this, N, (byte) 0));
        } else {
            f(b(sjbVar.get()), 0);
        }
    }

    public static int b(long j) {
        return (int) (Math.max(0L, j) / 30000);
    }

    public static float[] c(ujb ujbVar, long j, long j2, long[] jArr, wjb wjbVar, AtomicBoolean atomicBoolean) {
        boolean z;
        long j3;
        long j4 = 600000 + j;
        if (j2 > j) {
            j4 = Math.min(j2, j4);
        }
        mjb mjbVar = new mjb(ujbVar, j, j4, wjbVar, atomicBoolean);
        try {
            if (mjbVar.b != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                float[] fArr = new float[480000];
                int i = 0;
                while (i < 9680000) {
                    if (atomicBoolean != null && atomicBoolean.get()) {
                        break;
                    }
                    if (fArr.length - i < 16000) {
                        fArr = Arrays.copyOf(fArr, Math.min(9680000, Math.max(fArr.length << 1, i + 16000)));
                    }
                    int c = mjbVar.c(i, Math.min(80000, fArr.length - i), fArr);
                    if (c <= 0) {
                        break;
                    }
                    i += c;
                }
                if ((atomicBoolean == null || !atomicBoolean.get()) && i != 0) {
                    long j5 = mjbVar.w;
                    if (j5 >= 0) {
                        j3 = j5 / 1000;
                    } else {
                        j3 = mjbVar.x;
                    }
                    jArr[0] = j3;
                    float[] copyOf = Arrays.copyOf(fArr, i);
                    mjbVar.close();
                    return copyOf;
                }
            }
            mjbVar.close();
            return null;
        } catch (Throwable th) {
            try {
                mjbVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static fn4 i(Uri uri) {
        Long A;
        if (uri == null) {
            A = null;
        } else {
            A = Utilities.A(uri.getQueryParameter("size"));
        }
        if (A == null || A.longValue() <= 0) {
            return null;
        }
        return new fn4(uri, A, (byte) 28);
    }

    public static long j(int[] iArr, int i) {
        return iArr[((i + 1) << 2) + 2] - iArr[(i << 2) + 3];
    }

    public static int p(int i, int i2, float[] fArr) {
        int max = Math.max(0, i);
        int min = Math.min(fArr.length, i2);
        int max2 = Math.max(0, Math.min(fArr.length, (max + min) / 2));
        double d = Double.MAX_VALUE;
        while (true) {
            int i3 = max + 1600;
            if (i3 <= min) {
                double d2 = 0.0d;
                for (int i4 = max; i4 < i3; i4++) {
                    float f = fArr[i4];
                    d2 += f * f;
                }
                if (d2 < d) {
                    max2 = max + 800;
                    d = d2;
                }
                max += 800;
            } else {
                return max2;
            }
        }
    }

    public static float w(float[] fArr, float[] fArr2, int i, int i2) {
        return (fArr[i2 + 1] - fArr[i]) - fArr2[i];
    }

    public final void a() {
        if (this.r != null && this.f != null) {
            String n = n();
            ArrayList arrayList = this.r;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                qjb qjbVar = (qjb) obj;
                if (n.equals(qjbVar.b)) {
                    Integer valueOf = Integer.valueOf(qjbVar.a);
                    TreeMap treeMap = this.t;
                    if (!treeMap.containsKey(valueOf)) {
                        this.l.remove(Integer.valueOf(qjbVar.a));
                        ?? obj2 = new Object();
                        obj2.a = qjbVar.f;
                        obj2.b = qjbVar.g;
                        obj2.c = true;
                        treeMap.put(Integer.valueOf(qjbVar.a), obj2);
                        int i3 = (qjbVar.c > 0L ? 1 : (qjbVar.c == 0L ? 0 : -1));
                        HashMap hashMap = this.u;
                        if (i3 >= 0) {
                            hashMap.put(Integer.valueOf(qjbVar.a), Long.valueOf(qjbVar.c));
                        }
                        if (qjbVar.d >= 0) {
                            hashMap.put(Integer.valueOf(qjbVar.a + 1), Long.valueOf(qjbVar.d));
                        }
                        long j = qjbVar.e;
                        if (j >= 0) {
                            this.v = Math.min(this.v, Math.max(j, 1L));
                        }
                        if (qjbVar.f != null) {
                            this.B = true;
                        }
                        i++;
                    }
                }
            }
            this.r = null;
            if (i > 0) {
                q();
            }
        }
    }

    public final float[] d(ujb ujbVar, long j, long j2, long[] jArr, AtomicBoolean atomicBoolean) {
        int i;
        int length;
        int i2;
        long j3 = j2 - j;
        int max = (int) Math.max(1L, Math.min(O, j3 / 5000));
        if (max < 2) {
            return c(ujbVar, j, j2, jArr, this, atomicBoolean);
        }
        long[] jArr2 = new long[max + 1];
        for (int i3 = 0; i3 <= max; i3++) {
            jArr2[i3] = ((i3 * j3) / max) + j;
        }
        float[][] fArr = new float[max];
        long[][] jArr3 = new long[max];
        Thread[] threadArr = new Thread[max];
        int i4 = 1;
        for (int i5 = 1; i5 < max; i5++) {
            long[] jArr4 = new long[1];
            jArr4[0] = jArr2[i5];
            jArr3[i5] = jArr4;
            Thread thread = new Thread(new pu(this, fArr, i5, ujbVar, jArr2, jArr3, atomicBoolean, (byte) 19), "StoryCaptions");
            threadArr[i5] = thread;
            thread.start();
        }
        jArr3[0] = jArr;
        try {
            fArr[0] = c(ujbVar, j, jArr2[1], jArr, this, atomicBoolean);
            if (fArr[0] == null) {
                return null;
            }
            int[] iArr = new int[max];
            int[] iArr2 = new int[max];
            int i6 = 0;
            for (int i7 = 0; i7 < max; i7++) {
                float[] fArr2 = fArr[i7];
                if (fArr2 == null) {
                    break;
                }
                if (i7 == 0) {
                    i = 0;
                } else {
                    i = (int) ((jArr2[i7] - jArr3[i7][0]) << 4);
                }
                iArr[i7] = i;
                int i8 = max - 1;
                if (i7 != i8) {
                    int i9 = i7 + 1;
                    if (fArr[i9] != null) {
                        length = (int) ((jArr2[i9] - jArr3[i7][0]) << 4);
                        iArr2[i7] = length;
                        i2 = iArr[i7];
                        if (i2 < 0 && i2 <= fArr2.length && length >= i2 && (length <= fArr2.length || i7 >= i8 || fArr[i7 + 1] == null)) {
                            int min = Math.min(length, fArr2.length);
                            iArr2[i7] = min;
                            i6 += min - iArr[i7];
                        } else {
                            return c(ujbVar, j, j2, jArr, this, atomicBoolean);
                        }
                    }
                }
                length = fArr2.length;
                iArr2[i7] = length;
                i2 = iArr[i7];
                if (i2 < 0) {
                }
                return c(ujbVar, j, j2, jArr, this, atomicBoolean);
            }
            float[] fArr3 = new float[i6];
            int i10 = 0;
            for (int i11 = 0; i11 < max; i11++) {
                float[] fArr4 = fArr[i11];
                if (fArr4 == null) {
                    break;
                }
                int i12 = iArr[i11];
                System.arraycopy(fArr4, i12, fArr3, i10, iArr2[i11] - i12);
                i10 += iArr2[i11] - iArr[i11];
            }
            return fArr3;
        } finally {
            while (i4 < max) {
                threadArr[i4].join();
                i4++;
            }
        }
    }

    public final void e() {
        int i;
        Closeable[] closeableArr;
        this.i = true;
        this.q = null;
        AtomicBoolean atomicBoolean = this.o;
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        this.p.set(true);
        bm.r(this.K);
        this.l.clear();
        u();
        synchronized (this.a) {
            closeableArr = (Closeable[]) this.a.toArray(new Closeable[0]);
        }
        for (Closeable closeable : closeableArr) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public final void f(int i, int i2) {
        AtomicBoolean atomicBoolean;
        this.m = i;
        this.n = true;
        sv2 sv2Var = new sv2(this, i, SystemClock.elapsedRealtime(), i2);
        pjb pjbVar = (pjb) this.l.remove(Integer.valueOf(i));
        AtomicBoolean atomicBoolean2 = new AtomicBoolean();
        if (pjbVar != null) {
            atomicBoolean = null;
        } else {
            atomicBoolean = atomicBoolean2;
        }
        this.o = atomicBoolean;
        if (this.j) {
            uva uvaVar = this.K;
            bm.r(uvaVar);
            bm.h3(uvaVar, 100L);
        }
        long j = i * 30000;
        new Thread(new uh7(this, pjbVar, sv2Var, j, 30000 + j, atomicBoolean2, i), "StoryCaptions").start();
    }

    public final long g(long j, long j2) {
        long j3;
        String str;
        int i;
        long j4;
        wjb wjbVar = this;
        long j5 = Long.MAX_VALUE;
        if (j2 > j) {
            j3 = j2;
        } else {
            j3 = Long.MAX_VALUE;
        }
        long j6 = 300000;
        if (wjbVar.c.c()) {
            j5 = j + 300000;
        }
        long min = Math.min(j3, j5);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j7 = j;
        int i2 = 0;
        while (j7 < min && !wjbVar.i) {
            long[] jArr = {j7};
            long j8 = j6;
            str = " ms";
            final float[] c = c(wjbVar.c, j7, Math.min(j7 + 3000, min), jArr, wjbVar, wjbVar.p);
            i = i2 + 1;
            if (c == null) {
                break;
            }
            final int length = c.length;
            int i3 = -1;
            if (DictationLid.c != 0) {
                try {
                    i3 = ((Integer) DictationLid.a.submit(new Callable() {
                        @Override
                        public final Object call() {
                            return DictationLid.f(length, c);
                        }
                    }).get()).intValue();
                } catch (Exception unused) {
                }
            }
            if (i3 < 0) {
                zf4.b("Dictation: captions: no Silero VAD to look for speech with");
                return -2L;
            }
            long j9 = j7;
            if (i3 >= 1000) {
                zf4.b("Dictation: captions: speech at " + jArr[0] + " ms (" + i3 + " ms of it), found by " + i + " probes from " + j + " ms in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
                return jArr[0];
            }
            if (j9 - j < j8) {
                j4 = 15000;
            } else {
                j4 = 45000;
            }
            wjbVar = this;
            j6 = j8;
            j7 = j9 + j4;
            i2 = i;
        }
        str = " ms";
        i = i2;
        zf4.b("Dictation: captions: no speech from " + j + " ms, " + i + " probes in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
        return -1L;
    }

    public final void h(int i, float[] fArr, final ojb ojbVar, long j, long[] jArr, long[] jArr2, long j2, AtomicBoolean atomicBoolean, int i2) {
        long j3;
        sn1 sn1Var;
        rjb rjbVar;
        HashMap hashMap = this.u;
        this.o = null;
        long j4 = jArr2[0];
        if (j4 != Long.MAX_VALUE) {
            this.v = Math.min(this.v, Math.max(j4, 1L));
        }
        ?? obj = new Object();
        this.t.put(Integer.valueOf(i), obj);
        if (fArr == null && ojbVar == null) {
            obj.c = true;
            this.A = false;
            if (this.m == i) {
                this.m = -1;
            }
            if (i == 0 && this.v <= 1 && !this.B && (rjbVar = this.E) != null) {
                this.z = false;
                rjbVar.t();
                return;
            }
            o();
            return;
        }
        hashMap.put(Integer.valueOf(i), Long.valueOf(j));
        if (ojbVar == null && jArr[0] < this.v) {
            hashMap.put(Integer.valueOf(i + 1), Long.valueOf(jArr[0]));
        }
        if (i == 0) {
            j3 = Long.MIN_VALUE;
        } else {
            j3 = j;
        }
        np3 np3Var = (np3) this.f.b;
        if (this.E != null && this.J == null && !DictationAsr.S(np3Var) && !DictationAsr.N(np3Var)) {
            djb djbVar = new djb(this, np3Var, new long[2], (byte) 0);
            this.J = djbVar;
            DictationAsr.p(djbVar);
        }
        djb djbVar2 = this.J;
        final ejb ejbVar = new ejb(this, i2, jArr2, obj, jArr, j2, j3, i);
        final ue3 ue3Var = this.f;
        final lp3 lp3Var = this.g;
        if (ojbVar != null) {
            np3[] np3VarArr = DictationAsr.a;
            final boolean[] zArr = {false};
            DictationAsr.O0((np3) ue3Var.b, true, new op3() {
                @Override
                public final void a(boolean z) {
                    boolean[] zArr2 = zArr;
                    ojb ojbVar2 = ojbVar;
                    ejb ejbVar2 = ejbVar;
                    ArrayList arrayList = r4;
                    ue3 ue3Var2 = ue3Var;
                    lp3 lp3Var2 = lp3Var;
                    np3[] np3VarArr2 = DictationAsr.a;
                    if (zArr2[0]) {
                        if (ojbVar2 != null) {
                            ojbVar2.close();
                        }
                    } else if (!z) {
                        if (ojbVar2 != null) {
                            ojbVar2.close();
                        }
                        ejbVar2.a(null, null, true);
                    } else {
                        new Thread(new gg7(arrayList, ojbVar2, ue3Var2, lp3Var2, ejbVar2, zArr2, (byte) 10), "DictationAsrFile").start();
                    }
                }
            });
            sn1Var = new sn1(zArr, (byte) 1);
        } else {
            np3[] np3VarArr2 = DictationAsr.a;
            final ArrayList arrayList = new ArrayList(1);
            if (fArr != null && fArr.length > 0) {
                arrayList.add(fArr);
            }
            final boolean[] zArr2 = {false};
            DictationAsr.O0((np3) ue3Var.b, true, new op3() {
                @Override
                public final void a(boolean z) {
                    boolean[] zArr22 = zArr2;
                    ojb ojbVar2 = ojbVar;
                    ejb ejbVar2 = ejbVar;
                    ArrayList arrayList2 = arrayList;
                    ue3 ue3Var2 = ue3Var;
                    lp3 lp3Var2 = lp3Var;
                    np3[] np3VarArr22 = DictationAsr.a;
                    if (zArr22[0]) {
                        if (ojbVar2 != null) {
                            ojbVar2.close();
                        }
                    } else if (!z) {
                        if (ojbVar2 != null) {
                            ojbVar2.close();
                        }
                        ejbVar2.a(null, null, true);
                    } else {
                        new Thread(new gg7(arrayList2, ojbVar2, ue3Var2, lp3Var2, ejbVar2, zArr22, (byte) 10), "DictationAsrFile").start();
                    }
                }
            });
            sn1Var = new sn1(zArr2, (byte) 1);
        }
        this.I = new c7b(atomicBoolean, sn1Var, (byte) 29);
        if (djbVar2 != null && djbVar2 == this.J) {
            djbVar2.run();
        }
    }

    public final void k(int i, pjb pjbVar, ue3 ue3Var, String str) {
        if (!this.i && this.f == null) {
            n92 n92Var = this.k;
            if (ue3Var != null) {
                if (str != null) {
                    M = this.b;
                    N = ue3Var;
                }
                this.f = ue3Var;
                a();
                if (pjbVar != null && pjbVar.a != null && !l(i)) {
                    this.l.put(Integer.valueOf(i), pjbVar);
                }
                if (str != null && n92Var != null) {
                    n92Var.a(str);
                }
                Runnable runnable = this.e;
                if (runnable != null) {
                    runnable.run();
                }
            } else if (str != null && n92Var != null) {
                n92Var.a(str);
            }
        }
    }

    public final boolean l(int i) {
        njb njbVar = (njb) this.t.get(Integer.valueOf(i));
        if ((njbVar != null && njbVar.c) || i * 30000 >= this.v) {
            return true;
        }
        return false;
    }

    public final boolean m(long j) {
        if (this.z && !this.i && !l(b(j))) {
            o();
            return true;
        }
        return false;
    }

    public final String n() {
        ue3 ue3Var = this.f;
        StringBuilder sb = new StringBuilder();
        np3 np3Var = (np3) ue3Var.b;
        sb.append(np3Var.a);
        sb.append(":");
        sb.append(np3Var.a((String) ue3Var.c));
        return "1/30000/1500/".concat(sb.toString());
    }

    public final void o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wjb.o():void");
    }

    public final void q() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wjb.q():void");
    }

    public final void r(od1 od1Var, float f, int i) {
        boolean z;
        if (this.F != null && (f != this.G || i != this.H)) {
            z = true;
        } else {
            z = false;
        }
        this.F = od1Var;
        this.G = f;
        this.H = Math.max(1, i);
        if (z && !this.t.isEmpty()) {
            q();
        }
    }

    public final void s(etc etcVar) {
        this.q = etcVar;
        this.s = false;
        ohc ohcVar = new ohc(this, etcVar, SystemClock.elapsedRealtime(), (byte) 9);
        en7 en7Var = etcVar.a;
        en7Var.a.b(new me2(en7Var, etcVar.b, etcVar.c, etcVar.d, ohcVar));
    }

    public final void t(long j, long j2, rjb rjbVar) {
        this.E = rjbVar;
        if (this.f != null) {
            this.w = j;
            this.x = j2;
            this.z = true;
            this.C = false;
            ArrayList arrayList = this.D;
            if (!arrayList.isEmpty()) {
                rjbVar.o(arrayList);
            }
            o();
        }
    }

    public final void u() {
        this.h++;
        c7b c7bVar = this.I;
        if (c7bVar != null) {
            c7bVar.run();
            this.I = null;
        }
        AtomicBoolean atomicBoolean = this.o;
        if (atomicBoolean != null && !this.n) {
            atomicBoolean.set(true);
            this.o = null;
        }
        if (!this.n) {
            this.m = -1;
        }
        Iterator it = this.t.values().iterator();
        while (it.hasNext()) {
            if (!((njb) it.next()).c) {
                it.remove();
            }
        }
        this.A = false;
        this.z = false;
        v();
        this.E = null;
    }

    public final void v() {
        djb djbVar = this.J;
        if (djbVar != null) {
            DictationAsr.t0(djbVar);
            this.J = null;
            rjb rjbVar = this.E;
            if (rjbVar != null) {
                rjbVar.r(0L, 0L, false);
            }
        }
    }

    public wjb(File file, long j, long j2, ys0 ys0Var) {
        xq4 xq4Var = new xq4(file.getAbsolutePath(), file, (byte) 29);
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.l = new HashMap();
        this.m = -1;
        this.p = new AtomicBoolean();
        this.s = true;
        this.t = new TreeMap();
        this.u = new HashMap();
        this.v = Long.MAX_VALUE;
        this.D = new ArrayList();
        this.H = 1;
        this.K = new uva(this, (byte) 7);
        this.j = false;
        this.c = xq4Var;
        this.e = ys0Var;
        this.w = j;
        this.x = j2;
        String str = xq4Var.g() + "|" + j;
        this.b = str;
        if (str.equals(M)) {
            this.f = N;
        } else {
            new Thread(new w40(this, j, j2, xq4Var, (byte) 16), "StoryCaptions").start();
        }
    }
}

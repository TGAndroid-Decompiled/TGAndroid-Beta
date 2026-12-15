package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class xhb {
    public static String L;
    public static lp3 M;
    public boolean A;
    public boolean B;
    public final ArrayList C;
    public shb D;
    public rd1 E;
    public float F;
    public int G;
    public wn1 H;
    public mza I;
    public final dua J;
    public final Set a;
    public final String b;
    public final vhb c;
    public int d;
    public final Runnable e;
    public lp3 f;
    public int g;
    public boolean h;
    public final boolean i;
    public final fg j;
    public final HashMap k;
    public int l;
    public boolean m;
    public AtomicBoolean n;
    public final AtomicBoolean o;
    public ypc p;
    public ArrayList q;
    public boolean r;
    public final TreeMap s;
    public final HashMap t;
    public long u;
    public long v;
    public long w;
    public thb x;
    public boolean y;
    public boolean z;
    public static final long[] K = {30000, 90000};
    public static final int N = Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() / 2));

    public xhb(vhb vhbVar, h3c h3cVar, String str, fg fgVar, hlc hlcVar) {
        Object obj;
        lp3 l0;
        String str2;
        jp3 jp3Var;
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.k = new HashMap();
        this.l = -1;
        this.o = new AtomicBoolean();
        int i = 1;
        this.r = true;
        this.s = new TreeMap();
        this.t = new HashMap();
        this.u = Long.MAX_VALUE;
        this.C = new ArrayList();
        this.G = 1;
        this.J = new dua(this, (byte) 7);
        this.c = vhbVar;
        this.e = hlcVar;
        this.j = fgVar;
        this.x = h3cVar;
        this.i = true;
        this.d = 1;
        this.b = vhbVar.c().concat("|0");
        if (str != null) {
            jp3[] jp3VarArr = DictationAsr.a;
            boolean[] zArr = {false};
            lp3 lp3Var = null;
            if (!TextUtils.isEmpty(str) && (l0 = DictationAsr.l0(null)) != null) {
                zArr[0] = true;
                boolean startsWith = str.startsWith("-");
                if (startsWith) {
                    str2 = str.substring(1);
                } else {
                    str2 = str;
                }
                String[] split = str2.split(",");
                lp3 p0 = DictationAsr.p0(split[0], l0, true);
                if (p0 != null && (!startsWith || (!"other".equals(split[0]) && !"nospeech".equals(split[0])))) {
                    StringBuilder sb = new StringBuilder((String) p0.c);
                    while (true) {
                        int length = split.length;
                        jp3Var = (jp3) p0.b;
                        if (i >= length) {
                            break;
                        }
                        if (jp3Var.c(split[i]) && !DictationAsr.A(sb.toString(), split[i])) {
                            sb.append(',');
                            sb.append(split[i]);
                        }
                        i++;
                    }
                    lp3Var = new lp3(jp3Var, sb.toString(), (List) l0.d, (byte) 0);
                }
            }
            if (zArr[0]) {
                StringBuilder p = ft8.p("Dictation: captions: heard before, ", str, " → ");
                if (lp3Var != null) {
                    obj = lp3Var;
                } else {
                    obj = "no model";
                }
                p.append(obj);
                cg4.b(p.toString());
                if (lp3Var != null) {
                    bm.f3(new ihb(this, lp3Var, (byte) 0));
                    return;
                }
                return;
            }
        }
        if (this.b.equals(L)) {
            bm.f3(new ihb(this, M, (byte) 0));
        } else {
            g(b(h3cVar.get()), 0);
        }
    }

    public static int b(long j) {
        return (int) (Math.max(0L, j) / 30000);
    }

    public static float[] c(defpackage.vhb r39, long r40, long r42, long[] r44, defpackage.xhb r45, java.util.concurrent.atomic.AtomicBoolean r46) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xhb.c(vhb, long, long, long[], xhb, java.util.concurrent.atomic.AtomicBoolean):float[]");
    }

    public static long i(int[] iArr, int i) {
        return iArr[((i + 1) << 2) + 2] - iArr[(i << 2) + 3];
    }

    public static int n(int i, int i2, float[] fArr) {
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

    public static float t(float[] fArr, float[] fArr2, int i, int i2) {
        return (fArr[i2 + 1] - fArr[i]) - fArr2[i];
    }

    public final void a() {
        if (this.q != null && this.f != null) {
            String l = l();
            ArrayList arrayList = this.q;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                rhb rhbVar = (rhb) obj;
                if (l.equals(rhbVar.b)) {
                    Integer valueOf = Integer.valueOf(rhbVar.a);
                    TreeMap treeMap = this.s;
                    if (!treeMap.containsKey(valueOf)) {
                        this.k.remove(Integer.valueOf(rhbVar.a));
                        ?? obj2 = new Object();
                        obj2.a = rhbVar.f;
                        obj2.b = rhbVar.g;
                        obj2.c = true;
                        treeMap.put(Integer.valueOf(rhbVar.a), obj2);
                        int i3 = (rhbVar.c > 0L ? 1 : (rhbVar.c == 0L ? 0 : -1));
                        HashMap hashMap = this.t;
                        if (i3 >= 0) {
                            hashMap.put(Integer.valueOf(rhbVar.a), Long.valueOf(rhbVar.c));
                        }
                        if (rhbVar.d >= 0) {
                            hashMap.put(Integer.valueOf(rhbVar.a + 1), Long.valueOf(rhbVar.d));
                        }
                        long j = rhbVar.e;
                        if (j >= 0) {
                            this.u = Math.min(this.u, Math.max(j, 1L));
                        }
                        if (rhbVar.f != null) {
                            this.A = true;
                        }
                        i++;
                    }
                }
            }
            this.q = null;
            if (i > 0) {
                o();
            }
        }
    }

    public final void d(int i, qhb qhbVar) {
        AtomicBoolean atomicBoolean;
        phb phbVar = (phb) this.k.remove(Integer.valueOf(i));
        AtomicBoolean atomicBoolean2 = new AtomicBoolean();
        if (phbVar != null) {
            atomicBoolean = null;
        } else {
            atomicBoolean = atomicBoolean2;
        }
        this.n = atomicBoolean;
        if (this.i) {
            dua duaVar = this.J;
            bm.r(duaVar);
            bm.g3(duaVar, 100L);
        }
        long j = i * 30000;
        new Thread(new xg7(this, phbVar, qhbVar, j, j + 30000, atomicBoolean2, i), "StoryCaptions").start();
    }

    public final float[] e(vhb vhbVar, long j, long j2, long[] jArr, AtomicBoolean atomicBoolean) {
        int i;
        int length;
        int i2;
        long j3 = j2 - j;
        int max = (int) Math.max(1L, Math.min(N, j3 / 5000));
        if (max < 2) {
            return c(vhbVar, j, j2, jArr, this, atomicBoolean);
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
            Thread thread = new Thread(new pu(this, fArr, i5, vhbVar, jArr2, jArr3, atomicBoolean, (byte) 19), "StoryCaptions");
            threadArr[i5] = thread;
            thread.start();
        }
        jArr3[0] = jArr;
        try {
            fArr[0] = c(vhbVar, j, jArr2[1], jArr, this, atomicBoolean);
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
                            return c(vhbVar, j, j2, jArr, this, atomicBoolean);
                        }
                    }
                }
                length = fArr2.length;
                iArr2[i7] = length;
                i2 = iArr[i7];
                if (i2 < 0) {
                }
                return c(vhbVar, j, j2, jArr, this, atomicBoolean);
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

    public final void f() {
        int i;
        Closeable[] closeableArr;
        this.h = true;
        this.p = null;
        AtomicBoolean atomicBoolean = this.n;
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        this.o.set(true);
        bm.r(this.J);
        this.k.clear();
        r();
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

    public final void g(int i, int i2) {
        this.l = i;
        this.m = true;
        d(i, new wv2(this, i, SystemClock.elapsedRealtime(), i2));
    }

    public final long h(long j, long j2) {
        long j3;
        String str;
        int i;
        long j4;
        xhb xhbVar = this;
        long j5 = Long.MAX_VALUE;
        if (j2 > j) {
            j3 = j2;
        } else {
            j3 = Long.MAX_VALUE;
        }
        long j6 = 300000;
        if (xhbVar.c.a()) {
            j5 = j + 300000;
        }
        long min = Math.min(j3, j5);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j7 = j;
        int i2 = 0;
        while (j7 < min && !xhbVar.h) {
            long[] jArr = {j7};
            long j8 = j6;
            str = " ms";
            final float[] c = c(xhbVar.c, j7, Math.min(j7 + 3000, min), jArr, xhbVar, xhbVar.o);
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
                cg4.b("Dictation: captions: no Silero VAD to look for speech with");
                return -2L;
            }
            long j9 = j7;
            if (i3 >= 1000) {
                cg4.b("Dictation: captions: speech at " + jArr[0] + " ms (" + i3 + " ms of it), found by " + i + " probes from " + j + " ms in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
                return jArr[0];
            }
            if (j9 - j < j8) {
                j4 = 15000;
            } else {
                j4 = 45000;
            }
            xhbVar = this;
            j6 = j8;
            j7 = j9 + j4;
            i2 = i;
        }
        str = " ms";
        i = i2;
        cg4.b("Dictation: captions: no speech from " + j + " ms, " + i + " probes in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + str);
        return -1L;
    }

    public final void j(int i, phb phbVar, lp3 lp3Var, String str) {
        if (!this.h && this.f == null) {
            fg fgVar = this.j;
            if (lp3Var != null) {
                if (str != null) {
                    L = this.b;
                    M = lp3Var;
                }
                this.f = lp3Var;
                a();
                if (phbVar != null && phbVar.a != null && !k(i)) {
                    this.k.put(Integer.valueOf(i), phbVar);
                }
                if (str != null && fgVar != null) {
                    fgVar.b(str);
                }
                Runnable runnable = this.e;
                if (runnable != null) {
                    runnable.run();
                }
            } else if (str != null && fgVar != null) {
                fgVar.b(str);
            }
        }
    }

    public final boolean k(int i) {
        ohb ohbVar = (ohb) this.s.get(Integer.valueOf(i));
        if ((ohbVar != null && ohbVar.c) || i * 30000 >= this.u) {
            return true;
        }
        return false;
    }

    public final String l() {
        lp3 lp3Var = this.f;
        StringBuilder sb = new StringBuilder();
        jp3 jp3Var = (jp3) lp3Var.b;
        sb.append(jp3Var.a);
        sb.append(":");
        sb.append(jp3Var.a((String) lp3Var.c));
        return "1/30000/1500/".concat(sb.toString());
    }

    public final void m() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xhb.m():void");
    }

    public final void o() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xhb.o():void");
    }

    public final void p(rd1 rd1Var, float f, int i) {
        boolean z;
        if (this.E != null && (f != this.F || i != this.G)) {
            z = true;
        } else {
            z = false;
        }
        this.E = rd1Var;
        this.F = f;
        this.G = Math.max(1, i);
        if (z && !this.s.isEmpty()) {
            o();
        }
    }

    public final void q(long j, long j2, shb shbVar) {
        this.D = shbVar;
        if (this.f != null) {
            this.v = j;
            this.w = j2;
            this.y = true;
            this.B = false;
            ArrayList arrayList = this.C;
            if (!arrayList.isEmpty()) {
                shbVar.a(arrayList);
            }
            m();
        }
    }

    public final void r() {
        this.g++;
        wn1 wn1Var = this.H;
        if (wn1Var != null) {
            wn1Var.run();
            this.H = null;
        }
        AtomicBoolean atomicBoolean = this.n;
        if (atomicBoolean != null && !this.m) {
            atomicBoolean.set(true);
            this.n = null;
        }
        if (!this.m) {
            this.l = -1;
        }
        Iterator it = this.s.values().iterator();
        while (it.hasNext()) {
            if (!((ohb) it.next()).c) {
                it.remove();
            }
        }
        this.z = false;
        this.y = false;
        s();
        this.D = null;
    }

    public final void s() {
        mza mzaVar = this.I;
        if (mzaVar != null) {
            DictationAsr.i0(mzaVar);
            this.I = null;
            shb shbVar = this.D;
            if (shbVar != null) {
                shbVar.c(0L, 0L, false);
            }
        }
    }

    public xhb(File file, long j, long j2, ct0 ct0Var) {
        rq4 rq4Var = new rq4(file.getAbsolutePath(), file, (byte) 27);
        this.a = DesugarCollections.synchronizedSet(new HashSet());
        this.d = -1;
        this.k = new HashMap();
        this.l = -1;
        this.o = new AtomicBoolean();
        this.r = true;
        this.s = new TreeMap();
        this.t = new HashMap();
        this.u = Long.MAX_VALUE;
        this.C = new ArrayList();
        this.G = 1;
        this.J = new dua(this, (byte) 7);
        this.i = false;
        this.c = rq4Var;
        this.e = ct0Var;
        this.v = j;
        this.w = j2;
        String str = rq4Var.c() + "|" + j;
        this.b = str;
        if (str.equals(L)) {
            this.f = M;
        } else {
            new Thread(new w40(this, j, j2, rq4Var, (byte) 16), "StoryCaptions").start();
        }
    }
}

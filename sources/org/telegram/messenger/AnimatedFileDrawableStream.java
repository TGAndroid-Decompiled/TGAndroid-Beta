package org.telegram.messenger;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public class AnimatedFileDrawableStream implements lc4 {
    public final boolean E;
    public int F;
    public boolean G;
    public kc4 a;
    public CountDownLatch b;
    public final TLRPC.Document c;
    public final ep5 d;
    public final Object e;
    public final int f;
    public volatile boolean h;
    public final Object n = new Object();
    public long r;
    public boolean s;
    public final boolean w;
    public boolean x;
    public String y;

    public AnimatedFileDrawableStream(TLRPC.Document document, ep5 ep5Var, Object obj, int i, boolean z, int i2, int i3) {
        this.c = document;
        this.d = ep5Var;
        this.e = obj;
        this.f = i;
        this.w = z;
        this.E = i2;
        ad4 G = ad4.G(i);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        kc4[] kc4VarArr = new kc4[1];
        ad4.K.c(new mc4(G, kc4VarArr, document, ep5Var, obj, i2, this, 0L, z, i3, countDownLatch));
        ad4.a(countDownLatch, true);
        this.a = kc4VarArr[0];
    }

    @Override
    public final void a() {
        CountDownLatch countDownLatch = this.b;
        if (countDownLatch != null) {
            countDownLatch.countDown();
            this.b = null;
        }
    }

    public final void b(boolean z) {
        boolean z2;
        if (this.h) {
            return;
        }
        synchronized (this.n) {
            CountDownLatch countDownLatch = this.b;
            if (countDownLatch != null) {
                countDownLatch.countDown();
                this.b = null;
                if (z && !this.h && !this.w) {
                    ad4.G(this.f).Z(this.c, false, true);
                }
            }
            Object obj = this.e;
            if (obj instanceof s67) {
                s67 s67Var = (s67) obj;
                sr3 q = sr3.q(s67Var.K1);
                int e1 = s67Var.e1();
                ArrayList arrayList = q.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        if (((s67) arrayList.get(i)).k.id == e1) {
                            z2 = true;
                            break;
                        }
                        i++;
                    } else {
                        z2 = false;
                        break;
                    }
                }
                if (z2) {
                    z = false;
                }
            }
            if (z) {
                c();
            }
            this.h = true;
        }
    }

    public final void c() {
        int i = this.f;
        ad4.G(i).f(this.c);
        ep5 ep5Var = this.d;
        if (ep5Var != null) {
            ad4.G(i).e(null, null, null, ep5Var.f, "mp4", null);
        }
    }

    public void cancel() {
        b(true);
    }

    public final void d() {
        synchronized (this.n) {
            this.h = false;
        }
    }

    public String getFinishedFilePath() {
        return this.y;
    }

    public boolean isCanceled() {
        return this.h;
    }

    public boolean isFinishedLoadingFile() {
        return this.x;
    }

    public int read(int i, int i2) {
        boolean z;
        long j;
        ?? r10;
        long j2;
        boolean z2;
        int i3;
        int i4;
        int i5 = i2;
        synchronized (this.n) {
            int i6 = 0;
            ?? r2 = 1;
            if (this.h) {
                int i7 = this.F + 1;
                this.F = i7;
                if (!this.G && i7 > 200) {
                    this.G = true;
                    fd4.g(new RuntimeException("infinity stream reading!!!"), true);
                }
                return 0;
            } else if (i5 == 0) {
                return 0;
            } else {
                long j3 = 0;
                while (j3 == 0) {
                    try {
                        kc4 kc4Var = this.a;
                        j = i;
                        kc4Var.getClass();
                        CountDownLatch countDownLatch = new CountDownLatch(r2);
                        r10 = new long[2];
                        Utilities.d.c(new zw4(kc4Var, (Serializable) r10, j, i5, countDownLatch, (byte) 4));
                        try {
                            countDownLatch.await();
                        } catch (Exception unused) {
                        }
                        j2 = r10[i6];
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        if (!this.x) {
                            try {
                                if (r10[r2] != 0) {
                                    this.x = r2;
                                    this.y = this.a.L0.getAbsolutePath();
                                }
                            } catch (Exception e2) {
                                e = e2;
                                z = i6;
                                j3 = j2;
                                fd4.g(e, z);
                                return (int) j3;
                            }
                        }
                        if (j2 == 0) {
                            synchronized (this.n) {
                                if (this.h) {
                                    c();
                                    return i6;
                                }
                                this.b = new CountDownLatch(r2);
                                if (!this.a.Z && this.r == j && !this.w) {
                                    z2 = r2;
                                    i4 = i6;
                                } else {
                                    ad4 G = ad4.G(this.f);
                                    TLRPC.Document document = this.c;
                                    ep5 ep5Var = this.d;
                                    Object obj = this.e;
                                    boolean z3 = this.w;
                                    boolean z4 = this.E;
                                    if (document == null) {
                                        i3 = r2;
                                    } else {
                                        i3 = i6;
                                    }
                                    CountDownLatch countDownLatch2 = new CountDownLatch(r2);
                                    int i8 = r2;
                                    kc4[] kc4VarArr = new kc4[i8];
                                    boolean z5 = i8;
                                    i4 = i6;
                                    ad4.K.c(new mc4(G, kc4VarArr, document, ep5Var, obj, z4 ? 1 : 0, this, j, z3, i3, countDownLatch2));
                                    ad4.a(countDownLatch2, z5);
                                    kc4 kc4Var2 = kc4VarArr[i4];
                                    kc4 kc4Var3 = this.a;
                                    if (kc4Var3 != kc4Var2) {
                                        try {
                                            kc4Var3.getClass();
                                            Utilities.d.c(new bc4(kc4Var3, this, z5 ? (byte) 1 : (byte) 0));
                                            this.a = kc4Var2;
                                        } catch (Exception e3) {
                                            e = e3;
                                            j3 = j2;
                                            z = i4;
                                            fd4.g(e, z);
                                            return (int) j3;
                                        }
                                    }
                                    this.r = j + j2;
                                    z2 = z5;
                                }
                                synchronized (this.n) {
                                    if (this.h) {
                                        this.b = null;
                                        c();
                                        return i4;
                                    }
                                }
                                if (!this.w) {
                                    ad4.G(this.f).b0(this.c, i4, z2);
                                }
                                CountDownLatch countDownLatch3 = this.b;
                                if (countDownLatch3 != null) {
                                    this.s = z2;
                                    countDownLatch3.await();
                                    this.s = false;
                                }
                            }
                        } else {
                            z2 = r2;
                        }
                        r2 = z2;
                        j3 = j2;
                        i6 = 0;
                        i5 = i2;
                    } catch (Exception e4) {
                        e = e4;
                        j3 = j2;
                        z = 0;
                        fd4.g(e, z);
                        return (int) j3;
                    }
                }
                this.r = i + j3;
                return (int) j3;
            }
        }
    }
}

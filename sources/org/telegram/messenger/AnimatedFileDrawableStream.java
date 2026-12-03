package org.telegram.messenger;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public class AnimatedFileDrawableStream implements ae4 {
    public final boolean E;
    public int F;
    public boolean G;
    public zd4 a;
    public CountDownLatch b;
    public final TLRPC.Document c;
    public final cr5 d;
    public final Object e;
    public final int f;
    public volatile boolean h;
    public final Object n = new Object();
    public long r;
    public boolean s;
    public final boolean w;
    public boolean x;
    public String y;

    public AnimatedFileDrawableStream(TLRPC.Document document, cr5 cr5Var, Object obj, int i, boolean z, int i2, int i3) {
        this.c = document;
        this.d = cr5Var;
        this.e = obj;
        this.f = i;
        this.w = z;
        this.E = i2;
        pe4 H = pe4.H(i);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        zd4[] zd4VarArr = new zd4[1];
        pe4.K.c(new be4(H, zd4VarArr, document, cr5Var, obj, i2, this, 0L, z, i3, countDownLatch));
        pe4.a(countDownLatch, true);
        this.a = zd4VarArr[0];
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
                    pe4.H(this.f).b0(this.c, false, true);
                }
            }
            Object obj = this.e;
            if (obj instanceof s87) {
                s87 s87Var = (s87) obj;
                ms3 q = ms3.q(s87Var.K1);
                int e1 = s87Var.e1();
                ArrayList arrayList = q.H;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        if (((s87) arrayList.get(i)).k.id == e1) {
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
        pe4.H(i).g(this.c);
        cr5 cr5Var = this.d;
        if (cr5Var != null) {
            pe4.H(i).e(null, null, null, cr5Var.f, "mp4", null);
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
                    ue4.g(new RuntimeException("infinity stream reading!!!"), true);
                }
                return 0;
            } else if (i5 == 0) {
                return 0;
            } else {
                long j3 = 0;
                while (j3 == 0) {
                    try {
                        zd4 zd4Var = this.a;
                        j = i;
                        zd4Var.getClass();
                        CountDownLatch countDownLatch = new CountDownLatch(r2);
                        r10 = new long[2];
                        Utilities.d.c(new py4(zd4Var, (Serializable) r10, j, i5, countDownLatch, (byte) 4));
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
                                ue4.g(e, z);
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
                                    pe4 H = pe4.H(this.f);
                                    TLRPC.Document document = this.c;
                                    cr5 cr5Var = this.d;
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
                                    zd4[] zd4VarArr = new zd4[i8];
                                    boolean z5 = i8;
                                    i4 = i6;
                                    pe4.K.c(new be4(H, zd4VarArr, document, cr5Var, obj, z4 ? 1 : 0, this, j, z3, i3, countDownLatch2));
                                    pe4.a(countDownLatch2, z5);
                                    zd4 zd4Var2 = zd4VarArr[i4];
                                    zd4 zd4Var3 = this.a;
                                    if (zd4Var3 != zd4Var2) {
                                        try {
                                            zd4Var3.getClass();
                                            Utilities.d.c(new qd4(zd4Var3, this, z5 ? (byte) 1 : (byte) 0));
                                            this.a = zd4Var2;
                                        } catch (Exception e3) {
                                            e = e3;
                                            j3 = j2;
                                            z = i4;
                                            ue4.g(e, z);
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
                                    pe4.H(this.f).d0(this.c, i4, z2);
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
                        ue4.g(e, z);
                        return (int) j3;
                    }
                }
                this.r = i + j3;
                return (int) j3;
            }
        }
    }
}

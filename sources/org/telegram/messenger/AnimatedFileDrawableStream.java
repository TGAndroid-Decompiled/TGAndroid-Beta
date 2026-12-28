package org.telegram.messenger;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
public class AnimatedFileDrawableStream implements ag4 {
    public final boolean H;
    public int I;
    public boolean J;
    public zf4 a;
    public CountDownLatch b;
    public final TLRPC.Document c;
    public final yt5 d;
    public final Object e;
    public final int f;
    public volatile boolean h;
    public final Object n = new Object();
    public long r;
    public boolean s;
    public final boolean w;
    public boolean x;
    public String y;

    public AnimatedFileDrawableStream(TLRPC.Document document, yt5 yt5Var, Object obj, int i, boolean z, int i2, int i3) {
        this.c = document;
        this.d = yt5Var;
        this.e = obj;
        this.f = i;
        this.w = z;
        this.H = i2;
        og4 I = og4.I(i);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        zf4[] zf4VarArr = new zf4[1];
        og4.N.b(new bg4(I, zf4VarArr, document, yt5Var, obj, i2, this, 0L, z, i3, countDownLatch));
        og4.a(countDownLatch, true);
        this.a = zf4VarArr[0];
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
                    og4.I(this.f).c0(this.c, false, true);
                }
            }
            Object obj = this.e;
            if (obj instanceof xa7) {
                xa7 xa7Var = (xa7) obj;
                au3 q = au3.q(xa7Var.K1);
                int j1 = xa7Var.j1();
                ArrayList arrayList = q.K;
                int i = 0;
                while (true) {
                    if (i < arrayList.size()) {
                        if (((xa7) arrayList.get(i)).k.id == j1) {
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
        og4.I(i).g(this.c);
        yt5 yt5Var = this.d;
        if (yt5Var != null) {
            og4.I(i).e(null, null, null, yt5Var.f, "mp4", null);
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
        long[] jArr;
        long j2;
        boolean z2;
        int i3;
        int i4;
        int i5 = i2;
        synchronized (this.n) {
            int i6 = 0;
            ?? r2 = 1;
            if (this.h) {
                int i7 = this.I + 1;
                this.I = i7;
                if (!this.J && i7 > 200) {
                    this.J = true;
                    tg4.g(new RuntimeException("infinity stream reading!!!"), true);
                }
                return 0;
            } else if (i5 == 0) {
                return 0;
            } else {
                long j3 = 0;
                while (j3 == 0) {
                    try {
                        zf4 zf4Var = this.a;
                        j = i;
                        zf4Var.getClass();
                        CountDownLatch countDownLatch = new CountDownLatch(r2);
                        jArr = new long[2];
                        Utilities.d.b(new z05(zf4Var, jArr, j, i5, countDownLatch));
                        try {
                            countDownLatch.await();
                        } catch (Exception unused) {
                        }
                        j2 = jArr[i6];
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        if (!this.x) {
                            try {
                                if (jArr[r2] != 0) {
                                    this.x = r2;
                                    this.y = this.a.I0.getAbsolutePath();
                                }
                            } catch (Exception e2) {
                                e = e2;
                                z = i6;
                                j3 = j2;
                                tg4.g(e, z);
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
                                if (!this.a.Y && this.r == j && !this.w) {
                                    z2 = r2;
                                    i4 = i6;
                                } else {
                                    og4 I = og4.I(this.f);
                                    TLRPC.Document document = this.c;
                                    yt5 yt5Var = this.d;
                                    Object obj = this.e;
                                    boolean z3 = this.w;
                                    boolean z4 = this.H;
                                    if (document == null) {
                                        i3 = r2;
                                    } else {
                                        i3 = i6;
                                    }
                                    CountDownLatch countDownLatch2 = new CountDownLatch(r2);
                                    int i8 = r2;
                                    zf4[] zf4VarArr = new zf4[i8];
                                    boolean z5 = i8;
                                    i4 = i6;
                                    og4.N.b(new bg4(I, zf4VarArr, document, yt5Var, obj, z4 ? 1 : 0, this, j, z3, i3, countDownLatch2));
                                    og4.a(countDownLatch2, z5);
                                    zf4 zf4Var2 = zf4VarArr[i4];
                                    zf4 zf4Var3 = this.a;
                                    if (zf4Var3 != zf4Var2) {
                                        try {
                                            zf4Var3.getClass();
                                            Utilities.d.b(new qf4(zf4Var3, this, z5 ? (byte) 1 : (byte) 0));
                                            this.a = zf4Var2;
                                        } catch (Exception e3) {
                                            e = e3;
                                            j3 = j2;
                                            z = i4;
                                            tg4.g(e, z);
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
                                    og4.I(this.f).e0(this.c, i4, z2);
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
                        tg4.g(e, z);
                        return (int) j3;
                    }
                }
                this.r = i + j3;
                return (int) j3;
            }
        }
    }
}

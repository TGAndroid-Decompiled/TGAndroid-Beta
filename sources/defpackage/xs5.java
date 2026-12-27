package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class xs5 extends yz6 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final ec3 J;
    public final kc3 K;
    public final k61 L;
    public final boolean M;
    public final boolean N;
    public final ywd O;
    public final vg3 P;
    public final List Q;
    public final xx3 R;
    public final yx5 S;
    public final te8 T;
    public final boolean U;
    public final boolean V;
    public k61 W;
    public xt5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public tq9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public xs5(vg3 vg3Var, ec3 ec3Var, kc3 kc3Var, cx4 cx4Var, boolean z, ec3 ec3Var2, kc3 kc3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, ywd ywdVar, xx3 xx3Var, k61 k61Var, yx5 yx5Var, te8 te8Var, boolean z6, boolean z7, ex8 ex8Var, String str) {
        super(ec3Var, kc3Var, cx4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = kc3Var2;
        this.J = ec3Var2;
        this.Z = kc3Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = ywdVar;
        this.N = z4;
        this.P = vg3Var;
        this.Q = list;
        this.R = xx3Var;
        this.L = k61Var;
        this.S = yx5Var;
        this.T = te8Var;
        this.f0 = z6;
        this.H = z7;
        vv4 vv4Var = t06.b;
        this.c0 = tq9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] e(String str) {
        int i;
        if (xzf.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        if (byteArray.length > 16) {
            i = byteArray.length - 16;
        } else {
            i = 0;
        }
        System.arraycopy(byteArray, i, bArr, (16 - byteArray.length) + i, byteArray.length - i);
        return bArr;
    }

    @Override
    public final void a() {
        k61 k61Var;
        this.X.getClass();
        if (this.W == null && (k61Var = this.L) != null) {
            mf4 a = ((mf4) k61Var.b).a();
            if ((a instanceof tae) || (a instanceof h05)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        kc3 kc3Var = this.K;
        ec3 ec3Var = this.J;
        if (this.Z) {
            ec3Var.getClass();
            kc3Var.getClass();
            d(ec3Var, kc3Var, this.V);
            this.Y = 0;
            this.Z = false;
        }
        if (!this.a0) {
            if (!this.N) {
                d(this.r, this.b, this.U);
            }
            this.b0 = !this.a0;
        }
    }

    public final void d(ec3 ec3Var, kc3 kc3Var, boolean z) {
        kc3 b;
        boolean z2;
        boolean z3;
        int i = this.Y;
        if (z) {
            if (i != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            z2 = z3;
            b = kc3Var;
        } else {
            b = kc3Var.b(i);
            z2 = false;
        }
        try {
            pg3 h = h(ec3Var, b);
            if (z2) {
                h.j(this.Y, false);
            }
            do {
                try {
                    if (this.a0) {
                        break;
                    }
                } catch (EOFException e) {
                    if ((this.d.f & 16384) != 0) {
                        ((mf4) this.W.b).d(0L, 0L);
                    } else {
                        long j = kc3Var.f;
                        if (j != -1 && h.d >= kc3Var.e + j) {
                            throw we8.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((mf4) this.W.b).b(h, k61.f) == 0);
            this.Y = (int) (h.d - kc3Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            lpg.a(ec3Var);
            throw th;
        }
        lpg.a(ec3Var);
    }

    public final int f(int i) {
        i4h.q(!this.f0);
        tq9 tq9Var = this.c0;
        if (i >= tq9Var.d) {
            return 0;
        }
        return ((Integer) tq9Var.get(i)).intValue();
    }

    public final boolean g() {
        if (this.e0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.pg3 h(defpackage.ec3 r33, defpackage.kc3 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs5.h(ec3, kc3):pg3");
    }

    @Override
    public final void p() {
        this.a0 = true;
    }
}

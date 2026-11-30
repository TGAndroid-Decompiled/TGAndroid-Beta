package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class yi5 extends mo6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final t73 G;
    public final z73 H;
    public final r31 I;
    public final boolean J;
    public final boolean K;
    public final rwb L;
    public final ub3 M;
    public final List N;
    public final ur3 O;
    public final yn5 P;
    public final i18 Q;
    public final boolean R;
    public final boolean S;
    public r31 T;
    public yj5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public yc9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public yi5(ub3 ub3Var, t73 t73Var, z73 z73Var, np4 np4Var, boolean z, t73 t73Var2, z73 z73Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, rwb rwbVar, ur3 ur3Var, r31 r31Var, yn5 yn5Var, i18 i18Var, boolean z6, boolean z7, sj8 sj8Var, String str) {
        super(t73Var, z73Var, np4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = z73Var2;
        this.G = t73Var2;
        this.W = z73Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = rwbVar;
        this.K = z4;
        this.M = ub3Var;
        this.N = list;
        this.O = ur3Var;
        this.I = r31Var;
        this.P = yn5Var;
        this.Q = i18Var;
        this.c0 = z6;
        this.E = z7;
        qq5 qq5Var = sq5.b;
        this.Z = yc9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i;
        if (dwd.c(str).startsWith("0x")) {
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
        r31 r31Var;
        this.U.getClass();
        if (this.T == null && (r31Var = this.I) != null) {
            p84 a = ((p84) r31Var.b).a();
            if ((a instanceof gac) || (a instanceof js4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        z73 z73Var = this.H;
        t73 t73Var = this.G;
        if (this.W) {
            t73Var.getClass();
            z73Var.getClass();
            e(t73Var, z73Var, this.S);
            this.V = 0;
            this.W = false;
        }
        if (!this.X) {
            if (!this.K) {
                e(this.r, this.b, this.R);
            }
            this.Y = !this.X;
        }
    }

    @Override
    public final void c() {
        this.X = true;
    }

    public final void e(t73 t73Var, z73 z73Var, boolean z) {
        z73 b;
        boolean z2;
        boolean z3;
        int i = this.V;
        if (z) {
            if (i != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            z2 = z3;
            b = z73Var;
        } else {
            b = z73Var.b(i);
            z2 = false;
        }
        try {
            ob3 i2 = i(t73Var, b);
            if (z2) {
                i2.m(this.V, false);
            }
            do {
                try {
                    if (this.X) {
                        break;
                    }
                } catch (EOFException e) {
                    if ((this.d.f & 16384) != 0) {
                        ((p84) this.T.b).d(0L, 0L);
                    } else {
                        long j = z73Var.f;
                        if (j != -1 && i2.d >= z73Var.e + j) {
                            throw l18.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((p84) this.T.b).b(i2, r31.f) == 0);
            this.V = (int) (i2.d - z73Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            tle.a(t73Var);
            throw th;
        }
        tle.a(t73Var);
    }

    public final int g(int i) {
        u0f.p(!this.c0);
        yc9 yc9Var = this.Z;
        if (i >= yc9Var.d) {
            return 0;
        }
        return ((Integer) yc9Var.get(i)).intValue();
    }

    public final boolean h() {
        if (this.b0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.ob3 i(defpackage.t73 r33, defpackage.z73 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi5.i(t73, z73):ob3");
    }
}

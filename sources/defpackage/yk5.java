package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class yk5 extends qq6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final g93 G;
    public final m93 H;
    public final p41 I;
    public final boolean J;
    public final boolean K;
    public final h0c L;
    public final hd3 M;
    public final List N;
    public final kt3 O;
    public final yp5 P;
    public final l48 Q;
    public final boolean R;
    public final boolean S;
    public p41 T;
    public yl5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public yf9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public yk5(hd3 hd3Var, g93 g93Var, m93 m93Var, mr4 mr4Var, boolean z, g93 g93Var2, m93 m93Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, h0c h0cVar, kt3 kt3Var, p41 p41Var, yp5 yp5Var, l48 l48Var, boolean z6, boolean z7, vm8 vm8Var, String str) {
        super(g93Var, m93Var, mr4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = m93Var2;
        this.G = g93Var2;
        this.W = m93Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = h0cVar;
        this.K = z4;
        this.M = hd3Var;
        this.N = list;
        this.O = kt3Var;
        this.I = p41Var;
        this.P = yp5Var;
        this.Q = l48Var;
        this.c0 = z6;
        this.E = z7;
        ps5 ps5Var = rs5.b;
        this.Z = yf9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i;
        if (wzd.c(str).startsWith("0x")) {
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
        p41 p41Var;
        this.U.getClass();
        if (this.T == null && (p41Var = this.I) != null) {
            ea4 a = ((ea4) p41Var.b).a();
            if ((a instanceof wdc) || (a instanceof iu4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        m93 m93Var = this.H;
        g93 g93Var = this.G;
        if (this.W) {
            g93Var.getClass();
            m93Var.getClass();
            d(g93Var, m93Var, this.S);
            this.V = 0;
            this.W = false;
        }
        if (!this.X) {
            if (!this.K) {
                d(this.r, this.b, this.R);
            }
            this.Y = !this.X;
        }
    }

    public final void d(g93 g93Var, m93 m93Var, boolean z) {
        m93 b;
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
            b = m93Var;
        } else {
            b = m93Var.b(i);
            z2 = false;
        }
        try {
            bd3 i2 = i(g93Var, b);
            if (z2) {
                i2.l(this.V, false);
            }
            do {
                try {
                    if (this.X) {
                        break;
                    }
                } catch (EOFException e) {
                    if ((this.d.f & 16384) != 0) {
                        ((ea4) this.T.b).d(0L, 0L);
                    } else {
                        long j = m93Var.f;
                        if (j != -1 && i2.d >= m93Var.e + j) {
                            throw o48.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((ea4) this.T.b).b(i2, p41.f) == 0);
            this.V = (int) (i2.d - m93Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            rpe.a(g93Var);
            throw th;
        }
        rpe.a(g93Var);
    }

    @Override
    public final void e() {
        this.X = true;
    }

    public final int g(int i) {
        q4f.p(!this.c0);
        yf9 yf9Var = this.Z;
        if (i >= yf9Var.d) {
            return 0;
        }
        return ((Integer) yf9Var.get(i)).intValue();
    }

    public final boolean h() {
        if (this.b0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.bd3 i(defpackage.g93 r33, defpackage.m93 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk5.i(g93, m93):bd3");
    }
}

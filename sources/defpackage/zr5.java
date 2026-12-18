package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
public final class zr5 extends vy6 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final ib3 J;
    public final ob3 K;
    public final q51 L;
    public final boolean M;
    public final boolean N;
    public final pbc O;
    public final zf3 P;
    public final List Q;
    public final vw3 R;
    public final ax5 S;
    public final jd8 T;
    public final boolean U;
    public final boolean V;
    public q51 W;
    public zs5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public hp9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public zr5(zf3 zf3Var, ib3 ib3Var, ob3 ob3Var, ew4 ew4Var, boolean z, ib3 ib3Var2, ob3 ob3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, pbc pbcVar, vw3 vw3Var, q51 q51Var, ax5 ax5Var, jd8 jd8Var, boolean z6, boolean z7, wv8 wv8Var, String str) {
        super(ib3Var, ob3Var, ew4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = ob3Var2;
        this.J = ib3Var2;
        this.Z = ob3Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = pbcVar;
        this.N = z4;
        this.P = zf3Var;
        this.Q = list;
        this.R = vw3Var;
        this.L = q51Var;
        this.S = ax5Var;
        this.T = jd8Var;
        this.f0 = z6;
        this.H = z7;
        xu4 xu4Var = uz5.b;
        this.c0 = hp9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] e(String str) {
        int i;
        if (vde.c(str).startsWith("0x")) {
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
        q51 q51Var;
        this.X.getClass();
        if (this.W == null && (q51Var = this.L) != null) {
            pe4 a = ((pe4) q51Var.b).a();
            if ((a instanceof kpc) || (a instanceof iz4)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        ob3 ob3Var = this.K;
        ib3 ib3Var = this.J;
        if (this.Z) {
            ib3Var.getClass();
            ob3Var.getClass();
            d(ib3Var, ob3Var, this.V);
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

    public final void d(ib3 ib3Var, ob3 ob3Var, boolean z) {
        ob3 b;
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
            b = ob3Var;
        } else {
            b = ob3Var.b(i);
            z2 = false;
        }
        try {
            tf3 i2 = i(ib3Var, b);
            if (z2) {
                i2.h(this.Y, false);
            }
            do {
                try {
                    if (this.a0) {
                        break;
                    }
                } catch (EOFException e) {
                    if ((this.d.f & 16384) != 0) {
                        ((pe4) this.W.b).d(0L, 0L);
                    } else {
                        long j = ob3Var.f;
                        if (j != -1 && i2.d >= ob3Var.e + j) {
                            throw md8.a(null, e);
                        }
                        throw e;
                    }
                }
            } while (((pe4) this.W.b).b(i2, q51.f) == 0);
            this.Y = (int) (i2.d - ob3Var.e);
        } catch (Exception unused) {
        } catch (Throwable th) {
            o3f.a(ib3Var);
            throw th;
        }
        o3f.a(ib3Var);
    }

    public final int f(int i) {
        nif.q(!this.f0);
        hp9 hp9Var = this.c0;
        if (i >= hp9Var.d) {
            return 0;
        }
        return ((Integer) hp9Var.get(i)).intValue();
    }

    @Override
    public final void g() {
        this.a0 = true;
    }

    public final boolean h() {
        if (this.e0 != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final defpackage.tf3 i(defpackage.ib3 r33, defpackage.ob3 r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zr5.i(ib3, ob3):tf3");
    }
}

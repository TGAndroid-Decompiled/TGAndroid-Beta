package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class yg2 extends soe {
    public int a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final eh2 m;
    public final SparseIntArray b = new SparseIntArray();
    public final SparseIntArray c = new SparseIntArray();
    public final ArrayList j = new ArrayList();
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public yg2(eh2 eh2Var) {
        this.m = eh2Var;
    }

    public static void f(int i, int i2, SparseIntArray sparseIntArray) {
        if (i2 >= 0) {
            sparseIntArray.put(i2, i);
        }
    }

    @Override
    public final boolean a(int i, int i2) {
        if (b(i, i2) && this.m.D0 != i2) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(int i, int i2) {
        int i3 = this.h;
        eh2 eh2Var = this.m;
        if (i >= i3 && i < this.i && i2 >= eh2Var.X0 && i2 < eh2Var.Y0) {
            return ((TLObject) this.k.get(i - i3)).equals(eh2Var.G.get(i2 - eh2Var.X0));
        }
        int i4 = this.f;
        if (i >= i4 && i < this.g && i2 >= eh2Var.U0 && i2 < eh2Var.V0) {
            return ((TLObject) this.l.get(i - i4)).equals(eh2Var.H.get(i2 - eh2Var.U0));
        }
        int i5 = this.d;
        if (i >= i5 && i < this.e && i2 >= eh2Var.E0 && i2 < eh2Var.F0) {
            return ((TLObject) this.j.get(i - i5)).equals(eh2Var.F.get(i2 - eh2Var.E0));
        }
        if (this.b.get(i) == this.c.get(i2)) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        return this.m.d1;
    }

    @Override
    public final int d() {
        return this.a;
    }

    public final void e(SparseIntArray sparseIntArray) {
        sparseIntArray.clear();
        eh2 eh2Var = this.m;
        f(1, eh2Var.v0, sparseIntArray);
        f(2, eh2Var.z0, sparseIntArray);
        f(3, eh2Var.A0, sparseIntArray);
        f(4, eh2Var.C0, sparseIntArray);
        f(5, eh2Var.D0, sparseIntArray);
        f(6, eh2Var.G0, sparseIntArray);
        f(7, eh2Var.H0, sparseIntArray);
        f(8, eh2Var.s0, sparseIntArray);
        f(9, eh2Var.t0, sparseIntArray);
        f(10, eh2Var.u0, sparseIntArray);
        f(11, eh2Var.b1, sparseIntArray);
        f(12, eh2Var.c1, sparseIntArray);
        f(13, eh2Var.S, sparseIntArray);
        f(14, eh2Var.T, sparseIntArray);
        f(15, eh2Var.U, sparseIntArray);
        f(16, eh2Var.e0, sparseIntArray);
        f(17, eh2Var.d0, sparseIntArray);
        f(18, eh2Var.f0, sparseIntArray);
        f(19, eh2Var.h0, sparseIntArray);
        f(20, eh2Var.m0, sparseIntArray);
        f(21, eh2Var.i0, sparseIntArray);
        f(22, eh2Var.j0, sparseIntArray);
        int i = 23;
        f(23, eh2Var.k0, sparseIntArray);
        if (eh2Var.x) {
            i = 24;
            f(24, eh2Var.l0, sparseIntArray);
        }
        f(i + 1, eh2Var.g0, sparseIntArray);
        f(i + 2, eh2Var.B0, sparseIntArray);
        f(i + 3, eh2Var.T0, sparseIntArray);
        f(i + 4, eh2Var.W0, sparseIntArray);
        f(i + 5, eh2Var.Z0, sparseIntArray);
        f(i + 6, eh2Var.N0, sparseIntArray);
        f(i + 7, eh2Var.O0, sparseIntArray);
        f(i + 8, eh2Var.P0, sparseIntArray);
        f(i + 9, eh2Var.Q0, sparseIntArray);
        f(i + 10, eh2Var.S0, sparseIntArray);
        f(i + 11, eh2Var.R0, sparseIntArray);
        f(i + 12, eh2Var.a1, sparseIntArray);
        f(i + 13, eh2Var.f1, sparseIntArray);
        f(i + 14, eh2Var.g1, sparseIntArray);
        f(i + 15, eh2Var.h1, sparseIntArray);
        f(i + 16, eh2Var.i1, sparseIntArray);
        f(i + 17, eh2Var.j1, sparseIntArray);
        f(i + 18, eh2Var.n0, sparseIntArray);
        f(i + 19, eh2Var.o0, sparseIntArray);
        f(i + 20, eh2Var.p0, sparseIntArray);
        f(i + 21, eh2Var.q0, sparseIntArray);
        f(i + 22, eh2Var.r0, sparseIntArray);
    }
}

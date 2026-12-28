package defpackage;

import android.content.Context;
import android.util.SparseArray;
public final class ys6 extends uqa {
    public final zs6 n2;

    public ys6(zs6 zs6Var, Context context, long j, nqa nqaVar, vub vubVar, rzc rzcVar, int i, zs6 zs6Var2, xs6 xs6Var, wie wieVar, kn0 kn0Var) {
        super(context, j, nqaVar, 0, null, vubVar, rzcVar, i, 0, zs6Var2, xs6Var, 0, wieVar, kn0Var);
        this.n2 = zs6Var;
    }

    @Override
    public final boolean I() {
        zs6 zs6Var = this.n2;
        if (!zs6Var.l0() && zs6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void Q0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        zs6 zs6Var = this.n2;
        zs6Var.w = sparseArray;
        v61 v61Var = zs6Var.R;
        if (v61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            v61Var.setEnabled(z);
            zs6Var.R.c(size, true);
            if (zs6Var.V.getClosestTab() == 8) {
                zs6Var.R.i(ki6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void Y0(boolean z) {
        zs6 zs6Var = this.n2;
        nm.C2(zs6Var.getParentActivity(), zs6.i0(zs6Var));
    }

    @Override
    public final void Z0() {
        super.Z0();
        this.n2.n0();
    }

    @Override
    public final void a1(float f) {
        int i;
        zs6 zs6Var = this.n2;
        if (zs6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        fq6 fq6Var = zs6Var.N;
        if (fq6Var != null && zs6Var.P != i) {
            zs6Var.P = i;
            fq6Var.r(zs6Var.O[i], true);
        }
        zs6Var.o0(true);
    }

    @Override
    public final int getInitialTab() {
        return this.n2.W;
    }

    @Override
    public final String getStoriesHashtag() {
        return this.n2.h;
    }

    @Override
    public final String getStoriesHashtagUsername() {
        return this.n2.n;
    }

    @Override
    public final boolean l0() {
        zs6 zs6Var = this.n2;
        if (zs6Var.a == 0 && zs6Var.e == zs6Var.getUserConfig().e() && zs6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean m0() {
        return this.n2.l0();
    }

    @Override
    public final boolean o0() {
        if (this.n2.a == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean q() {
        return !this.n2.l0();
    }

    @Override
    public final void s1(boolean z) {
        if (this.r1 != z) {
            super.s1(z);
            zs6 zs6Var = this.n2;
            if (zs6Var.l0()) {
                if (z) {
                    y1(null);
                }
                this.C1 = z;
            }
            fo0 fo0Var = zs6Var.S;
            if (fo0Var != null) {
                fo0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean z0() {
        return this.n2.l0();
    }
}

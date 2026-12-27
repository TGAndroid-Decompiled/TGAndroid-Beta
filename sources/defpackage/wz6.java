package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class wz6 extends s1b {
    public final xz6 n2;

    public wz6(xz6 xz6Var, Context context, long j, k1b k1bVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, xz6 xz6Var2, vz6 vz6Var, krd krdVar, go0 go0Var) {
        super(context, j, k1bVar, 0, null, chatFull, userFull, i, 0, xz6Var2, vz6Var, 0, krdVar, go0Var);
        this.n2 = xz6Var;
    }

    @Override
    public final boolean I() {
        xz6 xz6Var = this.n2;
        if (!xz6Var.l0() && xz6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void P0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        xz6 xz6Var = this.n2;
        xz6Var.w = sparseArray;
        z71 z71Var = xz6Var.R;
        if (z71Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            z71Var.setEnabled(z);
            xz6Var.R.c(size, true);
            if (xz6Var.V.getClosestTab() == 8) {
                xz6Var.R.i(qo6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void X0(boolean z) {
        xz6 xz6Var = this.n2;
        an.C2(xz6Var.getParentActivity(), xz6.i0(xz6Var));
    }

    @Override
    public final void Y0() {
        super.Y0();
        this.n2.n0();
    }

    @Override
    public final void Z0(float f) {
        int i;
        xz6 xz6Var = this.n2;
        if (xz6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        nw6 nw6Var = xz6Var.N;
        if (nw6Var != null && xz6Var.P != i) {
            xz6Var.P = i;
            nw6Var.r(xz6Var.O[i], true);
        }
        xz6Var.o0(true);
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
    public final boolean k0() {
        xz6 xz6Var = this.n2;
        if (xz6Var.a == 0 && xz6Var.e == xz6Var.getUserConfig().e() && xz6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean l0() {
        return this.n2.l0();
    }

    @Override
    public final boolean n0() {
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
    public final void r1(boolean z) {
        if (this.r1 != z) {
            super.r1(z);
            xz6 xz6Var = this.n2;
            if (xz6Var.l0()) {
                if (z) {
                    x1(null);
                }
                this.C1 = z;
            }
            bp0 bp0Var = xz6Var.S;
            if (bp0Var != null) {
                bp0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean y0() {
        return this.n2.l0();
    }
}

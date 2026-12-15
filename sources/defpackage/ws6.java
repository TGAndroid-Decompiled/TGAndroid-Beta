package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class ws6 extends rsa {
    public final xs6 C2;

    public ws6(xs6 xs6Var, Context context, long j, jsa jsaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, xs6 xs6Var2, vs6 vs6Var, ayb aybVar, tm0 tm0Var) {
        super(context, j, jsaVar, 0, null, chatFull, userFull, i, 0, xs6Var2, vs6Var, 0, aybVar, tm0Var);
        this.C2 = xs6Var;
    }

    @Override
    public final boolean I() {
        xs6 xs6Var = this.C2;
        if (!xs6Var.e0() && xs6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void N0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        xs6 xs6Var = this.C2;
        xs6Var.w = sparseArray;
        o61 o61Var = xs6Var.O;
        if (o61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            o61Var.setEnabled(z);
            xs6Var.O.c(size, true);
            if (xs6Var.S.getClosestTab() == 8) {
                xs6Var.O.i(ii6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void V0(boolean z) {
        xs6 xs6Var = this.C2;
        bm.B2(xs6Var.getParentActivity(), xs6.b0(xs6Var));
    }

    @Override
    public final void W0() {
        super.W0();
        this.C2.g0();
    }

    @Override
    public final void X0(float f) {
        int i;
        xs6 xs6Var = this.C2;
        if (xs6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        bq6 bq6Var = xs6Var.K;
        if (bq6Var != null && xs6Var.M != i) {
            xs6Var.M = i;
            bq6Var.r(xs6Var.L[i], true);
        }
        xs6Var.h0(true);
    }

    @Override
    public final int getInitialTab() {
        return this.C2.T;
    }

    @Override
    public final String getStoriesHashtag() {
        return this.C2.h;
    }

    @Override
    public final String getStoriesHashtagUsername() {
        return this.C2.n;
    }

    @Override
    public final boolean k0() {
        xs6 xs6Var = this.C2;
        if (xs6Var.a == 0 && xs6Var.e == xs6Var.getUserConfig().e() && xs6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean l0() {
        return this.C2.e0();
    }

    @Override
    public final boolean n0() {
        if (this.C2.a == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void p1(boolean z) {
        if (this.F1 != z) {
            super.p1(z);
            xs6 xs6Var = this.C2;
            if (xs6Var.e0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            on0 on0Var = xs6Var.P;
            if (on0Var != null) {
                on0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean s() {
        return !this.C2.e0();
    }

    @Override
    public final boolean w0() {
        return this.C2.e0();
    }
}

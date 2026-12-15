package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class ys6 extends tsa {
    public final zs6 C2;

    public ys6(zs6 zs6Var, Context context, long j, lsa lsaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, zs6 zs6Var2, xs6 xs6Var, cyb cybVar, tm0 tm0Var) {
        super(context, j, lsaVar, 0, null, chatFull, userFull, i, 0, zs6Var2, xs6Var, 0, cybVar, tm0Var);
        this.C2 = zs6Var;
    }

    @Override
    public final boolean I() {
        zs6 zs6Var = this.C2;
        if (!zs6Var.e0() && zs6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void N0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        zs6 zs6Var = this.C2;
        zs6Var.w = sparseArray;
        o61 o61Var = zs6Var.O;
        if (o61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            o61Var.setEnabled(z);
            zs6Var.O.c(size, true);
            if (zs6Var.S.getClosestTab() == 8) {
                zs6Var.O.i(ki6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void V0(boolean z) {
        zs6 zs6Var = this.C2;
        bm.B2(zs6Var.getParentActivity(), zs6.b0(zs6Var));
    }

    @Override
    public final void W0() {
        super.W0();
        this.C2.g0();
    }

    @Override
    public final void X0(float f) {
        int i;
        zs6 zs6Var = this.C2;
        if (zs6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        dq6 dq6Var = zs6Var.K;
        if (dq6Var != null && zs6Var.M != i) {
            zs6Var.M = i;
            dq6Var.r(zs6Var.L[i], true);
        }
        zs6Var.h0(true);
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
        zs6 zs6Var = this.C2;
        if (zs6Var.a == 0 && zs6Var.e == zs6Var.getUserConfig().e() && zs6Var.f == 0) {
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
            zs6 zs6Var = this.C2;
            if (zs6Var.e0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            on0 on0Var = zs6Var.P;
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

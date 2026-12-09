package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class zr6 extends kra {
    public final as6 C2;

    public zr6(as6 as6Var, Context context, long j, cra craVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, as6 as6Var2, yr6 yr6Var, iwb iwbVar, sm0 sm0Var) {
        super(context, j, craVar, 0, null, chatFull, userFull, i, 0, as6Var2, yr6Var, 0, iwbVar, sm0Var);
        this.C2 = as6Var;
    }

    @Override
    public final boolean I() {
        as6 as6Var = this.C2;
        if (!as6Var.d0() && as6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void N0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        as6 as6Var = this.C2;
        as6Var.w = sparseArray;
        l61 l61Var = as6Var.O;
        if (l61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            l61Var.setEnabled(z);
            as6Var.O.c(size, true);
            if (as6Var.S.getClosestTab() == 8) {
                as6Var.O.i(kh6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void V0(boolean z) {
        as6 as6Var = this.C2;
        bm.B2(as6Var.getParentActivity(), as6.a0(as6Var));
    }

    @Override
    public final void W0() {
        super.W0();
        this.C2.f0();
    }

    @Override
    public final void X0(float f) {
        int i;
        as6 as6Var = this.C2;
        if (as6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        fp6 fp6Var = as6Var.K;
        if (fp6Var != null && as6Var.M != i) {
            as6Var.M = i;
            fp6Var.r(as6Var.L[i], true);
        }
        as6Var.g0(true);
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
        as6 as6Var = this.C2;
        if (as6Var.a == 0 && as6Var.e == as6Var.getUserConfig().e() && as6Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean l0() {
        return this.C2.d0();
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
            as6 as6Var = this.C2;
            if (as6Var.d0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            nn0 nn0Var = as6Var.P;
            if (nn0Var != null) {
                nn0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean s() {
        return !this.C2.d0();
    }

    @Override
    public final boolean w0() {
        return this.C2.d0();
    }
}

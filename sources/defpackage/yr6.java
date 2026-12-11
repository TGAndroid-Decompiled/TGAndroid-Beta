package defpackage;

import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class yr6 extends era {
    public final zr6 C2;

    public yr6(zr6 zr6Var, Context context, long j, wqa wqaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, zr6 zr6Var2, xr6 xr6Var, ewb ewbVar, tm0 tm0Var) {
        super(context, j, wqaVar, 0, null, chatFull, userFull, i, 0, zr6Var2, xr6Var, 0, ewbVar, tm0Var);
        this.C2 = zr6Var;
    }

    @Override
    public final boolean I() {
        zr6 zr6Var = this.C2;
        if (!zr6Var.e0() && zr6Var.a != 3) {
            return false;
        }
        return true;
    }

    @Override
    public final void N0(SparseArray sparseArray) {
        boolean z;
        int size = sparseArray.size();
        zr6 zr6Var = this.C2;
        zr6Var.w = sparseArray;
        l61 l61Var = zr6Var.O;
        if (l61Var != null) {
            if (size > 0) {
                z = true;
            } else {
                z = false;
            }
            l61Var.setEnabled(z);
            zr6Var.O.c(size, true);
            if (zr6Var.S.getClosestTab() == 8) {
                zr6Var.O.i(jh6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override
    public final void V0(boolean z) {
        zr6 zr6Var = this.C2;
        am.B2(zr6Var.getParentActivity(), zr6.b0(zr6Var));
    }

    @Override
    public final void W0() {
        super.W0();
        this.C2.g0();
    }

    @Override
    public final void X0(float f) {
        int i;
        zr6 zr6Var = this.C2;
        if (zr6Var.a != 1) {
            return;
        }
        if (Math.round(f - 8.0f) > 0) {
            i = 1;
        } else {
            i = 0;
        }
        ep6 ep6Var = zr6Var.K;
        if (ep6Var != null && zr6Var.M != i) {
            zr6Var.M = i;
            ep6Var.r(zr6Var.L[i], true);
        }
        zr6Var.h0(true);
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
        zr6 zr6Var = this.C2;
        if (zr6Var.a == 0 && zr6Var.e == zr6Var.getUserConfig().e() && zr6Var.f == 0) {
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
            zr6 zr6Var = this.C2;
            if (zr6Var.e0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            on0 on0Var = zr6Var.P;
            if (on0Var != null) {
                on0Var.a(z, true);
            }
        }
    }

    @Override
    public final boolean r() {
        return !this.C2.e0();
    }

    @Override
    public final boolean w0() {
        return this.C2.e0();
    }
}

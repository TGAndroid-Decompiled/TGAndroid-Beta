package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class ze9 extends ye9 {
    public final bf9 g0;

    public ze9(bf9 bf9Var, ye9 ye9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(ye9Var, bf9Var.l, bf9Var.w, reactionCount, z, bf9Var.y);
        this.g0 = bf9Var;
    }

    @Override
    public final float j() {
        return this.g0.a;
    }

    @Override
    public final ImageReceiver k() {
        return (ImageReceiver) this.g0.E.get(this.r);
    }

    @Override
    public final xia l() {
        return this.g0.K;
    }

    @Override
    public final boolean m() {
        return this.g0.x.c4();
    }

    @Override
    public final boolean n() {
        bf9 bf9Var = this.g0;
        int j1 = bf9Var.x.j1();
        long h1 = bf9Var.x.h1();
        we9 we9Var = we9.B;
        if (we9Var != null) {
            int i = we9Var.a;
            if (i == 2 || i == 0) {
                long j = we9Var.o;
                if (((j != 0 && h1 == j) || j1 == we9Var.n) && we9Var.p.equals(this.r)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void o() {
        this.g0.E.remove(this.r);
    }
}

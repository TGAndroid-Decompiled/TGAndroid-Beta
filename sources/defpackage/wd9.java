package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class wd9 extends vd9 {
    public final yd9 g0;

    public wd9(yd9 yd9Var, vd9 vd9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(vd9Var, yd9Var.l, yd9Var.w, reactionCount, z, yd9Var.y);
        this.g0 = yd9Var;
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
    public final xha l() {
        return this.g0.K;
    }

    @Override
    public final boolean m() {
        return this.g0.x.Q3();
    }

    @Override
    public final boolean n() {
        yd9 yd9Var = this.g0;
        int f1 = yd9Var.x.f1();
        long d1 = yd9Var.x.d1();
        td9 td9Var = td9.B;
        if (td9Var != null) {
            int i = td9Var.a;
            if (i == 2 || i == 0) {
                long j = td9Var.o;
                if (((j != 0 && d1 == j) || f1 == td9Var.n) && td9Var.p.equals(this.r)) {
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

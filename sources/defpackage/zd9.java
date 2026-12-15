package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class zd9 extends yd9 {
    public final be9 g0;

    public zd9(be9 be9Var, yd9 yd9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(yd9Var, be9Var.l, be9Var.w, reactionCount, z, be9Var.y);
        this.g0 = be9Var;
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
    public final aia l() {
        return this.g0.K;
    }

    @Override
    public final boolean m() {
        return this.g0.x.Q3();
    }

    @Override
    public final boolean n() {
        be9 be9Var = this.g0;
        int f1 = be9Var.x.f1();
        long d1 = be9Var.x.d1();
        wd9 wd9Var = wd9.B;
        if (wd9Var != null) {
            int i = wd9Var.a;
            if (i == 2 || i == 0) {
                long j = wd9Var.o;
                if (((j != 0 && d1 == j) || f1 == wd9Var.n) && wd9Var.p.equals(this.r)) {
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

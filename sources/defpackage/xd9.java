package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class xd9 extends wd9 {
    public final zd9 g0;

    public xd9(zd9 zd9Var, wd9 wd9Var, TLRPC.ReactionCount reactionCount, boolean z) {
        super(wd9Var, zd9Var.l, zd9Var.w, reactionCount, z, zd9Var.y);
        this.g0 = zd9Var;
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
    public final yha l() {
        return this.g0.K;
    }

    @Override
    public final boolean m() {
        return this.g0.x.Q3();
    }

    @Override
    public final boolean n() {
        zd9 zd9Var = this.g0;
        int f1 = zd9Var.x.f1();
        long d1 = zd9Var.x.d1();
        ud9 ud9Var = ud9.B;
        if (ud9Var != null) {
            int i = ud9Var.a;
            if (i == 2 || i == 0) {
                long j = ud9Var.o;
                if (((j != 0 && d1 == j) || f1 == ud9Var.n) && ud9Var.p.equals(this.r)) {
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

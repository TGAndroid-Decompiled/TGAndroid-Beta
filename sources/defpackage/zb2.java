package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class zb2 extends l06 {
    public final TLRPC.Chat x;
    public final ac2 y;

    public zb2(ac2 ac2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = ac2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, j06 j06Var) {
        dc2 dc2Var = this.y.d;
        if (dc2Var.Q) {
            return false;
        }
        dc2Var.Q = true;
        e(new yb2(this, j06Var, (byte) 2), new tg(this, this.x, z, (Runnable) j06Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, k06 k06Var) {
        dc2 dc2Var = this.y.d;
        if (dc2Var.P) {
            return false;
        }
        dc2Var.P = true;
        e(new yb2(this, k06Var, (byte) 2), new tg(this, this.x, z, (Runnable) k06Var, (byte) 10));
        return true;
    }

    public final void e(yb2 yb2Var, Runnable runnable) {
        dc2 dc2Var = this.y.d;
        if (!oe2.T(dc2Var.f)) {
            dc2Var.getMessagesController().R(dc2Var.getParentActivity(), this.x.id, dc2Var, new f92(this, runnable, (byte) 4), yb2Var);
        } else {
            runnable.run();
        }
    }
}

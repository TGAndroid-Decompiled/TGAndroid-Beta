package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class yb2 extends j06 {
    public final TLRPC.Chat x;
    public final zb2 y;

    public yb2(zb2 zb2Var, Context context, TLRPC.Chat chat, TLRPC.Chat chat2) {
        super(context, chat);
        this.y = zb2Var;
        this.x = chat2;
    }

    @Override
    public final boolean a(boolean z, h06 h06Var) {
        cc2 cc2Var = this.y.d;
        if (cc2Var.Q) {
            return false;
        }
        cc2Var.Q = true;
        e(new xb2(this, h06Var, (byte) 2), new sg(this, this.x, z, (Runnable) h06Var, (byte) 11));
        return true;
    }

    @Override
    public final boolean b(boolean z, i06 i06Var) {
        cc2 cc2Var = this.y.d;
        if (cc2Var.P) {
            return false;
        }
        cc2Var.P = true;
        e(new xb2(this, i06Var, (byte) 2), new sg(this, this.x, z, (Runnable) i06Var, (byte) 10));
        return true;
    }

    public final void e(xb2 xb2Var, Runnable runnable) {
        cc2 cc2Var = this.y.d;
        if (!ne2.T(cc2Var.f)) {
            cc2Var.getMessagesController().R(cc2Var.getParentActivity(), this.x.id, cc2Var, new e92(this, runnable, (byte) 4), xb2Var);
        } else {
            runnable.run();
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class w46 implements Runnable {
    public final byte a;
    public final cw1 b;
    public final long c;
    public final TLRPC.Chat d;

    public w46(cw1 cw1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = j;
        this.d = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                c41.b0(cw1Var).I(2131624222, qf6.M0(2131744634, null), pl.U2(qf6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
            default:
                c41.b0(cw1Var).I(2131624222, qf6.M0(2131744634, null), pl.U2(qf6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
        }
    }
}

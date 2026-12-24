package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class wd6 implements Runnable {
    public final byte a;
    public final yx1 b;
    public final long c;
    public final TLRPC.Chat d;

    public wd6(yx1 yx1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = j;
        this.d = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.J1;
                d61.b0(yx1Var).I(2131624237, xo6.M0(2131744444, null), cn.W2(xo6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
            default:
                d61.b0(yx1Var).I(2131624237, xo6.M0(2131744444, null), cn.W2(xo6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
        }
    }
}

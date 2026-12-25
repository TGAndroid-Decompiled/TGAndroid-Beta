package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class zd6 implements Runnable {
    public final byte a;
    public final wx1 b;
    public final long c;
    public final TLRPC.Chat d;

    public zd6(wx1 wx1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = j;
        this.d = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                b61.b0(wx1Var).I(2131624237, uo6.M0(2131744447, null), cn.W2(uo6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
            default:
                b61.b0(wx1Var).I(2131624237, uo6.M0(2131744447, null), cn.W2(uo6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
        }
    }
}

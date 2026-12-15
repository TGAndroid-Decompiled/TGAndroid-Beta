package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class w35 implements Runnable {
    public final byte a;
    public final x35 b;
    public final bb7 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public w35(x35 x35Var, bb7 bb7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = x35Var;
        this.c = bb7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        bb7 bb7Var = this.c;
        x35 x35Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new w35(x35Var, bb7Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                yd2 yd2Var = x35Var.c;
                if (bb7.B0(bb7Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
                    yd2Var.getDelegate().N(yd2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                LaunchActivity.Q().presentFragment(new gw1(bundle));
                return;
        }
    }
}

package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class y35 implements Runnable {
    public final byte a;
    public final z35 b;
    public final db7 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public y35(z35 z35Var, db7 db7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = z35Var;
        this.c = db7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        db7 db7Var = this.c;
        z35 z35Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new y35(z35Var, db7Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                yd2 yd2Var = z35Var.c;
                if (db7.B0(db7Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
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

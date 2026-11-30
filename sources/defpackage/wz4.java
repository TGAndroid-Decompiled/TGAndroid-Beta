package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class wz4 implements Runnable {
    public final byte a;
    public final xz4 b;
    public final a77 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public wz4(xz4 xz4Var, a77 a77Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = xz4Var;
        this.c = a77Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        a77 a77Var = this.c;
        xz4 xz4Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new wz4(xz4Var, a77Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                fc2 fc2Var = xz4Var.c;
                if (a77.B0(a77Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
                    fc2Var.getDelegate().H(fc2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                LaunchActivity.Q().presentFragment(new cv1(bundle));
                return;
        }
    }
}

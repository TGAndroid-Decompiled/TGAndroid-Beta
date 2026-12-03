package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class x10 implements Runnable {
    public final byte a;
    public final g30 b;
    public final u87 c;

    public x10(g30 g30Var, u87 u87Var, byte b) {
        this.a = b;
        this.b = g30Var;
        this.c = u87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u87 u87Var = this.c;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                vg7 vg7Var = g30Var.l2;
                if (vg7Var != null) {
                    TLRPC.Document a = vg7Var.a();
                    vg7Var.c.remove(u87Var);
                    if (vg7Var.a() != a) {
                        vg7Var.e();
                    }
                    if (g30Var.l2.c.isEmpty()) {
                        MediaController.z().k();
                        g30Var.dismiss();
                        return;
                    }
                    es7.f(g30Var.a).k(247, g30Var.l2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = g30Var.v2;
                int i = ygc.t0;
                int i2 = g30Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = u87.B0(u87Var.k);
                if (vh3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (vh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = ah7.s1(g30Var.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", u87Var.f1());
                es7.f(g30Var.a).k(4, new Object[0]);
                launchActivity.u0(new cw1(bundle), false, false);
                g30Var.dismiss();
                return;
        }
    }
}

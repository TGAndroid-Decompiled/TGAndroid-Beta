package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class w10 implements Runnable {
    public final byte a;
    public final f30 b;
    public final t87 c;

    public w10(f30 f30Var, t87 t87Var, byte b) {
        this.a = b;
        this.b = f30Var;
        this.c = t87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t87 t87Var = this.c;
        f30 f30Var = this.b;
        switch (b) {
            case 0:
                ug7 ug7Var = f30Var.l2;
                if (ug7Var != null) {
                    TLRPC.Document a = ug7Var.a();
                    ug7Var.c.remove(t87Var);
                    if (ug7Var.a() != a) {
                        ug7Var.e();
                    }
                    if (f30Var.l2.c.isEmpty()) {
                        MediaController.y().k();
                        f30Var.dismiss();
                        return;
                    }
                    es7.f(f30Var.a).k(247, f30Var.l2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = f30Var.v2;
                int i = ygc.t0;
                int i2 = f30Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = t87.B0(t87Var.k);
                if (uh3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (uh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = zg7.s1(f30Var.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", t87Var.e1());
                es7.f(f30Var.a).k(4, new Object[0]);
                launchActivity.u0(new bw1(bundle), false, false);
                f30Var.dismiss();
                return;
        }
    }
}

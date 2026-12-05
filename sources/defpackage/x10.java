package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class x10 implements Runnable {
    public final byte a;
    public final g30 b;
    public final e97 c;

    public x10(g30 g30Var, e97 e97Var, byte b) {
        this.a = b;
        this.b = g30Var;
        this.c = e97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e97 e97Var = this.c;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                fh7 fh7Var = g30Var.l2;
                if (fh7Var != null) {
                    TLRPC.Document a = fh7Var.a();
                    fh7Var.c.remove(e97Var);
                    if (fh7Var.a() != a) {
                        fh7Var.e();
                    }
                    if (g30Var.l2.c.isEmpty()) {
                        MediaController.z().k();
                        g30Var.dismiss();
                        return;
                    }
                    rt7.f(g30Var.a).k(249, g30Var.l2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = g30Var.v2;
                int i = nic.t0;
                int i2 = g30Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = e97.B0(e97Var.k);
                if (uh3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (uh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = kh7.s1(g30Var.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", e97Var.f1());
                rt7.f(g30Var.a).k(4, new Object[0]);
                launchActivity.u0(new bw1(bundle), false, false);
                g30Var.dismiss();
                return;
        }
    }
}

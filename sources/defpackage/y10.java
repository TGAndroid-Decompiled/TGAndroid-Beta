package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class y10 implements Runnable {
    public final byte a;
    public final i30 b;
    public final s67 c;

    public y10(i30 i30Var, s67 s67Var, byte b) {
        this.a = b;
        this.b = i30Var;
        this.c = s67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s67 s67Var = this.c;
        i30 i30Var = this.b;
        switch (b) {
            case 0:
                te7 te7Var = i30Var.p2;
                if (te7Var != null) {
                    TLRPC.Document a = te7Var.a();
                    te7Var.c.remove(s67Var);
                    if (te7Var.a() != a) {
                        te7Var.e();
                    }
                    if (i30Var.p2.c.isEmpty()) {
                        MediaController.z().k();
                        i30Var.dismiss();
                        return;
                    }
                    op7.f(i30Var.a).k(247, i30Var.p2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = i30Var.z2;
                int i = aec.t0;
                int i2 = i30Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = s67.B0(s67Var.k);
                if (fh3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (fh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat N0 = ye7.t1(i30Var.a).N0(Long.valueOf(-B0));
                    if (N0 != null && N0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -N0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", s67Var.e1());
                op7.f(i30Var.a).k(4, new Object[0]);
                launchActivity.u0(new zv1(bundle), false, false);
                i30Var.dismiss();
                return;
        }
    }
}

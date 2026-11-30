package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class y00 implements Runnable {
    public final byte a;
    public final i20 b;
    public final y57 c;

    public y00(i20 i20Var, y57 y57Var, byte b) {
        this.a = b;
        this.b = i20Var;
        this.c = y57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y57 y57Var = this.c;
        i20 i20Var = this.b;
        switch (b) {
            case 0:
                xd7 xd7Var = i20Var.p2;
                if (xd7Var != null) {
                    TLRPC.Document a = xd7Var.a();
                    xd7Var.c.remove(y57Var);
                    if (xd7Var.a() != a) {
                        xd7Var.e();
                    }
                    if (i20Var.p2.c.isEmpty()) {
                        MediaController.z().k();
                        i20Var.dismiss();
                        return;
                    }
                    ep7.f(i20Var.a).k(248, i20Var.p2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = i20Var.z2;
                int i = pdc.t0;
                int i2 = i20Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = y57.B0(y57Var.k);
                if (fg3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (fg3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = ce7.s1(i20Var.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", y57Var.e1());
                ep7.f(i20Var.a).k(4, new Object[0]);
                launchActivity.u0(new cv1(bundle), false, false);
                i20Var.dismiss();
                return;
        }
    }
}

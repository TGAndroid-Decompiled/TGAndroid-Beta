package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class w0b implements Runnable {
    public final byte a;
    public final c3b b;

    public w0b(c3b c3bVar, byte b) {
        this.a = b;
        this.b = c3bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                c3bVar.a2();
                return;
            case 1:
                c3bVar.onBackPressed();
                return;
            case 2:
                n41 Q = c3bVar.U0().Q(2131624305, 24, ki6.M0(2131749637, null));
                b2b.a(Q);
                Q.j();
                return;
            case 3:
                Bundle bundle = new Bundle();
                long j = c3bVar.R1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == b6f.h(c3bVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                c3b.h2(new ProfileActivity(bundle, null));
                return;
            default:
                new up2(c3bVar.getContext()).show();
                return;
        }
    }
}

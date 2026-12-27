package defpackage;

import android.os.Bundle;
import org.telegram.ui.ProfileActivity;
public final class ybb implements Runnable {
    public final byte a;
    public final geb b;

    public ybb(geb gebVar, byte b) {
        this.a = b;
        this.b = gebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                gebVar.a2();
                return;
            case 1:
                gebVar.onBackPressed();
                return;
            case 2:
                q51 Q = gebVar.U0().Q(2131624305, 24, qo6.M0(2131749637, null));
                fdb.a(Q);
                Q.j();
                return;
            case 3:
                Bundle bundle = new Bundle();
                long j = gebVar.R1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == mfe.h(gebVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                geb.h2(new ProfileActivity(bundle, null));
                return;
            default:
                new zp5(gebVar.getContext()).show();
                return;
        }
    }
}

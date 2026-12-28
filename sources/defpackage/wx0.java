package defpackage;

import android.content.SharedPreferences;
import java.io.File;
import org.telegram.messenger.NotificationRepeat;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;
public final class wx0 implements Runnable {
    public final byte a;
    public final int b;

    public wx0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void run() {
        File R0;
        lyf lyfVar;
        byte b = this.a;
        boolean z = true;
        int i = this.b;
        switch (b) {
            case 0:
                sy6.e0(i).I0(false, true, null);
                return;
            case 1:
                ConnectionsManager.lambda$onUpdate$12(i);
                return;
            case 2:
                ConnectionsManager.lambda$onSessionCreated$13(i);
                return;
            case 3:
                ConnectionsManager.lambda$onLogout$15(i);
                return;
            case 4:
                try {
                    xl7.b0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.I1;
                a.I = true;
                a.K = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    gj7.w1(i).f4 = false;
                    return;
                }
                return;
            case 6:
                yv7.f(i).k(29, new Object[0]);
                return;
            case 7:
                int i2 = NotificationRepeat.a;
                xx7.o0.b(new lx7(xx7.n(i), (byte) 1));
                return;
            case 8:
                OpusDred.lambda$prefetch$5(i);
                return;
            case 9:
                OpusDred.lambda$prefetch$6(i);
                return;
            case 10:
                OpusDred.download(i);
                return;
            case 11:
                OpusDred.lambda$prefetch$3(i);
                return;
            case 12:
                PushListenerController.lambda$processRemoteMessage$3(i);
                return;
            case 13:
                PushListenerController.lambda$processRemoteMessage$4(i);
                return;
            case 14:
                long j = i - 864000;
                try {
                    R0 = nm.R0();
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
                if (R0 != null) {
                    Utilities.clearDir(R0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = gj7.g1().edit();
                    edit.putInt("lastLogsCheckTime", fna.G);
                    edit.apply();
                    return;
                }
                return;
            case 15:
                sy6.e0(i).E(5);
                return;
            case 16:
                boolean z2 = fna.a;
                if (i != 1) {
                    z = false;
                }
                fna.B0 = z;
                gj7.g1().edit().putBoolean("compactMode", fna.B0).apply();
                aje.j(false, false);
                yv7.e().k(286, new Object[0]);
                return;
            case 17:
                String o = mq1.o(i, "/");
                fyf.y(o, fyf.b.keySet());
                fyf.y(o, fyf.c.keySet());
                fyf.y(o, fyf.d.keySet());
                return;
            default:
                fyf.y(i + "/", fyf.b.keySet());
                for (cyf cyfVar : fyf.a.values()) {
                    if (cyfVar.b == i && cyfVar.x.isEmpty() && (lyfVar = cyfVar.v) != null) {
                        lyfVar.n();
                        lyfVar.f = null;
                        lyfVar.h = 0;
                        lyfVar.j = 0;
                        lyfVar.k = false;
                    }
                }
                return;
        }
    }
}

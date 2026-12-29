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
        f2g f2gVar;
        byte b = this.a;
        boolean z = true;
        int i = this.b;
        switch (b) {
            case 0:
                zz6.e0(i).I0(false, true, null);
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
                    cn7.c0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.I1;
                a.I = true;
                a.K = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    mk7.w1(i).f4 = false;
                    return;
                }
                return;
            case 6:
                ex7.f(i).k(29, new Object[0]);
                return;
            case 7:
                int i2 = NotificationRepeat.a;
                dz7.o0.b(new ry7(dz7.n(i), (byte) 1));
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
                    ug4.g(th, true);
                }
                if (R0 != null) {
                    Utilities.clearDir(R0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = mk7.g1().edit();
                    edit.putInt("lastLogsCheckTime", apa.G);
                    edit.apply();
                    return;
                }
                return;
            case 15:
                zz6.e0(i).E(5);
                return;
            case 16:
                boolean z2 = apa.a;
                if (i != 1) {
                    z = false;
                }
                apa.B0 = z;
                mk7.g1().edit().putBoolean("compactMode", apa.B0).apply();
                yle.j(false, false);
                ex7.e().k(286, new Object[0]);
                return;
            case 17:
                String o = oq1.o(i, "/");
                z1g.y(o, z1g.b.keySet());
                z1g.y(o, z1g.c.keySet());
                z1g.y(o, z1g.d.keySet());
                return;
            default:
                z1g.y(i + "/", z1g.b.keySet());
                for (w1g w1gVar : z1g.a.values()) {
                    if (w1gVar.b == i && w1gVar.x.isEmpty() && (f2gVar = w1gVar.v) != null) {
                        f2gVar.n();
                        f2gVar.f = null;
                        f2gVar.h = 0;
                        f2gVar.j = 0;
                        f2gVar.k = false;
                    }
                }
                return;
        }
    }
}

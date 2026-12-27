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
public final class wy0 implements Runnable {
    public final byte a;
    public final int b;

    public wy0(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void run() {
        File R0;
        b8f b8fVar;
        byte b = this.a;
        boolean z = true;
        int i = this.b;
        switch (b) {
            case 0:
                q57.e0(i).I0(false, true, null);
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
                    at7.b0(i).b.executeFast("DELETE FROM search_recent WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 5:
                String str = LaunchActivity.I1;
                a.I = true;
                a.K = 0L;
                if (VoIPService.getSharedInstance() == null) {
                    kq7.w1(i).f4 = false;
                    return;
                }
                return;
            case 6:
                e38.f(i).k(29, new Object[0]);
                return;
            case 7:
                int i2 = NotificationRepeat.a;
                c58.o0.b(new q48(c58.n(i), (byte) 1));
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
                    R0 = an.R0();
                } catch (Throwable th) {
                    mk4.g(th, true);
                }
                if (R0 != null) {
                    Utilities.clearDir(R0.getAbsolutePath(), 0, j, false);
                    SharedPreferences.Editor edit = kq7.g1().edit();
                    edit.putInt("lastLogsCheckTime", pxa.G);
                    edit.apply();
                    return;
                }
                return;
            case 15:
                q57.e0(i).E(5);
                return;
            case 16:
                boolean z2 = pxa.a;
                if (i != 1) {
                    z = false;
                }
                pxa.B0 = z;
                kq7.g1().edit().putBoolean("compactMode", pxa.B0).apply();
                ord.j(false, false);
                e38.e().k(286, new Object[0]);
                return;
            case 17:
                String o = xr1.o(i, "/");
                v7f.y(o, v7f.b.keySet());
                v7f.y(o, v7f.c.keySet());
                v7f.y(o, v7f.d.keySet());
                return;
            default:
                v7f.y(i + "/", v7f.b.keySet());
                for (r7f r7fVar : v7f.a.values()) {
                    if (r7fVar.b == i && r7fVar.x.isEmpty() && (b8fVar = r7fVar.v) != null) {
                        b8fVar.n();
                        b8fVar.f = null;
                        b8fVar.h = 0;
                        b8fVar.j = 0;
                        b8fVar.k = false;
                    }
                }
                return;
        }
    }
}

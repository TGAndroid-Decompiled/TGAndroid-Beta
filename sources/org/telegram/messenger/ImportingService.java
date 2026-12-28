package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements uv7 {
    public lw7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            yv7.f(i).a(this, yv7.x1);
            yv7.f(i).a(this, yv7.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (vfa.B(i).J.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == yv7.x1 || i == yv7.y1) && !a() && !a()) {
            stopSelf();
        }
    }

    @Override
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        new dx7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            yv7.f(i).n(this, yv7.x1);
            yv7.f(i).n(this, yv7.y1);
        }
        if (y21.a) {
            tg4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (vfa.B(i3).H.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (y21.a) {
            tg4.b("start import service");
        }
        if (this.a == null) {
            xx7.c();
            lw7 lw7Var = new lw7(a.b, null);
            this.a = lw7Var;
            lw7Var.F.icon = 17301640;
            lw7Var.F.when = System.currentTimeMillis();
            lw7 lw7Var2 = this.a;
            lw7Var2.y = xx7.n0;
            lw7Var2.e(ki6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (vfa.B(i4).H.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            lw7 lw7Var3 = this.a;
            if (z) {
                lw7Var3.k(ki6.M0(2131748909, null));
                this.a.d(ki6.M0(2131748909, null));
            } else {
                lw7Var3.k(ki6.M0(2131748908, null));
                this.a.d(ki6.M0(2131748908, null));
            }
        }
        lw7 lw7Var4 = this.a;
        lw7Var4.n = (byte) 100;
        lw7Var4.o = 0;
        lw7Var4.p = true;
        try {
            startForeground(5, lw7Var4.b());
        } catch (Throwable th) {
            tg4.g(th, true);
        }
        new dx7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        tg4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

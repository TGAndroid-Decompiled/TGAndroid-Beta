package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements ax7 {
    public rx7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            ex7.f(i).a(this, ex7.x1);
            ex7.f(i).a(this, ex7.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (oha.B(i).J.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == ex7.x1 || i == ex7.y1) && !a() && !a()) {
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
        new jy7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            ex7.f(i).n(this, ex7.x1);
            ex7.f(i).n(this, ex7.y1);
        }
        if (z21.a) {
            ug4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (oha.B(i3).H.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (z21.a) {
            ug4.b("start import service");
        }
        if (this.a == null) {
            dz7.c();
            rx7 rx7Var = new rx7(a.b, null);
            this.a = rx7Var;
            rx7Var.F.icon = 17301640;
            rx7Var.F.when = System.currentTimeMillis();
            rx7 rx7Var2 = this.a;
            rx7Var2.y = dz7.n0;
            rx7Var2.e(fj6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (oha.B(i4).H.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            rx7 rx7Var3 = this.a;
            if (z) {
                rx7Var3.k(fj6.M0(2131748909, null));
                this.a.d(fj6.M0(2131748909, null));
            } else {
                rx7Var3.k(fj6.M0(2131748908, null));
                this.a.d(fj6.M0(2131748908, null));
            }
        }
        rx7 rx7Var4 = this.a;
        rx7Var4.n = (byte) 100;
        rx7Var4.o = 0;
        rx7Var4.p = true;
        try {
            startForeground(5, rx7Var4.b());
        } catch (Throwable th) {
            ug4.g(th, true);
        }
        new jy7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ug4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

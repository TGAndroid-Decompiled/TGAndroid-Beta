package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements nt7 {
    public eu7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            rt7.f(i).a(this, rt7.x1);
            rt7.f(i).a(this, rt7.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (kea.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == rt7.x1 || i == rt7.y1) && !a() && !a()) {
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
        new wu7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            rt7.f(i).n(this, rt7.x1);
            rt7.f(i).n(this, rt7.y1);
        }
        if (e21.a) {
            ef4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (kea.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (e21.a) {
            ef4.b("start import service");
        }
        if (this.a == null) {
            qv7.c();
            eu7 eu7Var = new eu7(a.b, null);
            this.a = eu7Var;
            eu7Var.F.icon = 17301640;
            eu7Var.F.when = System.currentTimeMillis();
            eu7 eu7Var2 = this.a;
            eu7Var2.y = qv7.k0;
            eu7Var2.e(ag6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (kea.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            eu7 eu7Var3 = this.a;
            if (z) {
                eu7Var3.k(ag6.M0(2131749013, null));
                this.a.d(ag6.M0(2131749013, null));
            } else {
                eu7Var3.k(ag6.M0(2131749012, null));
                this.a.d(ag6.M0(2131749012, null));
            }
        }
        eu7 eu7Var4 = this.a;
        eu7Var4.n = (byte) 100;
        eu7Var4.o = 0;
        eu7Var4.p = true;
        try {
            startForeground(5, eu7Var4.b());
        } catch (Throwable th) {
            ef4.g(th, true);
        }
        new wu7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ef4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

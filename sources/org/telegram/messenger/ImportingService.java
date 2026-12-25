package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements r28 {
    public i38 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            v28.f(i).a(this, v28.x1);
            v28.f(i).a(this, v28.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (epa.B(i).J.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == v28.x1 || i == v28.y1) && !a() && !a()) {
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
        new a48(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            v28.f(i).n(this, v28.x1);
            v28.f(i).n(this, v28.y1);
        }
        if (e41.a) {
            rk4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (epa.B(i3).H.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (e41.a) {
            rk4.b("start import service");
        }
        if (this.a == null) {
            t48.c();
            i38 i38Var = new i38(a.b, null);
            this.a = i38Var;
            i38Var.F.icon = 17301640;
            i38Var.F.when = System.currentTimeMillis();
            i38 i38Var2 = this.a;
            i38Var2.y = t48.n0;
            i38Var2.e(uo6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (epa.B(i4).H.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            i38 i38Var3 = this.a;
            if (z) {
                i38Var3.k(uo6.M0(2131748909, null));
                this.a.d(uo6.M0(2131748909, null));
            } else {
                i38Var3.k(uo6.M0(2131748908, null));
                this.a.d(uo6.M0(2131748908, null));
            }
        }
        i38 i38Var4 = this.a;
        i38Var4.n = (byte) 100;
        i38Var4.o = 0;
        i38Var4.p = true;
        try {
            startForeground(5, i38Var4.b());
        } catch (Throwable th) {
            rk4.g(th, true);
        }
        new a48(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        rk4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

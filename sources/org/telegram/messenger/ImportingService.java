package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements ov7 {
    public fw7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            sv7.f(i).a(this, sv7.x1);
            sv7.f(i).a(this, sv7.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (rga.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == sv7.x1 || i == sv7.y1) && !a() && !a()) {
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
        new xw7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            sv7.f(i).n(this, sv7.x1);
            sv7.f(i).n(this, sv7.y1);
        }
        if (o21.a) {
            cg4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (rga.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (o21.a) {
            cg4.b("start import service");
        }
        if (this.a == null) {
            qx7.c();
            fw7 fw7Var = new fw7(a.b, null);
            this.a = fw7Var;
            fw7Var.F.icon = 17301640;
            fw7Var.F.when = System.currentTimeMillis();
            fw7 fw7Var2 = this.a;
            fw7Var2.y = qx7.k0;
            fw7Var2.e(ii6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (rga.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            fw7 fw7Var3 = this.a;
            if (z) {
                fw7Var3.k(ii6.M0(2131748988, null));
                this.a.d(ii6.M0(2131748988, null));
            } else {
                fw7Var3.k(ii6.M0(2131748987, null));
                this.a.d(ii6.M0(2131748987, null));
            }
        }
        fw7 fw7Var4 = this.a;
        fw7Var4.n = (byte) 100;
        fw7Var4.o = 0;
        fw7Var4.p = true;
        try {
            startForeground(5, fw7Var4.b());
        } catch (Throwable th) {
            cg4.g(th, true);
        }
        new xw7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        cg4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

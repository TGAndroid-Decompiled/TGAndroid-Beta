package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements nv7 {
    public ew7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            rv7.f(i).a(this, rv7.x1);
            rv7.f(i).a(this, rv7.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (qga.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == rv7.x1 || i == rv7.y1) && !a() && !a()) {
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
        new ww7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            rv7.f(i).n(this, rv7.x1);
            rv7.f(i).n(this, rv7.y1);
        }
        if (o21.a) {
            bg4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (qga.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (o21.a) {
            bg4.b("start import service");
        }
        if (this.a == null) {
            px7.c();
            ew7 ew7Var = new ew7(a.b, null);
            this.a = ew7Var;
            ew7Var.F.icon = 17301640;
            ew7Var.F.when = System.currentTimeMillis();
            ew7 ew7Var2 = this.a;
            ew7Var2.y = px7.k0;
            ew7Var2.e(hi6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (qga.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            ew7 ew7Var3 = this.a;
            if (z) {
                ew7Var3.k(hi6.M0(2131748988, null));
                this.a.d(hi6.M0(2131748988, null));
            } else {
                ew7Var3.k(hi6.M0(2131748987, null));
                this.a.d(hi6.M0(2131748987, null));
            }
        }
        ew7 ew7Var4 = this.a;
        ew7Var4.n = (byte) 100;
        ew7Var4.o = 0;
        ew7Var4.p = true;
        try {
            startForeground(5, ew7Var4.b());
        } catch (Throwable th) {
            bg4.g(th, true);
        }
        new ww7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        bg4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

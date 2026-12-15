package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements qv7 {
    public hw7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            uv7.f(i).a(this, uv7.x1);
            uv7.f(i).a(this, uv7.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (tga.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == uv7.x1 || i == uv7.y1) && !a() && !a()) {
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
        new zw7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            uv7.f(i).n(this, uv7.x1);
            uv7.f(i).n(this, uv7.y1);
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
                if (tga.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (o21.a) {
            cg4.b("start import service");
        }
        if (this.a == null) {
            sx7.c();
            hw7 hw7Var = new hw7(a.b, null);
            this.a = hw7Var;
            hw7Var.F.icon = 17301640;
            hw7Var.F.when = System.currentTimeMillis();
            hw7 hw7Var2 = this.a;
            hw7Var2.y = sx7.k0;
            hw7Var2.e(ki6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (tga.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            hw7 hw7Var3 = this.a;
            if (z) {
                hw7Var3.k(ki6.M0(2131748988, null));
                this.a.d(ki6.M0(2131748988, null));
            } else {
                hw7Var3.k(ki6.M0(2131748987, null));
                this.a.d(ki6.M0(2131748987, null));
            }
        }
        hw7 hw7Var4 = this.a;
        hw7Var4.n = (byte) 100;
        hw7Var4.o = 0;
        hw7Var4.p = true;
        try {
            startForeground(5, hw7Var4.b());
        } catch (Throwable th) {
            cg4.g(th, true);
        }
        new zw7(a.b).e(null, 5, this.a.b());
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

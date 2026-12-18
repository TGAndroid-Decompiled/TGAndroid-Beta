package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements r18 {
    public i28 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            v18.f(i).a(this, v18.x1);
            v18.f(i).a(this, v18.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (noa.B(i).J.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == v18.x1 || i == v18.y1) && !a() && !a()) {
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
        new a38(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            v18.f(i).n(this, v18.x1);
            v18.f(i).n(this, v18.y1);
        }
        if (g31.a) {
            pj4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (noa.B(i3).H.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (g31.a) {
            pj4.b("start import service");
        }
        if (this.a == null) {
            t38.c();
            i28 i28Var = new i28(a.b, null);
            this.a = i28Var;
            i28Var.F.icon = 17301640;
            i28Var.F.when = System.currentTimeMillis();
            i28 i28Var2 = this.a;
            i28Var2.y = t38.n0;
            i28Var2.e(on6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (noa.B(i4).H.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            i28 i28Var3 = this.a;
            if (z) {
                i28Var3.k(on6.M0(2131748952, null));
                this.a.d(on6.M0(2131748952, null));
            } else {
                i28Var3.k(on6.M0(2131748951, null));
                this.a.d(on6.M0(2131748951, null));
            }
        }
        i28 i28Var4 = this.a;
        i28Var4.n = (byte) 100;
        i28Var4.o = 0;
        i28Var4.p = true;
        try {
            startForeground(5, i28Var4.b());
        } catch (Throwable th) {
            pj4.g(th, true);
        }
        new a38(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        pj4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

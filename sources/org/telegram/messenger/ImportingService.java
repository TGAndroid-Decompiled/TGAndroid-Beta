package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements ss7 {
    public jt7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            ws7.f(i).a(this, ws7.x1);
            ws7.f(i).a(this, ws7.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (hba.B(i).J.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == ws7.x1 || i == ws7.y1) && !a() && !a()) {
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
        new bu7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            ws7.f(i).n(this, ws7.x1);
            ws7.f(i).n(this, ws7.y1);
        }
        if (n21.a) {
            qe4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (hba.B(i3).H.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (n21.a) {
            qe4.b("start import service");
        }
        if (this.a == null) {
            vu7.c();
            jt7 jt7Var = new jt7(a.b, null);
            this.a = jt7Var;
            jt7Var.F.icon = 17301640;
            jt7Var.F.when = System.currentTimeMillis();
            jt7 jt7Var2 = this.a;
            jt7Var2.y = vu7.n0;
            jt7Var2.e(rf6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (hba.B(i4).H.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            jt7 jt7Var3 = this.a;
            if (z) {
                jt7Var3.k(rf6.M0(2131748909, null));
                this.a.d(rf6.M0(2131748909, null));
            } else {
                jt7Var3.k(rf6.M0(2131748908, null));
                this.a.d(rf6.M0(2131748908, null));
            }
        }
        jt7 jt7Var4 = this.a;
        jt7Var4.n = (byte) 100;
        jt7Var4.o = 0;
        jt7Var4.p = true;
        try {
            startForeground(5, jt7Var4.b());
        } catch (Throwable th) {
            qe4.g(th, true);
        }
        new bu7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        qe4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

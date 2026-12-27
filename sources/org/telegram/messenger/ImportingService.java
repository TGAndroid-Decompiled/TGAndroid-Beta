package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements a38 {
    public r38 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            e38.f(i).a(this, e38.x1);
            e38.f(i).a(this, e38.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (wpa.B(i).J.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == e38.x1 || i == e38.y1) && !a() && !a()) {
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
        new j48(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            e38.f(i).n(this, e38.x1);
            e38.f(i).n(this, e38.y1);
        }
        if (a41.a) {
            mk4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (wpa.B(i3).H.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (a41.a) {
            mk4.b("start import service");
        }
        if (this.a == null) {
            c58.c();
            r38 r38Var = new r38(a.b, null);
            this.a = r38Var;
            r38Var.F.icon = 17301640;
            r38Var.F.when = System.currentTimeMillis();
            r38 r38Var2 = this.a;
            r38Var2.y = c58.n0;
            r38Var2.e(qo6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (wpa.B(i4).H.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            r38 r38Var3 = this.a;
            if (z) {
                r38Var3.k(qo6.M0(2131748909, null));
                this.a.d(qo6.M0(2131748909, null));
            } else {
                r38Var3.k(qo6.M0(2131748908, null));
                this.a.d(qo6.M0(2131748908, null));
            }
        }
        r38 r38Var4 = this.a;
        r38Var4.n = (byte) 100;
        r38Var4.o = 0;
        r38Var4.p = true;
        try {
            startForeground(5, r38Var4.b());
        } catch (Throwable th) {
            mk4.g(th, true);
        }
        new j48(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        mk4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

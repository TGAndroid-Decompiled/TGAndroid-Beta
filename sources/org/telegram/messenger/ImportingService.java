package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class ImportingService extends Service implements kv7 {
    public bw7 a;

    public ImportingService() {
        for (int i = 0; i < 4; i++) {
            ov7.f(i).a(this, ov7.x1);
            ov7.f(i).a(this, ov7.y1);
        }
    }

    public static boolean a() {
        for (int i = 0; i < 4; i++) {
            if (nga.B(i).G.size() != 0) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if ((i == ov7.x1 || i == ov7.y1) && !a() && !a()) {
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
        new tw7(a.b).b(5, null);
        for (int i = 0; i < 4; i++) {
            ov7.f(i).n(this, ov7.x1);
            ov7.f(i).n(this, ov7.y1);
        }
        if (o21.a) {
            zf4.b("destroy import service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean z;
        if (!a()) {
            for (int i3 = 0; i3 < 4; i3++) {
                if (nga.B(i3).E.m() == 0) {
                }
            }
            stopSelf();
            return 2;
        }
        if (o21.a) {
            zf4.b("start import service");
        }
        if (this.a == null) {
            mx7.c();
            bw7 bw7Var = new bw7(a.b, null);
            this.a = bw7Var;
            bw7Var.F.icon = 17301640;
            bw7Var.F.when = System.currentTimeMillis();
            bw7 bw7Var2 = this.a;
            bw7Var2.y = mx7.k0;
            bw7Var2.e(fi6.M0(2131689472, null));
            int i4 = 0;
            while (true) {
                if (i4 < 4) {
                    if (nga.B(i4).E.m() != 0) {
                        z = true;
                        break;
                    }
                    i4++;
                } else {
                    z = false;
                    break;
                }
            }
            bw7 bw7Var3 = this.a;
            if (z) {
                bw7Var3.k(fi6.M0(2131748988, null));
                this.a.d(fi6.M0(2131748988, null));
            } else {
                bw7Var3.k(fi6.M0(2131748987, null));
                this.a.d(fi6.M0(2131748987, null));
            }
        }
        bw7 bw7Var4 = this.a;
        bw7Var4.n = (byte) 100;
        bw7Var4.o = 0;
        bw7Var4.p = true;
        try {
            startForeground(5, bw7Var4.b());
        } catch (Throwable th) {
            zf4.g(th, true);
        }
        new tw7(a.b).e(null, 5, this.a.b());
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        zf4.b("ImportingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements tw7 {
    public static VideoEncodingService e;
    public kx7 a;
    public cw6 b;
    public int c;
    public String d;

    public final void a(cw6 cw6Var) {
        boolean z;
        cw6 cw6Var2 = this.b;
        if (cw6Var2 == cw6Var) {
            return;
        }
        int i = xw7.W1;
        int i2 = xw7.X1;
        int i3 = xw7.Y1;
        if (cw6Var2 != null) {
            xw7.f(this.c).n(this, i3);
            xw7.f(this.c).n(this, i2);
            xw7.f(this.c).n(this, i);
        }
        if (cw6Var != null) {
            fc7 fc7Var = cw6Var.a;
            if (fc7Var != null && fc7.D3(fc7Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = cw6Var.d;
            kx7 kx7Var = this.a;
            if (z2) {
                kx7Var.k(wi6.M0(2131751724, null));
                this.a.d(wi6.M0(2131751724, null));
            } else if (z) {
                kx7Var.k(wi6.M0(2131745163, null));
                this.a.d(wi6.M0(2131745163, null));
            } else {
                kx7Var.k(wi6.M0(2131745160, null));
                this.a.d(wi6.M0(2131745160, null));
            }
            kx7 kx7Var2 = this.a;
            kx7Var2.n = (byte) 100;
            kx7Var2.o = 0;
            kx7Var2.p = true;
        }
        this.b = cw6Var;
        int i4 = cw6Var.c;
        this.c = i4;
        this.d = cw6Var.a.k.attachPath;
        xw7.f(i4).a(this, i3);
        xw7.f(this.c).a(this, i2);
        xw7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.y().b0 == null) {
                return;
            }
            new cy7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == xw7.Y1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                kx7 kx7Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                kx7Var.n = (byte) 100;
                kx7Var.o = i3;
                kx7Var.p = z;
                b();
            }
        } else if (i == xw7.W1 || i == xw7.X1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                bm.g3(new gsc(this, (byte) 1));
            }
        }
    }

    @Override
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        e = null;
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        new cy7(a.b).b(4, null);
        xw7.f(this.c).n(this, xw7.Y1);
        xw7.f(this.c).n(this, xw7.X1);
        xw7.f(this.c).n(this, xw7.W1);
        this.b = null;
        if (l21.a) {
            zf4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        cw6 cw6Var;
        if (e != null || (cw6Var = MediaController.y().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            vy7.c();
            kx7 kx7Var = new kx7(a.b, vy7.k0);
            this.a = kx7Var;
            kx7Var.F.icon = 17301640;
            kx7Var.F.when = System.currentTimeMillis();
            kx7 kx7Var2 = this.a;
            kx7Var2.y = vy7.k0;
            kx7Var2.e(wi6.M0(2131689472, null));
        }
        a(cw6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            zf4.g(th, true);
        }
        bm.g3(new gsc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        zf4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

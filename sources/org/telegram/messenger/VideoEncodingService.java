package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements ax7 {
    public static VideoEncodingService e;
    public rx7 a;
    public gw6 b;
    public int c;
    public String d;

    public final void a(gw6 gw6Var) {
        boolean z;
        gw6 gw6Var2 = this.b;
        if (gw6Var2 == gw6Var) {
            return;
        }
        int i = ex7.W1;
        int i2 = ex7.X1;
        int i3 = ex7.Y1;
        if (gw6Var2 != null) {
            ex7.f(this.c).n(this, i3);
            ex7.f(this.c).n(this, i2);
            ex7.f(this.c).n(this, i);
        }
        if (gw6Var != null) {
            dc7 dc7Var = gw6Var.a;
            if (dc7Var != null && dc7.H3(dc7Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = gw6Var.d;
            rx7 rx7Var = this.a;
            if (z2) {
                rx7Var.k(fj6.M0(2131751691, null));
                this.a.d(fj6.M0(2131751691, null));
            } else if (z) {
                rx7Var.k(fj6.M0(2131745102, null));
                this.a.d(fj6.M0(2131745102, null));
            } else {
                rx7Var.k(fj6.M0(2131745099, null));
                this.a.d(fj6.M0(2131745099, null));
            }
            rx7 rx7Var2 = this.a;
            rx7Var2.n = (byte) 100;
            rx7Var2.o = 0;
            rx7Var2.p = true;
        }
        this.b = gw6Var;
        int i4 = gw6Var.c;
        this.c = i4;
        this.d = gw6Var.a.k.attachPath;
        ex7.f(i4).a(this, i3);
        ex7.f(this.c).a(this, i2);
        ex7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.x().e0 == null) {
                return;
            }
            new jy7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == ex7.Y1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                rx7 rx7Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                rx7Var.n = (byte) 100;
                rx7Var.o = i3;
                rx7Var.p = z;
                b();
            }
        } else if (i == ex7.W1 || i == ex7.X1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                nm.h3(new cef(this, (byte) 1));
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
        new jy7(a.b).b(4, null);
        ex7.f(this.c).n(this, ex7.Y1);
        ex7.f(this.c).n(this, ex7.X1);
        ex7.f(this.c).n(this, ex7.W1);
        this.b = null;
        if (z21.a) {
            ug4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        gw6 gw6Var;
        if (e != null || (gw6Var = MediaController.x().e0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            dz7.c();
            rx7 rx7Var = new rx7(a.b, dz7.n0);
            this.a = rx7Var;
            rx7Var.F.icon = 17301640;
            rx7Var.F.when = System.currentTimeMillis();
            rx7 rx7Var2 = this.a;
            rx7Var2.y = dz7.n0;
            rx7Var2.e(fj6.M0(2131689472, null));
        }
        a(gw6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            ug4.g(th, true);
        }
        nm.h3(new cef(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ug4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

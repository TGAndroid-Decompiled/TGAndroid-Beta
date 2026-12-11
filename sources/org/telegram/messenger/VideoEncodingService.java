package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements nu7 {
    public static VideoEncodingService e;
    public ev7 a;
    public au6 b;
    public int c;
    public String d;

    public final void a(au6 au6Var) {
        boolean z;
        au6 au6Var2 = this.b;
        if (au6Var2 == au6Var) {
            return;
        }
        int i = ru7.W1;
        int i2 = ru7.X1;
        int i3 = ru7.Y1;
        if (au6Var2 != null) {
            ru7.f(this.c).n(this, i3);
            ru7.f(this.c).n(this, i2);
            ru7.f(this.c).n(this, i);
        }
        if (au6Var != null) {
            ca7 ca7Var = au6Var.a;
            if (ca7Var != null && ca7.u3(ca7Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = au6Var.d;
            ev7 ev7Var = this.a;
            if (z2) {
                ev7Var.k(jh6.M0(2131751727, null));
                this.a.d(jh6.M0(2131751727, null));
            } else if (z) {
                ev7Var.k(jh6.M0(2131745229, null));
                this.a.d(jh6.M0(2131745229, null));
            } else {
                ev7Var.k(jh6.M0(2131745226, null));
                this.a.d(jh6.M0(2131745226, null));
            }
            ev7 ev7Var2 = this.a;
            ev7Var2.n = (byte) 100;
            ev7Var2.o = 0;
            ev7Var2.p = true;
        }
        this.b = au6Var;
        int i4 = au6Var.c;
        this.c = i4;
        this.d = au6Var.a.k.attachPath;
        ru7.f(i4).a(this, i3);
        ru7.f(this.c).a(this, i2);
        ru7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.y().b0 == null) {
                return;
            }
            new wv7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            lf4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == ru7.Y1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                ev7 ev7Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                ev7Var.n = (byte) 100;
                ev7Var.o = i3;
                ev7Var.p = z;
                b();
            }
        } else if (i == ru7.W1 || i == ru7.X1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                am.f3(new xmc(this, (byte) 1));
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
        new wv7(a.b).b(4, null);
        ru7.f(this.c).n(this, ru7.Y1);
        ru7.f(this.c).n(this, ru7.X1);
        ru7.f(this.c).n(this, ru7.W1);
        this.b = null;
        if (o21.a) {
            lf4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        au6 au6Var;
        if (e != null || (au6Var = MediaController.y().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            pw7.c();
            ev7 ev7Var = new ev7(a.b, pw7.k0);
            this.a = ev7Var;
            ev7Var.F.icon = 17301640;
            ev7Var.F.when = System.currentTimeMillis();
            ev7 ev7Var2 = this.a;
            ev7Var2.y = pw7.k0;
            ev7Var2.e(jh6.M0(2131689472, null));
        }
        a(au6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            lf4.g(th, true);
        }
        am.f3(new xmc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        lf4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements ut7 {
    public static VideoEncodingService e;
    public lu7 a;
    public ht6 b;
    public int c;
    public String d;

    public final void a(ht6 ht6Var) {
        boolean z;
        ht6 ht6Var2 = this.b;
        if (ht6Var2 == ht6Var) {
            return;
        }
        int i = yt7.W1;
        int i2 = yt7.X1;
        int i3 = yt7.Y1;
        if (ht6Var2 != null) {
            yt7.f(this.c).n(this, i3);
            yt7.f(this.c).n(this, i2);
            yt7.f(this.c).n(this, i);
        }
        if (ht6Var != null) {
            k97 k97Var = ht6Var.a;
            if (k97Var != null && k97.u3(k97Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = ht6Var.d;
            lu7 lu7Var = this.a;
            if (z2) {
                lu7Var.k(fg6.M0(2131751726, null));
                this.a.d(fg6.M0(2131751726, null));
            } else if (z) {
                lu7Var.k(fg6.M0(2131745252, null));
                this.a.d(fg6.M0(2131745252, null));
            } else {
                lu7Var.k(fg6.M0(2131745249, null));
                this.a.d(fg6.M0(2131745249, null));
            }
            lu7 lu7Var2 = this.a;
            lu7Var2.n = (byte) 100;
            lu7Var2.o = 0;
            lu7Var2.p = true;
        }
        this.b = ht6Var;
        int i4 = ht6Var.c;
        this.c = i4;
        this.d = ht6Var.a.k.attachPath;
        yt7.f(i4).a(this, i3);
        yt7.f(this.c).a(this, i2);
        yt7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.z().b0 == null) {
                return;
            }
            new dv7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            if4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == yt7.Y1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                lu7 lu7Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                lu7Var.n = (byte) 100;
                lu7Var.o = i3;
                lu7Var.p = z;
                b();
            }
        } else if (i == yt7.W1 || i == yt7.X1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                ul.e3(new mmc(this, (byte) 1));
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
        new dv7(a.b).b(4, null);
        yt7.f(this.c).n(this, yt7.Y1);
        yt7.f(this.c).n(this, yt7.X1);
        yt7.f(this.c).n(this, yt7.W1);
        this.b = null;
        if (j21.a) {
            if4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        ht6 ht6Var;
        if (e != null || (ht6Var = MediaController.z().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            xv7.c();
            lu7 lu7Var = new lu7(a.b, xv7.k0);
            this.a = lu7Var;
            lu7Var.F.icon = 17301640;
            lu7Var.F.when = System.currentTimeMillis();
            lu7 lu7Var2 = this.a;
            lu7Var2.y = xv7.k0;
            lu7Var2.e(fg6.M0(2131689472, null));
        }
        a(ht6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            if4.g(th, true);
        }
        ul.e3(new mmc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        if4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

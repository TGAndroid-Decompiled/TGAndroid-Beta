package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements zu7 {
    public static VideoEncodingService e;
    public qv7 a;
    public mu6 b;
    public int c;
    public String d;

    public final void a(mu6 mu6Var) {
        boolean z;
        mu6 mu6Var2 = this.b;
        if (mu6Var2 == mu6Var) {
            return;
        }
        int i = dv7.W1;
        int i2 = dv7.X1;
        int i3 = dv7.Y1;
        if (mu6Var2 != null) {
            dv7.f(this.c).n(this, i3);
            dv7.f(this.c).n(this, i2);
            dv7.f(this.c).n(this, i);
        }
        if (mu6Var != null) {
            pa7 pa7Var = mu6Var.a;
            if (pa7Var != null && pa7.u3(pa7Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = mu6Var.d;
            qv7 qv7Var = this.a;
            if (z2) {
                qv7Var.k(kh6.M0(2131751726, null));
                this.a.d(kh6.M0(2131751726, null));
            } else if (z) {
                qv7Var.k(kh6.M0(2131745243, null));
                this.a.d(kh6.M0(2131745243, null));
            } else {
                qv7Var.k(kh6.M0(2131745240, null));
                this.a.d(kh6.M0(2131745240, null));
            }
            qv7 qv7Var2 = this.a;
            qv7Var2.n = (byte) 100;
            qv7Var2.o = 0;
            qv7Var2.p = true;
        }
        this.b = mu6Var;
        int i4 = mu6Var.c;
        this.c = i4;
        this.d = mu6Var.a.k.attachPath;
        dv7.f(i4).a(this, i3);
        dv7.f(this.c).a(this, i2);
        dv7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.z().b0 == null) {
                return;
            }
            new iw7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == dv7.Y1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                qv7 qv7Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                qv7Var.n = (byte) 100;
                qv7Var.o = i3;
                qv7Var.p = z;
                b();
            }
        } else if (i == dv7.W1 || i == dv7.X1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                bm.f3(new hnc(this, (byte) 1));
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
        new iw7(a.b).b(4, null);
        dv7.f(this.c).n(this, dv7.Y1);
        dv7.f(this.c).n(this, dv7.X1);
        dv7.f(this.c).n(this, dv7.W1);
        this.b = null;
        if (o21.a) {
            mf4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        mu6 mu6Var;
        if (e != null || (mu6Var = MediaController.z().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            cx7.c();
            qv7 qv7Var = new qv7(a.b, cx7.k0);
            this.a = qv7Var;
            qv7Var.F.icon = 17301640;
            qv7Var.F.when = System.currentTimeMillis();
            qv7 qv7Var2 = this.a;
            qv7Var2.y = cx7.k0;
            qv7Var2.e(kh6.M0(2131689472, null));
        }
        a(mu6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            mf4.g(th, true);
        }
        bm.f3(new hnc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        mf4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

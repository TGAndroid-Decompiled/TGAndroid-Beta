package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements hq7 {
    public static VideoEncodingService e;
    public yq7 a;
    public zq6 b;
    public int c;
    public String d;

    public final void a(zq6 zq6Var) {
        boolean z;
        zq6 zq6Var2 = this.b;
        if (zq6Var2 == zq6Var) {
            return;
        }
        int i = lq7.U1;
        int i2 = lq7.V1;
        int i3 = lq7.W1;
        if (zq6Var2 != null) {
            lq7.f(this.c).n(this, i3);
            lq7.f(this.c).n(this, i2);
            lq7.f(this.c).n(this, i);
        }
        if (zq6Var != null) {
            a77 a77Var = zq6Var.a;
            if (a77Var != null && a77.t3(a77Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = zq6Var.d;
            yq7 yq7Var = this.a;
            if (z2) {
                yq7Var.k(xd6.M0(2131751725, null));
                this.a.d(xd6.M0(2131751725, null));
            } else if (z) {
                yq7Var.k(xd6.M0(2131745299, null));
                this.a.d(xd6.M0(2131745299, null));
            } else {
                yq7Var.k(xd6.M0(2131745296, null));
                this.a.d(xd6.M0(2131745296, null));
            }
            yq7 yq7Var2 = this.a;
            yq7Var2.n = (byte) 100;
            yq7Var2.o = 0;
            yq7Var2.p = true;
        }
        this.b = zq6Var;
        int i4 = zq6Var.c;
        this.c = i4;
        this.d = zq6Var.a.k.attachPath;
        lq7.f(i4).a(this, i3);
        lq7.f(this.c).a(this, i2);
        lq7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.z().b0 == null) {
                return;
            }
            new qr7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            ed4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == lq7.W1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                yq7 yq7Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                yq7Var.n = (byte) 100;
                yq7Var.o = i3;
                yq7Var.p = z;
                b();
            }
        } else if (i == lq7.U1 || i == lq7.V1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                hl.d3(new oic(this, (byte) 1));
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
        new qr7(a.b).b(4, null);
        lq7.f(this.c).n(this, lq7.W1);
        lq7.f(this.c).n(this, lq7.V1);
        lq7.f(this.c).n(this, lq7.U1);
        this.b = null;
        if (g11.a) {
            ed4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        zq6 zq6Var;
        if (e != null || (zq6Var = MediaController.z().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            ls7.c();
            yq7 yq7Var = new yq7(a.b, ls7.k0);
            this.a = yq7Var;
            yq7Var.F.icon = 17301640;
            yq7Var.F.when = System.currentTimeMillis();
            yq7 yq7Var2 = this.a;
            yq7Var2.y = ls7.k0;
            yq7Var2.e(xd6.M0(2131689472, null));
        }
        a(zq6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            ed4.g(th, true);
        }
        hl.d3(new oic(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ed4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

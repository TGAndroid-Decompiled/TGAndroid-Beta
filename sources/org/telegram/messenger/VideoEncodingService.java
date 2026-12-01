package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements gr7 {
    public static VideoEncodingService e;
    public xr7 a;
    public wr6 b;
    public int c;
    public String d;

    public final void a(wr6 wr6Var) {
        boolean z;
        wr6 wr6Var2 = this.b;
        if (wr6Var2 == wr6Var) {
            return;
        }
        int i = kr7.U1;
        int i2 = kr7.V1;
        int i3 = kr7.W1;
        if (wr6Var2 != null) {
            kr7.f(this.c).n(this, i3);
            kr7.f(this.c).n(this, i2);
            kr7.f(this.c).n(this, i);
        }
        if (wr6Var != null) {
            z77 z77Var = wr6Var.a;
            if (z77Var != null && z77.t3(z77Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = wr6Var.d;
            xr7 xr7Var = this.a;
            if (z2) {
                xr7Var.k(ue6.M0(2131751725, null));
                this.a.d(ue6.M0(2131751725, null));
            } else if (z) {
                xr7Var.k(ue6.M0(2131745299, null));
                this.a.d(ue6.M0(2131745299, null));
            } else {
                xr7Var.k(ue6.M0(2131745296, null));
                this.a.d(ue6.M0(2131745296, null));
            }
            xr7 xr7Var2 = this.a;
            xr7Var2.n = (byte) 100;
            xr7Var2.o = 0;
            xr7Var2.p = true;
        }
        this.b = wr6Var;
        int i4 = wr6Var.c;
        this.c = i4;
        this.d = wr6Var.a.k.attachPath;
        kr7.f(i4).a(this, i3);
        kr7.f(this.c).a(this, i2);
        kr7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.z().b0 == null) {
                return;
            }
            new ps7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == kr7.W1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                xr7 xr7Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                xr7Var.n = (byte) 100;
                xr7Var.o = i3;
                xr7Var.p = z;
                b();
            }
        } else if (i == kr7.U1 || i == kr7.V1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                gl.d3(new qjc(this, (byte) 1));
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
        new ps7(a.b).b(4, null);
        kr7.f(this.c).n(this, kr7.W1);
        kr7.f(this.c).n(this, kr7.V1);
        kr7.f(this.c).n(this, kr7.U1);
        this.b = null;
        if (r11.a) {
            zd4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        wr6 wr6Var;
        if (e != null || (wr6Var = MediaController.z().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            lt7.c();
            xr7 xr7Var = new xr7(a.b, lt7.k0);
            this.a = xr7Var;
            xr7Var.F.icon = 17301640;
            xr7Var.F.when = System.currentTimeMillis();
            xr7 xr7Var2 = this.a;
            xr7Var2.y = lt7.k0;
            xr7Var2.e(ue6.M0(2131689472, null));
        }
        a(wr6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            zd4.g(th, true);
        }
        gl.d3(new qjc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        zd4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

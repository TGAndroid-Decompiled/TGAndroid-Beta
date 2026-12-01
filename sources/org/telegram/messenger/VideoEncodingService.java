package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements jr7 {
    public static VideoEncodingService e;
    public as7 a;
    public xr6 b;
    public int c;
    public String d;

    public final void a(xr6 xr6Var) {
        boolean z;
        xr6 xr6Var2 = this.b;
        if (xr6Var2 == xr6Var) {
            return;
        }
        int i = nr7.U1;
        int i2 = nr7.V1;
        int i3 = nr7.W1;
        if (xr6Var2 != null) {
            nr7.f(this.c).n(this, i3);
            nr7.f(this.c).n(this, i2);
            nr7.f(this.c).n(this, i);
        }
        if (xr6Var != null) {
            a87 a87Var = xr6Var.a;
            if (a87Var != null && a87.t3(a87Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = xr6Var.d;
            as7 as7Var = this.a;
            if (z2) {
                as7Var.k(ve6.M0(2131751725, null));
                this.a.d(ve6.M0(2131751725, null));
            } else if (z) {
                as7Var.k(ve6.M0(2131745299, null));
                this.a.d(ve6.M0(2131745299, null));
            } else {
                as7Var.k(ve6.M0(2131745296, null));
                this.a.d(ve6.M0(2131745296, null));
            }
            as7 as7Var2 = this.a;
            as7Var2.n = (byte) 100;
            as7Var2.o = 0;
            as7Var2.p = true;
        }
        this.b = xr6Var;
        int i4 = xr6Var.c;
        this.c = i4;
        this.d = xr6Var.a.k.attachPath;
        nr7.f(i4).a(this, i3);
        nr7.f(this.c).a(this, i2);
        nr7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.z().b0 == null) {
                return;
            }
            new ss7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            ae4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == nr7.W1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                as7 as7Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                as7Var.n = (byte) 100;
                as7Var.o = i3;
                as7Var.p = z;
                b();
            }
        } else if (i == nr7.U1 || i == nr7.V1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                gl.d3(new tjc(this, (byte) 1));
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
        new ss7(a.b).b(4, null);
        nr7.f(this.c).n(this, nr7.W1);
        nr7.f(this.c).n(this, nr7.V1);
        nr7.f(this.c).n(this, nr7.U1);
        this.b = null;
        if (r11.a) {
            ae4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        xr6 xr6Var;
        if (e != null || (xr6Var = MediaController.z().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            ot7.c();
            as7 as7Var = new as7(a.b, ot7.k0);
            this.a = as7Var;
            as7Var.F.icon = 17301640;
            as7Var.F.when = System.currentTimeMillis();
            as7 as7Var2 = this.a;
            as7Var2.y = ot7.k0;
            as7Var2.e(ve6.M0(2131689472, null));
        }
        a(xr6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            ae4.g(th, true);
        }
        gl.d3(new tjc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ae4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

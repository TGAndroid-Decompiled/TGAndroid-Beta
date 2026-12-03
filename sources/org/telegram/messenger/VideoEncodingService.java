package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements zr7 {
    public static VideoEncodingService e;
    public qs7 a;
    public ps6 b;
    public int c;
    public String d;

    public final void a(ps6 ps6Var) {
        boolean z;
        ps6 ps6Var2 = this.b;
        if (ps6Var2 == ps6Var) {
            return;
        }
        int i = ds7.U1;
        int i2 = ds7.V1;
        int i3 = ds7.W1;
        if (ps6Var2 != null) {
            ds7.f(this.c).n(this, i3);
            ds7.f(this.c).n(this, i2);
            ds7.f(this.c).n(this, i);
        }
        if (ps6Var != null) {
            s87 s87Var = ps6Var.a;
            if (s87Var != null && s87.t3(s87Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = ps6Var.d;
            qs7 qs7Var = this.a;
            if (z2) {
                qs7Var.k(of6.M0(2131751725, null));
                this.a.d(of6.M0(2131751725, null));
            } else if (z) {
                qs7Var.k(of6.M0(2131745294, null));
                this.a.d(of6.M0(2131745294, null));
            } else {
                qs7Var.k(of6.M0(2131745291, null));
                this.a.d(of6.M0(2131745291, null));
            }
            qs7 qs7Var2 = this.a;
            qs7Var2.n = (byte) 100;
            qs7Var2.o = 0;
            qs7Var2.p = true;
        }
        this.b = ps6Var;
        int i4 = ps6Var.c;
        this.c = i4;
        this.d = ps6Var.a.k.attachPath;
        ds7.f(i4).a(this, i3);
        ds7.f(this.c).a(this, i2);
        ds7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.y().b0 == null) {
                return;
            }
            new it7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            ue4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == ds7.W1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                qs7 qs7Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                qs7Var.n = (byte) 100;
                qs7Var.o = i3;
                qs7Var.p = z;
                b();
            }
        } else if (i == ds7.U1 || i == ds7.V1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                ol.d3(new pkc(this, (byte) 1));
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
        new it7(a.b).b(4, null);
        ds7.f(this.c).n(this, ds7.W1);
        ds7.f(this.c).n(this, ds7.V1);
        ds7.f(this.c).n(this, ds7.U1);
        this.b = null;
        if (d21.a) {
            ue4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        ps6 ps6Var;
        if (e != null || (ps6Var = MediaController.y().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            eu7.c();
            qs7 qs7Var = new qs7(a.b, eu7.k0);
            this.a = qs7Var;
            qs7Var.F.icon = 17301640;
            qs7Var.F.when = System.currentTimeMillis();
            qs7 qs7Var2 = this.a;
            qs7Var2.y = eu7.k0;
            qs7Var2.e(of6.M0(2131689472, null));
        }
        a(ps6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            ue4.g(th, true);
        }
        ol.d3(new pkc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ue4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

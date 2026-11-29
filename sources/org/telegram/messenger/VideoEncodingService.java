package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements kp7 {
    public static VideoEncodingService e;
    public bq7 a;
    public qq6 b;
    public int c;
    public String d;

    public final void a(qq6 qq6Var) {
        boolean z;
        qq6 qq6Var2 = this.b;
        if (qq6Var2 == qq6Var) {
            return;
        }
        int i = op7.U1;
        int i2 = op7.V1;
        int i3 = op7.W1;
        if (qq6Var2 != null) {
            op7.f(this.c).n(this, i3);
            op7.f(this.c).n(this, i2);
            op7.f(this.c).n(this, i);
        }
        if (qq6Var != null) {
            s67 s67Var = qq6Var.a;
            if (s67Var != null && s67.t3(s67Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = qq6Var.d;
            bq7 bq7Var = this.a;
            if (z2) {
                bq7Var.k(nd6.M0(2131751701, null));
                this.a.d(nd6.M0(2131751701, null));
            } else if (z) {
                bq7Var.k(nd6.M0(2131745275, null));
                this.a.d(nd6.M0(2131745275, null));
            } else {
                bq7Var.k(nd6.M0(2131745272, null));
                this.a.d(nd6.M0(2131745272, null));
            }
            bq7 bq7Var2 = this.a;
            bq7Var2.n = (byte) 100;
            bq7Var2.o = 0;
            bq7Var2.p = true;
        }
        this.b = qq6Var;
        int i4 = qq6Var.c;
        this.c = i4;
        this.d = qq6Var.a.k.attachPath;
        op7.f(i4).a(this, i3);
        op7.f(this.c).a(this, i2);
        op7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.z().b0 == null) {
                return;
            }
            new tq7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            fd4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == op7.W1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                bq7 bq7Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                bq7Var.n = (byte) 100;
                bq7Var.o = i3;
                bq7Var.p = z;
                b();
            }
        } else if (i == op7.U1 || i == op7.V1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                hm.c3(new rhc(this, (byte) 1));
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
        new tq7(a.b).b(4, null);
        op7.f(this.c).n(this, op7.W1);
        op7.f(this.c).n(this, op7.V1);
        op7.f(this.c).n(this, op7.U1);
        this.b = null;
        if (f21.a) {
            fd4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        qq6 qq6Var;
        if (e != null || (qq6Var = MediaController.z().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            nr7.c();
            bq7 bq7Var = new bq7(a.b, nr7.k0);
            this.a = bq7Var;
            bq7Var.F.icon = 17301640;
            bq7Var.F.when = System.currentTimeMillis();
            bq7 bq7Var2 = this.a;
            bq7Var2.y = nr7.k0;
            bq7Var2.e(nd6.M0(2131689472, null));
        }
        a(qq6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            fd4.g(th, true);
        }
        hm.c3(new rhc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        fd4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

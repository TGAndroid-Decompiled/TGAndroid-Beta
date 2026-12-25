package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements r28 {
    public static VideoEncodingService e;
    public i38 a;
    public q17 b;
    public int c;
    public String d;

    public final void a(q17 q17Var) {
        boolean z;
        q17 q17Var2 = this.b;
        if (q17Var2 == q17Var) {
            return;
        }
        int i = v28.W1;
        int i2 = v28.X1;
        int i3 = v28.Y1;
        if (q17Var2 != null) {
            v28.f(this.c).n(this, i3);
            v28.f(this.c).n(this, i2);
            v28.f(this.c).n(this, i);
        }
        if (q17Var != null) {
            qh7 qh7Var = q17Var.a;
            if (qh7Var != null && qh7.F3(qh7Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = q17Var.d;
            i38 i38Var = this.a;
            if (z2) {
                i38Var.k(uo6.M0(2131751691, null));
                this.a.d(uo6.M0(2131751691, null));
            } else if (z) {
                i38Var.k(uo6.M0(2131745135, null));
                this.a.d(uo6.M0(2131745135, null));
            } else {
                i38Var.k(uo6.M0(2131745132, null));
                this.a.d(uo6.M0(2131745132, null));
            }
            i38 i38Var2 = this.a;
            i38Var2.n = (byte) 100;
            i38Var2.o = 0;
            i38Var2.p = true;
        }
        this.b = q17Var;
        int i4 = q17Var.c;
        this.c = i4;
        this.d = q17Var.a.k.attachPath;
        v28.f(i4).a(this, i3);
        v28.f(this.c).a(this, i2);
        v28.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.x().e0 == null) {
                return;
            }
            new a48(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == v28.Y1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                i38 i38Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                i38Var.n = (byte) 100;
                i38Var.o = i3;
                i38Var.p = z;
                b();
            }
        } else if (i == v28.W1 || i == v28.X1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                cn.g3(new fzc(this, (byte) 1));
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
        new a48(a.b).b(4, null);
        v28.f(this.c).n(this, v28.Y1);
        v28.f(this.c).n(this, v28.X1);
        v28.f(this.c).n(this, v28.W1);
        this.b = null;
        if (e41.a) {
            rk4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        q17 q17Var;
        if (e != null || (q17Var = MediaController.x().e0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            t48.c();
            i38 i38Var = new i38(a.b, t48.n0);
            this.a = i38Var;
            i38Var.F.icon = 17301640;
            i38Var.F.when = System.currentTimeMillis();
            i38 i38Var2 = this.a;
            i38Var2.y = t48.n0;
            i38Var2.e(uo6.M0(2131689472, null));
        }
        a(q17Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            rk4.g(th, true);
        }
        cn.g3(new fzc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        rk4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

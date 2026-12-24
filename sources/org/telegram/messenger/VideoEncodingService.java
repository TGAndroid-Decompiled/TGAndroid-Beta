package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements f38 {
    public static VideoEncodingService e;
    public w38 a;
    public f27 b;
    public int c;
    public String d;

    public final void a(f27 f27Var) {
        boolean z;
        f27 f27Var2 = this.b;
        if (f27Var2 == f27Var) {
            return;
        }
        int i = j38.W1;
        int i2 = j38.X1;
        int i3 = j38.Y1;
        if (f27Var2 != null) {
            j38.f(this.c).n(this, i3);
            j38.f(this.c).n(this, i2);
            j38.f(this.c).n(this, i);
        }
        if (f27Var != null) {
            fi7 fi7Var = f27Var.a;
            if (fi7Var != null && fi7.F3(fi7Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = f27Var.d;
            w38 w38Var = this.a;
            if (z2) {
                w38Var.k(xo6.M0(2131751691, null));
                this.a.d(xo6.M0(2131751691, null));
            } else if (z) {
                w38Var.k(xo6.M0(2131745132, null));
                this.a.d(xo6.M0(2131745132, null));
            } else {
                w38Var.k(xo6.M0(2131745129, null));
                this.a.d(xo6.M0(2131745129, null));
            }
            w38 w38Var2 = this.a;
            w38Var2.n = (byte) 100;
            w38Var2.o = 0;
            w38Var2.p = true;
        }
        this.b = f27Var;
        int i4 = f27Var.c;
        this.c = i4;
        this.d = f27Var.a.k.attachPath;
        j38.f(i4).a(this, i3);
        j38.f(this.c).a(this, i2);
        j38.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.x().e0 == null) {
                return;
            }
            new o48(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == j38.Y1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                w38 w38Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                w38Var.n = (byte) 100;
                w38Var.o = i3;
                w38Var.p = z;
                b();
            }
        } else if (i == j38.W1 || i == j38.X1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                cn.g3(new r0d(this, (byte) 1));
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
        new o48(a.b).b(4, null);
        j38.f(this.c).n(this, j38.Y1);
        j38.f(this.c).n(this, j38.X1);
        j38.f(this.c).n(this, j38.W1);
        this.b = null;
        if (g41.a) {
            tk4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        f27 f27Var;
        if (e != null || (f27Var = MediaController.x().e0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            h58.c();
            w38 w38Var = new w38(a.b, h58.n0);
            this.a = w38Var;
            w38Var.F.icon = 17301640;
            w38Var.F.when = System.currentTimeMillis();
            w38 w38Var2 = this.a;
            w38Var2.y = h58.n0;
            w38Var2.e(xo6.M0(2131689472, null));
        }
        a(f27Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            tk4.g(th, true);
        }
        cn.g3(new r0d(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        tk4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

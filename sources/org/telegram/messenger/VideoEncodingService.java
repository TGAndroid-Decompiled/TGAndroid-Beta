package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements a38 {
    public static VideoEncodingService e;
    public r38 a;
    public y17 b;
    public int c;
    public String d;

    public final void a(y17 y17Var) {
        boolean z;
        y17 y17Var2 = this.b;
        if (y17Var2 == y17Var) {
            return;
        }
        int i = e38.W1;
        int i2 = e38.X1;
        int i3 = e38.Y1;
        if (y17Var2 != null) {
            e38.f(this.c).n(this, i3);
            e38.f(this.c).n(this, i2);
            e38.f(this.c).n(this, i);
        }
        if (y17Var != null) {
            vh7 vh7Var = y17Var.a;
            if (vh7Var != null && vh7.F3(vh7Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = y17Var.d;
            r38 r38Var = this.a;
            if (z2) {
                r38Var.k(qo6.M0(2131751691, null));
                this.a.d(qo6.M0(2131751691, null));
            } else if (z) {
                r38Var.k(qo6.M0(2131745135, null));
                this.a.d(qo6.M0(2131745135, null));
            } else {
                r38Var.k(qo6.M0(2131745132, null));
                this.a.d(qo6.M0(2131745132, null));
            }
            r38 r38Var2 = this.a;
            r38Var2.n = (byte) 100;
            r38Var2.o = 0;
            r38Var2.p = true;
        }
        this.b = y17Var;
        int i4 = y17Var.c;
        this.c = i4;
        this.d = y17Var.a.k.attachPath;
        e38.f(i4).a(this, i3);
        e38.f(this.c).a(this, i2);
        e38.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.x().e0 == null) {
                return;
            }
            new j48(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == e38.Y1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                r38 r38Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                r38Var.n = (byte) 100;
                r38Var.o = i3;
                r38Var.p = z;
                b();
            }
        } else if (i == e38.W1 || i == e38.X1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                an.h3(new wje(this, (byte) 1));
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
        new j48(a.b).b(4, null);
        e38.f(this.c).n(this, e38.Y1);
        e38.f(this.c).n(this, e38.X1);
        e38.f(this.c).n(this, e38.W1);
        this.b = null;
        if (a41.a) {
            mk4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        y17 y17Var;
        if (e != null || (y17Var = MediaController.x().e0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            c58.c();
            r38 r38Var = new r38(a.b, c58.n0);
            this.a = r38Var;
            r38Var.F.icon = 17301640;
            r38Var.F.when = System.currentTimeMillis();
            r38 r38Var2 = this.a;
            r38Var2.y = c58.n0;
            r38Var2.e(qo6.M0(2131689472, null));
        }
        a(y17Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            mk4.g(th, true);
        }
        an.h3(new wje(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        mk4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

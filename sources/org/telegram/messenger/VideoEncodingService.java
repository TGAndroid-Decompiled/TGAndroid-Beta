package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements nv7 {
    public static VideoEncodingService e;
    public ew7 a;
    public yu6 b;
    public int c;
    public String d;

    public final void a(yu6 yu6Var) {
        boolean z;
        yu6 yu6Var2 = this.b;
        if (yu6Var2 == yu6Var) {
            return;
        }
        int i = rv7.W1;
        int i2 = rv7.X1;
        int i3 = rv7.Y1;
        if (yu6Var2 != null) {
            rv7.f(this.c).n(this, i3);
            rv7.f(this.c).n(this, i2);
            rv7.f(this.c).n(this, i);
        }
        if (yu6Var != null) {
            ab7 ab7Var = yu6Var.a;
            if (ab7Var != null && ab7.v3(ab7Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = yu6Var.d;
            ew7 ew7Var = this.a;
            if (z2) {
                ew7Var.k(hi6.M0(2131751727, null));
                this.a.d(hi6.M0(2131751727, null));
            } else if (z) {
                ew7Var.k(hi6.M0(2131745213, null));
                this.a.d(hi6.M0(2131745213, null));
            } else {
                ew7Var.k(hi6.M0(2131745210, null));
                this.a.d(hi6.M0(2131745210, null));
            }
            ew7 ew7Var2 = this.a;
            ew7Var2.n = (byte) 100;
            ew7Var2.o = 0;
            ew7Var2.p = true;
        }
        this.b = yu6Var;
        int i4 = yu6Var.c;
        this.c = i4;
        this.d = yu6Var.a.k.attachPath;
        rv7.f(i4).a(this, i3);
        rv7.f(this.c).a(this, i2);
        rv7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.y().b0 == null) {
                return;
            }
            new ww7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            bg4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == rv7.Y1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                ew7 ew7Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                ew7Var.n = (byte) 100;
                ew7Var.o = i3;
                ew7Var.p = z;
                b();
            }
        } else if (i == rv7.W1 || i == rv7.X1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                bm.f3(new yoc(this, (byte) 1));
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
        new ww7(a.b).b(4, null);
        rv7.f(this.c).n(this, rv7.Y1);
        rv7.f(this.c).n(this, rv7.X1);
        rv7.f(this.c).n(this, rv7.W1);
        this.b = null;
        if (o21.a) {
            bg4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        yu6 yu6Var;
        if (e != null || (yu6Var = MediaController.y().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            px7.c();
            ew7 ew7Var = new ew7(a.b, px7.k0);
            this.a = ew7Var;
            ew7Var.F.icon = 17301640;
            ew7Var.F.when = System.currentTimeMillis();
            ew7 ew7Var2 = this.a;
            ew7Var2.y = px7.k0;
            ew7Var2.e(hi6.M0(2131689472, null));
        }
        a(yu6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            bg4.g(th, true);
        }
        bm.f3(new yoc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        bg4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

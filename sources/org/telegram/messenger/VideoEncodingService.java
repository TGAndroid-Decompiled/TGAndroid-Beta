package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
public class VideoEncodingService extends Service implements qv7 {
    public static VideoEncodingService e;
    public hw7 a;
    public bv6 b;
    public int c;
    public String d;

    public final void a(bv6 bv6Var) {
        boolean z;
        bv6 bv6Var2 = this.b;
        if (bv6Var2 == bv6Var) {
            return;
        }
        int i = uv7.W1;
        int i2 = uv7.X1;
        int i3 = uv7.Y1;
        if (bv6Var2 != null) {
            uv7.f(this.c).n(this, i3);
            uv7.f(this.c).n(this, i2);
            uv7.f(this.c).n(this, i);
        }
        if (bv6Var != null) {
            db7 db7Var = bv6Var.a;
            if (db7Var != null && db7.v3(db7Var.k)) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = bv6Var.d;
            hw7 hw7Var = this.a;
            if (z2) {
                hw7Var.k(ki6.M0(2131751727, null));
                this.a.d(ki6.M0(2131751727, null));
            } else if (z) {
                hw7Var.k(ki6.M0(2131745213, null));
                this.a.d(ki6.M0(2131745213, null));
            } else {
                hw7Var.k(ki6.M0(2131745210, null));
                this.a.d(ki6.M0(2131745210, null));
            }
            hw7 hw7Var2 = this.a;
            hw7Var2.n = (byte) 100;
            hw7Var2.o = 0;
            hw7Var2.p = true;
        }
        this.b = bv6Var;
        int i4 = bv6Var.c;
        this.c = i4;
        this.d = bv6Var.a.k.attachPath;
        uv7.f(i4).a(this, i3);
        uv7.f(this.c).a(this, i2);
        uv7.f(this.c).a(this, i);
        if (e != null) {
            b();
        }
    }

    public final void b() {
        try {
            if (MediaController.y().b0 == null) {
                return;
            }
            new zw7(a.b).e(null, 4, this.a.b());
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        String str2;
        boolean z = true;
        if (i == uv7.Y1) {
            String str3 = (String) objArr[0];
            if (i2 == this.c && (str2 = this.d) != null && str2.equals(str3)) {
                float min = Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue()));
                Boolean bool = (Boolean) objArr[3];
                int i3 = (int) (min * 100.0f);
                hw7 hw7Var = this.a;
                if (i3 != 0) {
                    z = false;
                }
                hw7Var.n = (byte) 100;
                hw7Var.o = i3;
                hw7Var.p = z;
                b();
            }
        } else if (i == uv7.W1 || i == uv7.X1) {
            String str4 = (String) objArr[0];
            if (i2 == this.c && (str = this.d) != null && str.equals(str4)) {
                bm.f3(new cpc(this, (byte) 1));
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
        new zw7(a.b).b(4, null);
        uv7.f(this.c).n(this, uv7.Y1);
        uv7.f(this.c).n(this, uv7.X1);
        uv7.f(this.c).n(this, uv7.W1);
        this.b = null;
        if (o21.a) {
            cg4.b("VideoEncodingService: destroy video service");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        bv6 bv6Var;
        if (e != null || (bv6Var = MediaController.y().b0) == null) {
            return 2;
        }
        e = this;
        if (this.a == null) {
            sx7.c();
            hw7 hw7Var = new hw7(a.b, sx7.k0);
            this.a = hw7Var;
            hw7Var.F.icon = 17301640;
            hw7Var.F.when = System.currentTimeMillis();
            hw7 hw7Var2 = this.a;
            hw7Var2.y = sx7.k0;
            hw7Var2.e(ki6.M0(2131689472, null));
        }
        a(bv6Var);
        try {
            startForeground(4, this.a.b());
        } catch (Throwable th) {
            cg4.g(th, true);
        }
        bm.f3(new cpc(this, (byte) 0));
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        cg4.b("VideoEncodingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements qv7 {
    public hw7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        uv7.e().a(this, uv7.G5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == uv7.F5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                hw7 hw7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                hw7Var.n = (byte) 100;
                hw7Var.o = round;
                hw7Var.p = z;
                try {
                    new zw7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    cg4.g(th, true);
                }
            }
        } else if (i == uv7.G5 && (str = this.b) != null && str.equals((String) objArr[0])) {
            stopSelf();
        }
    }

    @Override
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        try {
            stopForeground(true);
        } catch (Exception unused) {
        }
        new zw7(a.b).b(33, null);
        uv7.e().n(this, uv7.G5);
        uv7.f(this.d).n(this, uv7.F5);
        if (o21.a) {
            cg4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = uv7.F5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", ilc.t0);
        this.d = intExtra;
        if (!ilc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                uv7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                uv7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (o21.a) {
            cg4.b("start upload story");
        }
        if (this.a == null) {
            sx7.c();
            hw7 hw7Var = new hw7(a.b, null);
            this.a = hw7Var;
            hw7Var.F.icon = 17301640;
            hw7Var.F.when = System.currentTimeMillis();
            hw7 hw7Var2 = this.a;
            hw7Var2.y = sx7.k0;
            hw7Var2.e(ki6.M0(2131689472, null));
            this.a.k(ki6.M0(2131744008, null));
            this.a.d(ki6.M0(2131744008, null));
        }
        this.c = 0.0f;
        hw7 hw7Var3 = this.a;
        hw7Var3.n = (byte) 100;
        hw7Var3.o = 0;
        hw7Var3.p = false;
        try {
            startForeground(33, hw7Var3.b());
        } catch (Throwable th) {
            cg4.g(th, true);
        }
        try {
            new zw7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            cg4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        cg4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

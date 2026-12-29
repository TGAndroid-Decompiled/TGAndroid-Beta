package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements ax7 {
    public rx7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        ex7.e().a(this, ex7.K5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == ex7.J5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                rx7 rx7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                rx7Var.n = (byte) 100;
                rx7Var.o = round;
                rx7Var.p = z;
                try {
                    new jy7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    ug4.g(th, true);
                }
            }
        } else if (i == ex7.K5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new jy7(a.b).b(33, null);
        ex7.e().n(this, ex7.K5);
        ex7.f(this.d).n(this, ex7.J5);
        if (z21.a) {
            ug4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = ex7.J5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", t9f.w0);
        this.d = intExtra;
        if (!t9f.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                ex7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                ex7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (z21.a) {
            ug4.b("start upload story");
        }
        if (this.a == null) {
            dz7.c();
            rx7 rx7Var = new rx7(a.b, null);
            this.a = rx7Var;
            rx7Var.F.icon = 17301640;
            rx7Var.F.when = System.currentTimeMillis();
            rx7 rx7Var2 = this.a;
            rx7Var2.y = dz7.n0;
            rx7Var2.e(fj6.M0(2131689472, null));
            this.a.k(fj6.M0(2131743867, null));
            this.a.d(fj6.M0(2131743867, null));
        }
        this.c = 0.0f;
        rx7 rx7Var3 = this.a;
        rx7Var3.n = (byte) 100;
        rx7Var3.o = 0;
        rx7Var3.p = false;
        try {
            startForeground(33, rx7Var3.b());
        } catch (Throwable th) {
            ug4.g(th, true);
        }
        try {
            new jy7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            ug4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ug4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

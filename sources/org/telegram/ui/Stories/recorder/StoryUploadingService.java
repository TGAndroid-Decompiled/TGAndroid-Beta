package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements r28 {
    public i38 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        v28.e().a(this, v28.K5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == v28.J5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                i38 i38Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                i38Var.n = (byte) 100;
                i38Var.o = round;
                i38Var.p = z;
                try {
                    new a48(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    rk4.g(th, true);
                }
            }
        } else if (i == v28.K5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new a48(a.b).b(33, null);
        v28.e().n(this, v28.K5);
        v28.f(this.d).n(this, v28.J5);
        if (e41.a) {
            rk4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = v28.J5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", yuc.w0);
        this.d = intExtra;
        if (!yuc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                v28.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                v28.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (e41.a) {
            rk4.b("start upload story");
        }
        if (this.a == null) {
            t48.c();
            i38 i38Var = new i38(a.b, null);
            this.a = i38Var;
            i38Var.F.icon = 17301640;
            i38Var.F.when = System.currentTimeMillis();
            i38 i38Var2 = this.a;
            i38Var2.y = t48.n0;
            i38Var2.e(uo6.M0(2131689472, null));
            this.a.k(uo6.M0(2131743901, null));
            this.a.d(uo6.M0(2131743901, null));
        }
        this.c = 0.0f;
        i38 i38Var3 = this.a;
        i38Var3.n = (byte) 100;
        i38Var3.o = 0;
        i38Var3.p = false;
        try {
            startForeground(33, i38Var3.b());
        } catch (Throwable th) {
            rk4.g(th, true);
        }
        try {
            new a48(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            rk4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        rk4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

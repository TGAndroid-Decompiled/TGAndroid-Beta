package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements kp7 {
    public bq7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        op7.e().a(this, op7.E5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == op7.D5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                bq7 bq7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                bq7Var.n = (byte) 100;
                bq7Var.o = round;
                bq7Var.p = z;
                try {
                    new tq7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    fd4.g(th, true);
                }
            }
        } else if (i == op7.E5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new tq7(a.b).b(33, null);
        op7.e().n(this, op7.E5);
        op7.f(this.d).n(this, op7.D5);
        if (f21.a) {
            fd4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = op7.D5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", aec.t0);
        this.d = intExtra;
        if (!aec.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                op7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                op7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (f21.a) {
            fd4.b("start upload story");
        }
        if (this.a == null) {
            nr7.c();
            bq7 bq7Var = new bq7(a.b, null);
            this.a = bq7Var;
            bq7Var.F.icon = 17301640;
            bq7Var.F.when = System.currentTimeMillis();
            bq7 bq7Var2 = this.a;
            bq7Var2.y = nr7.k0;
            bq7Var2.e(nd6.M0(2131689472, null));
            this.a.k(nd6.M0(2131744073, null));
            this.a.d(nd6.M0(2131744073, null));
        }
        this.c = 0.0f;
        bq7 bq7Var3 = this.a;
        bq7Var3.n = (byte) 100;
        bq7Var3.o = 0;
        bq7Var3.p = false;
        try {
            startForeground(33, bq7Var3.b());
        } catch (Throwable th) {
            fd4.g(th, true);
        }
        try {
            new tq7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            fd4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        fd4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

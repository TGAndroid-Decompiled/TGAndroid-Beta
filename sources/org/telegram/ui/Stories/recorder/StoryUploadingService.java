package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements uv7 {
    public lw7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        yv7.e().a(this, yv7.K5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == yv7.J5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                lw7 lw7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                lw7Var.n = (byte) 100;
                lw7Var.o = round;
                lw7Var.p = z;
                try {
                    new dx7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
            }
        } else if (i == yv7.K5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new dx7(a.b).b(33, null);
        yv7.e().n(this, yv7.K5);
        yv7.f(this.d).n(this, yv7.J5);
        if (y21.a) {
            tg4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = yv7.J5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", b6f.w0);
        this.d = intExtra;
        if (!b6f.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                yv7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                yv7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (y21.a) {
            tg4.b("start upload story");
        }
        if (this.a == null) {
            xx7.c();
            lw7 lw7Var = new lw7(a.b, null);
            this.a = lw7Var;
            lw7Var.F.icon = 17301640;
            lw7Var.F.when = System.currentTimeMillis();
            lw7 lw7Var2 = this.a;
            lw7Var2.y = xx7.n0;
            lw7Var2.e(ki6.M0(2131689472, null));
            this.a.k(ki6.M0(2131743901, null));
            this.a.d(ki6.M0(2131743901, null));
        }
        this.c = 0.0f;
        lw7 lw7Var3 = this.a;
        lw7Var3.n = (byte) 100;
        lw7Var3.o = 0;
        lw7Var3.p = false;
        try {
            startForeground(33, lw7Var3.b());
        } catch (Throwable th) {
            tg4.g(th, true);
        }
        try {
            new dx7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            tg4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        tg4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

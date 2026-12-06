package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements ut7 {
    public lu7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        yt7.e().a(this, yt7.G5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == yt7.F5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                lu7 lu7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                lu7Var.n = (byte) 100;
                lu7Var.o = round;
                lu7Var.p = z;
                try {
                    new dv7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    if4.g(th, true);
                }
            }
        } else if (i == yt7.G5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new dv7(a.b).b(33, null);
        yt7.e().n(this, yt7.G5);
        yt7.f(this.d).n(this, yt7.F5);
        if (j21.a) {
            if4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = yt7.F5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", uic.t0);
        this.d = intExtra;
        if (!uic.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                yt7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                yt7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (j21.a) {
            if4.b("start upload story");
        }
        if (this.a == null) {
            xv7.c();
            lu7 lu7Var = new lu7(a.b, null);
            this.a = lu7Var;
            lu7Var.F.icon = 17301640;
            lu7Var.F.when = System.currentTimeMillis();
            lu7 lu7Var2 = this.a;
            lu7Var2.y = xv7.k0;
            lu7Var2.e(fg6.M0(2131689472, null));
            this.a.k(fg6.M0(2131744047, null));
            this.a.d(fg6.M0(2131744047, null));
        }
        this.c = 0.0f;
        lu7 lu7Var3 = this.a;
        lu7Var3.n = (byte) 100;
        lu7Var3.o = 0;
        lu7Var3.p = false;
        try {
            startForeground(33, lu7Var3.b());
        } catch (Throwable th) {
            if4.g(th, true);
        }
        try {
            new dv7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            if4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        if4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

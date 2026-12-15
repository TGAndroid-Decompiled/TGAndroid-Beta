package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements kv7 {
    public bw7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        ov7.e().a(this, ov7.G5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == ov7.F5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                bw7 bw7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                bw7Var.n = (byte) 100;
                bw7Var.o = round;
                bw7Var.p = z;
                try {
                    new tw7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    zf4.g(th, true);
                }
            }
        } else if (i == ov7.G5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new tw7(a.b).b(33, null);
        ov7.e().n(this, ov7.G5);
        ov7.f(this.d).n(this, ov7.F5);
        if (o21.a) {
            zf4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = ov7.F5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", wkc.t0);
        this.d = intExtra;
        if (!wkc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                ov7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                ov7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (o21.a) {
            zf4.b("start upload story");
        }
        if (this.a == null) {
            mx7.c();
            bw7 bw7Var = new bw7(a.b, null);
            this.a = bw7Var;
            bw7Var.F.icon = 17301640;
            bw7Var.F.when = System.currentTimeMillis();
            bw7 bw7Var2 = this.a;
            bw7Var2.y = mx7.k0;
            bw7Var2.e(fi6.M0(2131689472, null));
            this.a.k(fi6.M0(2131744008, null));
            this.a.d(fi6.M0(2131744008, null));
        }
        this.c = 0.0f;
        bw7 bw7Var3 = this.a;
        bw7Var3.n = (byte) 100;
        bw7Var3.o = 0;
        bw7Var3.p = false;
        try {
            startForeground(33, bw7Var3.b());
        } catch (Throwable th) {
            zf4.g(th, true);
        }
        try {
            new tw7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            zf4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        zf4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements as7 {
    public rs7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        es7.e().a(this, es7.E5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == es7.D5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                rs7 rs7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                rs7Var.n = (byte) 100;
                rs7Var.o = round;
                rs7Var.p = z;
                try {
                    new jt7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    ve4.g(th, true);
                }
            }
        } else if (i == es7.E5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new jt7(a.b).b(33, null);
        es7.e().n(this, es7.E5);
        es7.f(this.d).n(this, es7.D5);
        if (e21.a) {
            ve4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = es7.D5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", ygc.t0);
        this.d = intExtra;
        if (!ygc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                es7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                es7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (e21.a) {
            ve4.b("start upload story");
        }
        if (this.a == null) {
            fu7.c();
            rs7 rs7Var = new rs7(a.b, null);
            this.a = rs7Var;
            rs7Var.F.icon = 17301640;
            rs7Var.F.when = System.currentTimeMillis();
            rs7 rs7Var2 = this.a;
            rs7Var2.y = fu7.k0;
            rs7Var2.e(qf6.M0(2131689472, null));
            this.a.k(qf6.M0(2131744088, null));
            this.a.d(qf6.M0(2131744088, null));
        }
        this.c = 0.0f;
        rs7 rs7Var3 = this.a;
        rs7Var3.n = (byte) 100;
        rs7Var3.o = 0;
        rs7Var3.p = false;
        try {
            startForeground(33, rs7Var3.b());
        } catch (Throwable th) {
            ve4.g(th, true);
        }
        try {
            new jt7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            ve4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ve4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

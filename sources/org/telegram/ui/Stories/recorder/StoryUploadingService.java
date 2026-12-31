package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements ss7 {
    public jt7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        ws7.e().a(this, ws7.K5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == ws7.J5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                jt7 jt7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                jt7Var.n = (byte) 100;
                jt7Var.o = round;
                jt7Var.p = z;
                try {
                    new bu7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    qe4.g(th, true);
                }
            }
        } else if (i == ws7.K5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new bu7(a.b).b(33, null);
        ws7.e().n(this, ws7.K5);
        ws7.f(this.d).n(this, ws7.J5);
        if (n21.a) {
            qe4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = ws7.J5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", zhf.w0);
        this.d = intExtra;
        if (!zhf.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                ws7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                ws7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (n21.a) {
            qe4.b("start upload story");
        }
        if (this.a == null) {
            vu7.c();
            jt7 jt7Var = new jt7(a.b, null);
            this.a = jt7Var;
            jt7Var.F.icon = 17301640;
            jt7Var.F.when = System.currentTimeMillis();
            jt7 jt7Var2 = this.a;
            jt7Var2.y = vu7.n0;
            jt7Var2.e(rf6.M0(2131689472, null));
            this.a.k(rf6.M0(2131743865, null));
            this.a.d(rf6.M0(2131743865, null));
        }
        this.c = 0.0f;
        jt7 jt7Var3 = this.a;
        jt7Var3.n = (byte) 100;
        jt7Var3.o = 0;
        jt7Var3.p = false;
        try {
            startForeground(33, jt7Var3.b());
        } catch (Throwable th) {
            qe4.g(th, true);
        }
        try {
            new bu7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            qe4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        qe4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

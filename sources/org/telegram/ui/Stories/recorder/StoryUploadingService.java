package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements jr7 {
    public as7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        nr7.e().a(this, nr7.E5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == nr7.D5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                as7 as7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                as7Var.n = (byte) 100;
                as7Var.o = round;
                as7Var.p = z;
                try {
                    new ss7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    ae4.g(th, true);
                }
            }
        } else if (i == nr7.E5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new ss7(a.b).b(33, null);
        nr7.e().n(this, nr7.E5);
        nr7.f(this.d).n(this, nr7.D5);
        if (r11.a) {
            ae4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = nr7.D5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", bgc.t0);
        this.d = intExtra;
        if (!bgc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                nr7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                nr7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (r11.a) {
            ae4.b("start upload story");
        }
        if (this.a == null) {
            ot7.c();
            as7 as7Var = new as7(a.b, null);
            this.a = as7Var;
            as7Var.F.icon = 17301640;
            as7Var.F.when = System.currentTimeMillis();
            as7 as7Var2 = this.a;
            as7Var2.y = ot7.k0;
            as7Var2.e(ve6.M0(2131689472, null));
            this.a.k(ve6.M0(2131744097, null));
            this.a.d(ve6.M0(2131744097, null));
        }
        this.c = 0.0f;
        as7 as7Var3 = this.a;
        as7Var3.n = (byte) 100;
        as7Var3.o = 0;
        as7Var3.p = false;
        try {
            startForeground(33, as7Var3.b());
        } catch (Throwable th) {
            ae4.g(th, true);
        }
        try {
            new ss7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            ae4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ae4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

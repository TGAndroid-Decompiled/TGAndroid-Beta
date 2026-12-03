package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements zr7 {
    public qs7 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        ds7.e().a(this, ds7.E5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == ds7.D5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                qs7 qs7Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                qs7Var.n = (byte) 100;
                qs7Var.o = round;
                qs7Var.p = z;
                try {
                    new it7(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    ue4.g(th, true);
                }
            }
        } else if (i == ds7.E5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new it7(a.b).b(33, null);
        ds7.e().n(this, ds7.E5);
        ds7.f(this.d).n(this, ds7.D5);
        if (d21.a) {
            ue4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = ds7.D5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", xgc.t0);
        this.d = intExtra;
        if (!xgc.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                ds7.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                ds7.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (d21.a) {
            ue4.b("start upload story");
        }
        if (this.a == null) {
            eu7.c();
            qs7 qs7Var = new qs7(a.b, null);
            this.a = qs7Var;
            qs7Var.F.icon = 17301640;
            qs7Var.F.when = System.currentTimeMillis();
            qs7 qs7Var2 = this.a;
            qs7Var2.y = eu7.k0;
            qs7Var2.e(of6.M0(2131689472, null));
            this.a.k(of6.M0(2131744091, null));
            this.a.d(of6.M0(2131744091, null));
        }
        this.c = 0.0f;
        qs7 qs7Var3 = this.a;
        qs7Var3.n = (byte) 100;
        qs7Var3.o = 0;
        qs7Var3.p = false;
        try {
            startForeground(33, qs7Var3.b());
        } catch (Throwable th) {
            ue4.g(th, true);
        }
        try {
            new it7(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            ue4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        ue4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

package org.telegram.ui.Stories.recorder;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import org.telegram.messenger.a;
public class StoryUploadingService extends Service implements a38 {
    public r38 a;
    public String b;
    public float c;
    public int d = -1;

    public StoryUploadingService() {
        e38.e().a(this, e38.K5);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        boolean z = false;
        if (i == e38.J5) {
            String str2 = this.b;
            if (str2 != null && str2.equals((String) objArr[0])) {
                float floatValue = ((Float) objArr[1]).floatValue();
                this.c = floatValue;
                r38 r38Var = this.a;
                int round = Math.round(floatValue * 100.0f);
                if (this.c <= 0.0f) {
                    z = true;
                }
                r38Var.n = (byte) 100;
                r38Var.o = round;
                r38Var.p = z;
                try {
                    new j48(a.b).e(null, 33, this.a.b());
                } catch (Throwable th) {
                    mk4.g(th, true);
                }
            }
        } else if (i == e38.K5 && (str = this.b) != null && str.equals((String) objArr[0])) {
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
        new j48(a.b).b(33, null);
        e38.e().n(this, e38.K5);
        e38.f(this.d).n(this, e38.J5);
        if (a41.a) {
            mk4.b("upload story destroy");
        }
    }

    @Override
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = e38.J5;
        this.b = intent.getStringExtra("path");
        int i4 = this.d;
        int intExtra = intent.getIntExtra("currentAccount", mfe.w0);
        this.d = intExtra;
        if (!mfe.q(intExtra)) {
            stopSelf();
            return 2;
        }
        if (i4 != this.d) {
            if (i4 != -1) {
                e38.f(i4).n(this, i3);
            }
            int i5 = this.d;
            if (i5 != -1) {
                e38.f(i5).a(this, i3);
            }
        }
        if (this.b == null) {
            stopSelf();
            return 2;
        }
        if (a41.a) {
            mk4.b("start upload story");
        }
        if (this.a == null) {
            c58.c();
            r38 r38Var = new r38(a.b, null);
            this.a = r38Var;
            r38Var.F.icon = 17301640;
            r38Var.F.when = System.currentTimeMillis();
            r38 r38Var2 = this.a;
            r38Var2.y = c58.n0;
            r38Var2.e(qo6.M0(2131689472, null));
            this.a.k(qo6.M0(2131743901, null));
            this.a.d(qo6.M0(2131743901, null));
        }
        this.c = 0.0f;
        r38 r38Var3 = this.a;
        r38Var3.n = (byte) 100;
        r38Var3.o = 0;
        r38Var3.p = false;
        try {
            startForeground(33, r38Var3.b());
        } catch (Throwable th) {
            mk4.g(th, true);
        }
        try {
            new j48(a.b).e(null, 33, this.a.b());
        } catch (Throwable th2) {
            mk4.g(th2, true);
        }
        return 2;
    }

    public final void onTimeout(int i, int i2) {
        mk4.b("StoryUploadingService timeout, type = " + i2);
        try {
            stopForeground(true);
        } catch (Throwable unused) {
        }
        stopSelf();
    }
}

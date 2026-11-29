package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class yo5 extends AsyncTask {
    public final ro5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final dp5 h;

    public yo5(dp5 dp5Var, ro5 ro5Var, String str) {
        this.h = dp5Var;
        this.e = true;
        this.a = ro5Var;
        this.c = 0L;
        this.f = str;
    }

    public final void a(long j, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (j != j2) {
            long j3 = this.d;
            if (j3 != 0 && j3 >= elapsedRealtime - 100) {
                return;
            }
        }
        this.d = elapsedRealtime;
        Utilities.d.c(new xo5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yo5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.d(new vo5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.c(new vo5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            dp5 dp5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = dp5.I;
            dp5Var.s.c(new go5(dp5Var, str, (byte) 0));
        } else {
            dp5 dp5Var2 = this.h;
            ro5 ro5Var = this.a;
            String str2 = ro5Var.e;
            File file = ro5Var.p;
            ThreadLocal threadLocal2 = dp5.I;
            dp5Var2.s.c(new gw2(dp5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.c(new wo5(this, bool, (byte) 0));
        this.h.s.d(new vo5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public yo5(dp5 dp5Var, ro5 ro5Var, long j) {
        this.h = dp5Var;
        this.e = true;
        this.a = ro5Var;
        this.c = j;
    }
}

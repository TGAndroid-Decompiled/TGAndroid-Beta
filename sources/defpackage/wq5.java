package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class wq5 extends AsyncTask {
    public final pq5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final br5 h;

    public wq5(br5 br5Var, pq5 pq5Var, String str) {
        this.h = br5Var;
        this.e = true;
        this.a = pq5Var;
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
        Utilities.d.c(new vq5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wq5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.d(new tq5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.c(new tq5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            br5 br5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = br5.I;
            br5Var.s.c(new fq5(br5Var, str, (byte) 0));
        } else {
            br5 br5Var2 = this.h;
            pq5 pq5Var = this.a;
            String str2 = pq5Var.e;
            File file = pq5Var.p;
            ThreadLocal threadLocal2 = br5.I;
            br5Var2.s.c(new xw2(br5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.c(new uq5(this, bool, (byte) 0));
        this.h.s.d(new tq5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public wq5(br5 br5Var, pq5 pq5Var, long j) {
        this.h = br5Var;
        this.e = true;
        this.a = pq5Var;
        this.c = j;
    }
}

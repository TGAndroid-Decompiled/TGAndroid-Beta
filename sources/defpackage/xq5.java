package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class xq5 extends AsyncTask {
    public final qq5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final cr5 h;

    public xq5(cr5 cr5Var, qq5 qq5Var, String str) {
        this.h = cr5Var;
        this.e = true;
        this.a = qq5Var;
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
        Utilities.d.c(new wq5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.d(new uq5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.c(new uq5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            cr5 cr5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = cr5.I;
            cr5Var.s.c(new gq5(cr5Var, str, (byte) 0));
        } else {
            cr5 cr5Var2 = this.h;
            qq5 qq5Var = this.a;
            String str2 = qq5Var.e;
            File file = qq5Var.p;
            ThreadLocal threadLocal2 = cr5.I;
            cr5Var2.s.c(new xw2(cr5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.c(new vq5(this, bool, (byte) 0));
        this.h.s.d(new uq5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public xq5(cr5 cr5Var, qq5 qq5Var, long j) {
        this.h = cr5Var;
        this.e = true;
        this.a = qq5Var;
        this.c = j;
    }
}

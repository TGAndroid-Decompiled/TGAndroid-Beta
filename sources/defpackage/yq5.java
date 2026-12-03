package defpackage;

import android.os.AsyncTask;
import android.os.SystemClock;
import java.io.File;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import org.telegram.messenger.Utilities;
public final class yq5 extends AsyncTask {
    public final rq5 a;
    public RandomAccessFile b;
    public long c;
    public long d;
    public boolean e;
    public final String f;
    public HttpURLConnection g;
    public final dr5 h;

    public yq5(dr5 dr5Var, rq5 rq5Var, String str) {
        this.h = dr5Var;
        this.e = true;
        this.a = rq5Var;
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
        Utilities.d.b(new xq5(this, j, j2, (byte) 0));
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.h.s.c(new vq5(this, (byte) 0), this.a.a ? 1L : 0L);
        Utilities.d.b(new vq5(this, (byte) 1));
    }

    @Override
    public final void onPostExecute(Object obj) {
        Boolean bool = (Boolean) obj;
        if (!bool.booleanValue() && this.e) {
            dr5 dr5Var = this.h;
            String str = this.a.e;
            ThreadLocal threadLocal = dr5.I;
            dr5Var.s.b(new hq5(dr5Var, str, (byte) 0));
        } else {
            dr5 dr5Var2 = this.h;
            rq5 rq5Var = this.a;
            String str2 = rq5Var.e;
            File file = rq5Var.p;
            ThreadLocal threadLocal2 = dr5.I;
            dr5Var2.s.b(new yw2(dr5Var2, str2, 0, file, (byte) 1));
        }
        Utilities.d.b(new wq5(this, bool, (byte) 0));
        this.h.s.c(new vq5(this, (byte) 2), this.a.a ? 1L : 0L);
    }

    public yq5(dr5 dr5Var, rq5 rq5Var, long j) {
        this.h = dr5Var;
        this.e = true;
        this.a = rq5Var;
        this.c = j;
    }
}

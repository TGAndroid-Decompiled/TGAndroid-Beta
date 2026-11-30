package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class yo5 extends AsyncTask {
    public final zo5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final lp5 e;

    public yo5(lp5 lp5Var, zo5 zo5Var) {
        this.e = lp5Var;
        this.a = zo5Var;
        this.d = Uri.parse(zo5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yo5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.c(new xo5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        lp5 lp5Var = this.e;
        gp3 gp3Var = lp5Var.s;
        if (str != null) {
            gp3Var.c(new qi5(this, str, (byte) 7));
        } else if (this.b) {
            gp3Var.c(new po5(lp5Var, this.a.e, (byte) 1));
        }
        gp3Var.c(new xo5(this, (byte) 1));
    }
}

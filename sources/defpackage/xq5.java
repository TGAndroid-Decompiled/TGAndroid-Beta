package defpackage;

import android.net.Uri;
import android.os.AsyncTask;
import java.net.HttpURLConnection;
public final class xq5 extends AsyncTask {
    public final yq5 a;
    public boolean b = true;
    public HttpURLConnection c;
    public final boolean d;
    public final kr5 e;

    public xq5(kr5 kr5Var, yq5 yq5Var) {
        this.e = kr5Var;
        this.a = yq5Var;
        this.d = Uri.parse(yq5Var.i.g).getQueryParameter("s") != null;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq5.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onCancelled() {
        this.e.s.b(new wq5(this, (byte) 0));
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        kr5 kr5Var = this.e;
        vq3 vq3Var = kr5Var.s;
        if (str != null) {
            vq3Var.b(new oh5(this, str, (byte) 8));
        } else if (this.b) {
            vq3Var.b(new oq5(kr5Var, this.a.e, (byte) 1));
        }
        vq3Var.b(new wq5(this, (byte) 1));
    }
}

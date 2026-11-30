package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.p;
public final class x58 extends AsyncTask {
    public final bd1 a;
    public final p b;

    public x58(p pVar, bd1 bd1Var) {
        this.b = pVar;
        this.a = bd1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x58.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        p pVar = this.b;
        if (pVar.R0) {
            return;
        }
        if (str == null) {
            jj.t0(xd6.M0(2131747123, null), pVar);
        } else {
            pVar.x0 = str;
            pVar.h0();
        }
        pVar.M0(true, false);
        pVar.I0(false);
    }
}

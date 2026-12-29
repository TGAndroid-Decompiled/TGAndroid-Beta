package defpackage;

import android.os.AsyncTask;
import org.telegram.ui.m;
public final class zc8 extends AsyncTask {
    public final qe1 a;
    public final m b;

    public zc8(m mVar, qe1 qe1Var) {
        this.b = mVar;
        this.a = qe1Var;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc8.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String str = (String) obj;
        m mVar = this.b;
        if (mVar.U0) {
            return;
        }
        if (str == null) {
            qk.t0(fj6.M0(2131746936, null), mVar);
        } else {
            mVar.A0 = str;
            mVar.q0();
        }
        mVar.V0(true, false);
        mVar.R0(false);
    }
}

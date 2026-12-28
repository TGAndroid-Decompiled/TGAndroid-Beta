package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class zvf extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final awf e;

    public zvf(awf awfVar, String str) {
        this.e = awfVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zvf.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        awf awfVar = this.e;
        if (str != null) {
            if (y21.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                g59.r(strArr[0], sb);
            }
            awfVar.x = true;
            awfVar.y = strArr[0];
            String str2 = strArr[1];
            awfVar.H = str2;
            if (str2.equals("hls")) {
                awfVar.L = true;
            }
            if (awfVar.s) {
                awfVar.i();
            }
            awfVar.j(false, true);
            awfVar.j0.d(true, true);
        } else if (!isCancelled()) {
            awfVar.h();
        }
    }
}

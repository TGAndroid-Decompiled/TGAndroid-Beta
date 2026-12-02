package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class y4d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final z4d e;

    public y4d(z4d z4dVar, String str) {
        this.e = z4dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        z4d z4dVar = this.e;
        if (str != null) {
            if (d21.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                dn9.s(strArr[0], sb);
            }
            z4dVar.x = true;
            z4dVar.y = strArr[0];
            String str2 = strArr[1];
            z4dVar.E = str2;
            if (str2.equals("hls")) {
                z4dVar.I = true;
            }
            if (z4dVar.s) {
                z4dVar.i();
            }
            z4dVar.j(false, true);
            z4dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            z4dVar.h();
        }
    }
}

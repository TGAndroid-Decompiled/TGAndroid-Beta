package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class x4d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final y4d e;

    public x4d(y4d y4dVar, String str) {
        this.e = y4dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x4d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        y4d y4dVar = this.e;
        if (str != null) {
            if (d21.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                cn9.s(strArr[0], sb);
            }
            y4dVar.x = true;
            y4dVar.y = strArr[0];
            String str2 = strArr[1];
            y4dVar.E = str2;
            if (str2.equals("hls")) {
                y4dVar.I = true;
            }
            if (y4dVar.s) {
                y4dVar.i();
            }
            y4dVar.j(false, true);
            y4dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            y4dVar.h();
        }
    }
}

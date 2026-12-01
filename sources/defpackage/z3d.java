package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class z3d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final a4d e;

    public z3d(a4d a4dVar, String str) {
        this.e = a4dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z3d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        a4d a4dVar = this.e;
        if (str != null) {
            if (r11.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                nm9.r(strArr[0], sb);
            }
            a4dVar.x = true;
            a4dVar.y = strArr[0];
            String str2 = strArr[1];
            a4dVar.E = str2;
            if (str2.equals("hls")) {
                a4dVar.I = true;
            }
            if (a4dVar.s) {
                a4dVar.i();
            }
            a4dVar.j(false, true);
            a4dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            a4dVar.h();
        }
    }
}

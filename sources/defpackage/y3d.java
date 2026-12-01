package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class y3d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final z3d e;

    public y3d(z3d z3dVar, String str) {
        this.e = z3dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y3d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        z3d z3dVar = this.e;
        if (str != null) {
            if (r11.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                mm9.r(strArr[0], sb);
            }
            z3dVar.x = true;
            z3dVar.y = strArr[0];
            String str2 = strArr[1];
            z3dVar.E = str2;
            if (str2.equals("hls")) {
                z3dVar.I = true;
            }
            if (z3dVar.s) {
                z3dVar.i();
            }
            z3dVar.j(false, true);
            z3dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            z3dVar.h();
        }
    }
}

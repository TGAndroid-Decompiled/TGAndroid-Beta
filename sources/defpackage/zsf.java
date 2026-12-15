package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class zsf {
    public static final qod b = qod.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public zsf(Context context, wsa wsaVar) {
        context.getPackageName();
        tp2.a(context);
        synchronized (wtf.class) {
            if (wtf.b == null) {
                wtf.b = new wtf((byte) 0);
            }
        }
        this.a = "common";
        yi9.O();
        yi9.T(new jn7(this, (byte) 8));
        yi9.O();
        Objects.requireNonNull(wsaVar);
        yi9.T(new adf(wsaVar, (byte) 3));
        qod qodVar = b;
        if (qodVar.containsKey("common")) {
            wv3.d(context, (String) qodVar.get("common"), false);
        }
    }
}

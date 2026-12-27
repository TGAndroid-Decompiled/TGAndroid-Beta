package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class zoh {
    public static final wkf b = wkf.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public zoh(Context context, x1b x1bVar) {
        context.getPackageName();
        sr2.a(context);
        synchronized (wph.class) {
            if (wph.b == null) {
                wph.b = new wph((byte) 0);
            }
        }
        this.a = "common";
        xv6.G();
        xv6.K(new ku7(this, (byte) 8));
        xv6.G();
        Objects.requireNonNull(x1bVar);
        xv6.K(new b9h(x1bVar, (byte) 3));
        wkf wkfVar = b;
        if (wkfVar.containsKey("common")) {
            lz3.d(context, (String) wkfVar.get("common"), false);
        }
    }
}

package defpackage;

import android.content.Context;
import j$.util.Objects;
public final class xsf {
    public static final ood b = ood.c(1, new Object[]{"optional-module-barcode", "com.google.android.gms.vision.barcode"}, null);
    public final String a;

    public xsf(Context context, vsa vsaVar) {
        context.getPackageName();
        tp2.a(context);
        synchronized (utf.class) {
            if (utf.b == null) {
                utf.b = new utf((byte) 0);
            }
        }
        this.a = "common";
        xi9.O();
        xi9.T(new in7(this, (byte) 8));
        xi9.O();
        Objects.requireNonNull(vsaVar);
        xi9.T(new ycf(vsaVar, (byte) 3));
        ood oodVar = b;
        if (oodVar.containsKey("common")) {
            vv3.d(context, (String) oodVar.get("common"), false);
        }
    }
}

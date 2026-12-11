package defpackage;

import android.net.Uri;
import java.net.URL;
public final class wh9 {
    public final qs a;
    public final qz2 b;

    public wh9(qs qsVar, qz2 qz2Var) {
        qsVar.getClass();
        qz2Var.getClass();
        this.a = qsVar;
        this.b = qz2Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        qs qsVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(qsVar.a).appendPath("settings");
        rk rkVar = qsVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", rkVar.c).appendQueryParameter("display_version", rkVar.b).build().toString());
    }
}

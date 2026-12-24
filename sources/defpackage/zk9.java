package defpackage;

import android.net.Uri;
import java.net.URL;
public final class zk9 {
    public final rs a;
    public final a03 b;

    public zk9(rs rsVar, a03 a03Var) {
        rsVar.getClass();
        a03Var.getClass();
        this.a = rsVar;
        this.b = a03Var;
    }

    public final URL a() {
        Uri.Builder appendPath = new Uri.Builder().scheme("https").authority("firebase-settings.crashlytics.com").appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        rs rsVar = this.a;
        Uri.Builder appendPath2 = appendPath.appendPath(rsVar.a).appendPath("settings");
        sk skVar = rsVar.b;
        return new URL(appendPath2.appendQueryParameter("build_version", skVar.c).appendQueryParameter("display_version", skVar.b).build().toString());
    }
}

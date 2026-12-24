package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class yp6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new xp6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        zp6 zp6Var = (zp6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (zp6Var == null) {
            str = null;
        } else {
            str = zp6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        zp6 zp6Var2 = (zp6) hashMap.get("content-transfer-encoding");
        if (zp6Var2 != null) {
            str2 = zp6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new aq6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

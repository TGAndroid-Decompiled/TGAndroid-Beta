package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class xv6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new wv6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        yv6 yv6Var = (yv6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (yv6Var == null) {
            str = null;
        } else {
            str = yv6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        yv6 yv6Var2 = (yv6) hashMap.get("content-transfer-encoding");
        if (yv6Var2 != null) {
            str2 = yv6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new zv6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

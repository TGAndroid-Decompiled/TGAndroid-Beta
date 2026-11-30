package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class wk6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new vk6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        xk6 xk6Var = (xk6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (xk6Var == null) {
            str = null;
        } else {
            str = xk6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        xk6 xk6Var2 = (xk6) hashMap.get("content-transfer-encoding");
        if (xk6Var2 != null) {
            str2 = xk6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new yk6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

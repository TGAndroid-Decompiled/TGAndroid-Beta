package defpackage;

import android.util.Base64InputStream;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FilterInputStream;
import java.util.HashMap;
public final class zm6 {
    public final HashMap a = new HashMap();
    public File b;
    public long c;
    public long d;

    public final FilterInputStream a() {
        String str;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new ym6(this.c, this.d, this.b));
        HashMap hashMap = this.a;
        an6 an6Var = (an6) hashMap.get("content-transfer-encoding");
        String str2 = null;
        if (an6Var == null) {
            str = null;
        } else {
            str = an6Var.a;
        }
        if ("base64".equals(str)) {
            return new Base64InputStream(bufferedInputStream, 0);
        }
        an6 an6Var2 = (an6) hashMap.get("content-transfer-encoding");
        if (an6Var2 != null) {
            str2 = an6Var2.a;
        }
        if ("quoted-printable".equalsIgnoreCase(str2)) {
            return new bn6(bufferedInputStream, (byte) 0);
        }
        return bufferedInputStream;
    }
}

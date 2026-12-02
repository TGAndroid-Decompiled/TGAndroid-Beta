package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import org.telegram.tgnet.TLRPC;
public final class wu7 {
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public TLRPC.Document e;
    public String f;
    public String g;

    public final Uri a(int i) {
        if (!TextUtils.isEmpty(this.g)) {
            return Uri.fromFile(new File(this.g));
        }
        TLRPC.Document document = this.e;
        if (document != null) {
            String str = document.file_name_fixed;
            String B = qe4.B(document);
            if (B != null) {
                String lowerCase = B.toLowerCase();
                if (!str.endsWith(lowerCase)) {
                    str = jg4.y(str, ".", lowerCase);
                }
                File file = new File(ol.E0(), str);
                if (!file.exists()) {
                    try {
                        qe4.H(i);
                        ol.E(qe4.J(this.e), file);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                return Uri.fromFile(file);
            }
            return null;
        }
        return null;
    }
}

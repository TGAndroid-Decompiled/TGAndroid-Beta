package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import org.telegram.tgnet.TLRPC;
public final class y58 {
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
            String C = ok4.C(document);
            if (C != null) {
                String lowerCase = C.toLowerCase();
                if (!str.endsWith(lowerCase)) {
                    str = yz6.m(str, ".", lowerCase);
                }
                File file = new File(cn.F0(), str);
                if (!file.exists()) {
                    try {
                        ok4.I(i);
                        cn.E(ok4.L(this.e), file);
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

package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class zg4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final db7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public zg4(int i, db7 db7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = db7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? xf4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z;
        boolean z2 = false;
        String str = this.c;
        if (str != null) {
            z = ds1.u(str);
        } else {
            z = false;
        }
        int i = this.a;
        if (!z) {
            xf4.H(i);
            z = xf4.K(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && xf4.H(i).U(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}

package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class wg4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final fc7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public wg4(int i, fc7 fc7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = fc7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? uf4.t(null, document) : str;
        a();
    }

    public final void a() {
        boolean z;
        boolean z2 = false;
        String str = this.c;
        if (str != null) {
            z = xr1.u(str);
        } else {
            z = false;
        }
        int i = this.a;
        if (!z) {
            uf4.I(i);
            z = uf4.L(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && uf4.I(i).V(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}

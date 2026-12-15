package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class yg4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final ab7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public yg4(int i, ab7 ab7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = ab7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? wf4.s(null, document) : str;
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
            wf4.H(i);
            z = wf4.K(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && wf4.H(i).U(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wu0 implements a38 {
    public final long a;
    public final a38[] b;
    public final int c;
    public final su0 d;

    public wu0(long j, a38[] a38VarArr, int i, su0 su0Var) {
        this.a = j;
        this.b = a38VarArr;
        this.c = i;
        this.d = su0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fv6 fv6Var;
        int i3 = e38.y0;
        if (i == i3 && (fv6Var = (fv6) objArr[0]) != null) {
            long j = this.a;
            if (fv6Var.d(j)) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) fv6Var.f(j);
                a38[] a38VarArr = this.b;
                if (a38VarArr[0] != null) {
                    e38.f(this.c).n(a38VarArr[0], i3);
                    a38VarArr[0] = null;
                }
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                    webPage = null;
                }
                this.d.a(webPage);
            }
        }
    }
}

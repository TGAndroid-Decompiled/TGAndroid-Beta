package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class yg9 implements f38 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final vh9 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public yg9(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, vh9 vh9Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = vh9Var;
        j38.f(i).a(this, j38.a2);
        ok4.I(i);
        if (!ok4.M(document, null, true, true).exists()) {
            ok4.I(i).a0(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            ok4.I(this.a);
            if (ok4.M(this.b, null, true, true).exists()) {
                this.f = true;
                j38.f(this.a).n(this, j38.a2);
                ok4.I(this.a);
                Utilities.e.b(new l49(this, ok4.M(this.b, null, true, true), (byte) 28));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.a2) {
            a();
        }
    }
}

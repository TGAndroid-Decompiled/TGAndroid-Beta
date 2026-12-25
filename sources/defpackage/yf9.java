package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class yf9 implements r28 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final fe5 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public yf9(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, fe5 fe5Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = fe5Var;
        v28.f(i).a(this, v28.a2);
        mk4.I(i);
        if (!mk4.M(document, null, true, true).exists()) {
            mk4.I(i).a0(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (!this.e && !this.f) {
            mk4.I(this.a);
            if (mk4.M(this.b, null, true, true).exists()) {
                this.f = true;
                v28.f(this.a).n(this, v28.a2);
                mk4.I(this.a);
                Utilities.e.b(new x39(this, mk4.M(this.b, null, true, true), (byte) 25));
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.a2) {
            a();
        }
    }
}

package defpackage;

import org.telegram.tgnet.TLRPC;
public final class x8c implements m7b {
    public final e9c a;

    public x8c(e9c e9cVar) {
        this.a = e9cVar;
    }

    @Override
    public final boolean b() {
        return this.a.b.a();
    }

    @Override
    public final boolean c() {
        return this.a.b.c();
    }

    @Override
    public final void e(TLRPC.Document document, String str, Object obj, o67 o67Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}

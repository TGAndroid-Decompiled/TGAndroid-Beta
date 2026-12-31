package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zcf implements i7b {
    public final edf a;

    public zcf(edf edfVar) {
        this.a = edfVar;
    }

    @Override
    public final boolean b() {
        return this.a.b.a();
    }

    @Override
    public final void d(TLRPC.Document document, String str, Object obj, v77 v77Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }

    @Override
    public final boolean e() {
        return this.a.b.c();
    }
}

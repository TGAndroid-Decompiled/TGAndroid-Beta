package defpackage;
public final class zs2 extends h21 {
    public final f21 J;

    public zs2(int i, f21 f21Var) {
        super(i);
        this.J = f21Var;
        if (f21Var != f21.a) {
            if (i >= 1) {
                return;
            }
            qba.n(of4.q(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = fd9.a(h21.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zs2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(hx2 hx2Var, Object obj) {
        if (!(G(obj, true) instanceof kk1)) {
            return fgf.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.J == f21.b) {
            return true;
        }
        return false;
    }
}

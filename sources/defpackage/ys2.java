package defpackage;
public final class ys2 extends a11 {
    public final y01 G;

    public ys2(int i, y01 y01Var) {
        super(i);
        this.G = y01Var;
        if (y01Var != y01.a) {
            if (i >= 1) {
                return;
            }
            p0b.a(me4.n(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
            throw null;
        }
        String b = ab9.a(a11.class).b();
        throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + b + " instead").toString());
    }

    public final java.lang.Object G(java.lang.Object r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ys2.G(java.lang.Object, boolean):java.lang.Object");
    }

    @Override
    public final Object a(ix2 ix2Var, Object obj) {
        if (!(G(obj, true) instanceof pj1)) {
            return xbc.a;
        }
        throw n();
    }

    @Override
    public final Object d(Object obj) {
        return G(obj, false);
    }

    @Override
    public final boolean u() {
        if (this.G == y01.b) {
            return true;
        }
        return false;
    }
}

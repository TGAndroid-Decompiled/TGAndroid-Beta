package defpackage;

import j$.util.Objects;
public final class xjd implements cr2, mmf {
    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    @Override
    public final Object b0(jm2 jm2Var) {
        xi2 xi2Var = (xi2) jm2Var.a(xi2.class);
        return new zj2((byte) 0);
    }
}

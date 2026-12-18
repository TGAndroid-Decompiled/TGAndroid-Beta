package defpackage;

import j$.util.Objects;
public final class xtd implements ju2, z4g {
    public final byte a;

    public static final CharSequence a(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    @Override
    public final Object x(pp2 pp2Var) {
        switch (this.a) {
            case 0:
                return new Object();
            default:
                cm2 cm2Var = (cm2) pp2Var.b(cm2.class);
                return new en2((byte) 0);
        }
    }
}

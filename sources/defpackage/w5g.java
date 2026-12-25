package defpackage;
public final class w5g implements g7g {
    public static final w5g b = new w5g((byte) 0);
    public final byte a;

    public w5g(byte b2) {
        this.a = b2;
    }

    @Override
    public final v7g zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (y5g.class.isAssignableFrom(cls)) {
                    try {
                        return (v7g) y5g.k(cls.asSubclass(y5g.class)).h(3, null);
                    } catch (Exception e) {
                        qac.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                to6.k("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return y5g.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}

package defpackage;
public final class xof implements hqf {
    public static final xof b = new xof((byte) 0);
    public final byte a;

    public xof(byte b2) {
        this.a = b2;
    }

    @Override
    public final wqf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (zof.class.isAssignableFrom(cls)) {
                    try {
                        return (wqf) zof.k(cls.asSubclass(zof.class)).h(3, null);
                    } catch (Exception e) {
                        hic.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                te6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return zof.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}

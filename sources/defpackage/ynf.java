package defpackage;
public final class ynf implements ipf {
    public static final ynf b = new ynf((byte) 0);
    public final byte a;

    public ynf(byte b2) {
        this.a = b2;
    }

    @Override
    public final xpf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (aof.class.isAssignableFrom(cls)) {
                    try {
                        return (xpf) aof.k(cls.asSubclass(aof.class)).h(3, null);
                    } catch (Exception e) {
                        fhc.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                wd6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return aof.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}

package defpackage;
public enum weh implements k1i {
    MODE_UNKNOWN(0),
    MODE_ACCURATE(1),
    MODE_FAST(2),
    MODE_SELFIE(3);
    
    public final byte a;

    weh(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + weh.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}

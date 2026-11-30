package defpackage;
public enum x8e implements pve {
    MODE_UNKNOWN(0),
    MODE_ACCURATE(1),
    MODE_FAST(2),
    MODE_SELFIE(3);
    
    public final byte a;

    x8e(int i) {
        this.a = i;
    }

    @Override
    public final String toString() {
        return "<" + x8e.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + ((int) this.a) + " name=" + name() + '>';
    }
}

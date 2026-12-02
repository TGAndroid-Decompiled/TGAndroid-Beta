package defpackage;
public enum yu3 implements rj {
    ED256(-260),
    ED512(-261),
    ED25519(-8),
    ES256(-7),
    ECDH_HKDF_256(-25),
    ES384(-35),
    ES512(-36);
    
    public final short a;

    yu3(int i) {
        this.a = i;
    }

    @Override
    public final int a() {
        return this.a;
    }
}

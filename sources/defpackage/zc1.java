package defpackage;
public final class zc1 extends bn0 {
    public final byte s;

    public zc1(int i, ule uleVar) {
        super(i, uleVar);
        this.s = (byte) 2;
    }

    @Override
    public final int N1() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 83886079;
                }
                return 536870912;
            default:
                return super.N1();
        }
    }

    @Override
    public final int O0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 301989887;
                }
                return 536870912;
            default:
                return super.O0();
        }
    }

    @Override
    public final boolean c() {
        switch (this.s) {
            case 0:
            case 1:
                return true;
            default:
                return super.c();
        }
    }

    @Override
    public final int k0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 117440511;
                }
                return 285212672;
            default:
                return super.k0();
        }
    }

    public zc1(ule uleVar, int i, float f, byte b) {
        super(f, i, uleVar);
        this.s = b;
    }
}

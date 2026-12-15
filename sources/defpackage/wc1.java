package defpackage;
public final class wc1 extends km0 {
    public final byte s;

    public wc1(int i, yxb yxbVar) {
        super(i, yxbVar);
        this.s = (byte) 2;
    }

    @Override
    public final int A0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 301989887;
                }
                return 536870912;
            default:
                return super.A0();
        }
    }

    @Override
    public final int M() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 117440511;
                }
                return 285212672;
            default:
                return super.M();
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
    public final int h1() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 83886079;
                }
                return 536870912;
            default:
                return super.h1();
        }
    }

    public wc1(yxb yxbVar, int i, float f, byte b) {
        super(yxbVar, i, f);
        this.s = b;
    }
}

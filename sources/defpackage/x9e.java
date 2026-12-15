package defpackage;
public final class x9e extends sae {
    public final int d;

    public x9e(int i, byte[] bArr) {
        super(bArr);
        sae.k(0, i, bArr.length);
        this.d = i;
    }

    @Override
    public final byte h(int i) {
        int i2 = this.d;
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(qs9.j(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(o40.i(i, i2, "Index > length: ", ", "));
        }
        return this.b[i];
    }

    @Override
    public final byte i(int i) {
        return this.b[i];
    }

    @Override
    public final int j() {
        return this.d;
    }
}

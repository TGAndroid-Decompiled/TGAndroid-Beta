package defpackage;
public final class zsf extends dtf {
    @Override
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(ms9.j(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(go4.n(i, "Index > length: ", ", 47"));
        }
        return this.b[i];
    }

    @Override
    public final byte i(int i) {
        return this.b[i];
    }

    @Override
    public final int j() {
        return 47;
    }
}

package defpackage;
public final class ymf extends cnf {
    @Override
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(jl9.j(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(se4.o(i, "Index > length: ", ", 47"));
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

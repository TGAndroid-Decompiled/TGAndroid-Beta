package defpackage;
public final class yqi extends cri {
    @Override
    public final byte c(int i) {
        if (((47 - (i + 1)) | i) < 0) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(loa.k(i, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(of4.q(i, "Index > length: ", ", 47"));
        }
        return this.b[i];
    }

    @Override
    public final byte g(int i) {
        return this.b[i];
    }

    @Override
    public final int h() {
        return 47;
    }
}

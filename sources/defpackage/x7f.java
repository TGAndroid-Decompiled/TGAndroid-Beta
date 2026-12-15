package defpackage;

import java.util.Arrays;
public final class x7f extends q2f {
    public final byte[] c;

    public x7f(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

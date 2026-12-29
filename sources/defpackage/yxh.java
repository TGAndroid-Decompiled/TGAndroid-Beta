package defpackage;

import java.util.Arrays;
public final class yxh extends rsh {
    public final byte[] c;

    public yxh(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override
    public final byte[] T() {
        return this.c;
    }
}

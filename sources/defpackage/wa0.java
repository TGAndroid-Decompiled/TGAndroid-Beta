package defpackage;

import java.util.Arrays;
public final class wa0 extends k94 {
    public final byte[] a;
    public final byte[] b;

    public wa0(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k94) {
            k94 k94Var = (k94) obj;
            boolean z = k94Var instanceof wa0;
            if (Arrays.equals(this.a, ((wa0) k94Var).a)) {
                if (Arrays.equals(this.b, ((wa0) k94Var).b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.a) + ", encryptedBlob=" + Arrays.toString(this.b) + "}";
    }
}

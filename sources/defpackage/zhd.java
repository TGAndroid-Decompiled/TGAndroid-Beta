package defpackage;

import java.util.Arrays;
public final class zhd implements wo {
    public final boolean equals(Object obj) {
        return obj instanceof zhd;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zhd.class});
    }
}

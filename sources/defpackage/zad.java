package defpackage;

import java.util.Arrays;
public final class zad implements xo {
    public static final zad a = new Object();

    public final boolean equals(Object obj) {
        return obj instanceof zad;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zad.class});
    }
}

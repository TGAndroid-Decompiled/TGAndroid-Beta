package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class zqe implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static zqe d(byte... bArr) {
        bArr.getClass();
        ore oreVar = new ore(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return xdf.a(oreVar);
        } finally {
            try {
                oreVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final zqe b(Class cls) {
        if (cls.isInstance(this)) {
            return (zqe) cls.cast(this);
        }
        throw new Exception(ig4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}

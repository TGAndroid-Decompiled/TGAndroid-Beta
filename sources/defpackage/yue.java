package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;
public abstract class yue implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static yue d(byte... bArr) {
        bArr.getClass();
        nve nveVar = new nve(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return iif.a(nveVar);
        } finally {
            try {
                nveVar.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final yue b(Class cls) {
        if (cls.isInstance(this)) {
            return (yue) cls.cast(this);
        }
        throw new Exception(go4.q("Expected a ", cls.getName(), " value, but got ", getClass().getName()));
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}

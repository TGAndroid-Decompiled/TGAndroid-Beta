package defpackage;

import java.io.IOException;
public abstract class y0e {
    protected int zza;

    public final byte[] a() {
        try {
            jbe jbeVar = (jbe) this;
            int e = jbeVar.e();
            byte[] bArr = new byte[e];
            i5e i5eVar = new i5e(e, bArr);
            hke a = pje.c.a(jbeVar.getClass());
            eb9 eb9Var = i5eVar.a;
            if (eb9Var == null) {
                eb9Var = new eb9(i5eVar);
            }
            a.e(jbeVar, eb9Var);
            if (e - i5eVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            fhc.g(uv6.o("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(hke hkeVar);
}

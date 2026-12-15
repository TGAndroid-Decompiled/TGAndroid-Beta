package defpackage;

import java.io.IOException;
public abstract class z6e {
    protected int zza;

    public final byte[] a() {
        try {
            jhe jheVar = (jhe) this;
            int e = jheVar.e();
            byte[] bArr = new byte[e];
            jbe jbeVar = new jbe(e, bArr);
            hqe a = ppe.c.a(jheVar.getClass());
            o89 o89Var = jbeVar.a;
            if (o89Var == null) {
                o89Var = new o89(jbeVar);
            }
            a.f(jheVar, o89Var);
            if (e - jbeVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            gfc.h(go4.x("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    public abstract int b(hqe hqeVar);
}

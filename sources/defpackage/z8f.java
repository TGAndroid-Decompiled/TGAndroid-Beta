package defpackage;
public abstract class z8f {
    public static final lda a(lda ldaVar, jpf jpfVar) {
        ldaVar.getClass();
        jpfVar.getClass();
        if (vu5.a(ldaVar.e(), nda.b)) {
            z9e.a(ldaVar);
            return ldaVar;
        } else if (ldaVar.isInline()) {
            return a(ldaVar.i(0), jpfVar);
        } else {
            return ldaVar;
        }
    }

    public static final d9d b(sz5 sz5Var, lda ldaVar) {
        ldaVar.getClass();
        j4f e = ldaVar.e();
        if (e instanceof mn8) {
            return d9d.f;
        }
        if (vu5.a(e, wib.c)) {
            return d9d.d;
        }
        if (vu5.a(e, wib.d)) {
            lda a = a(ldaVar.i(0), sz5Var.b);
            j4f e2 = a.e();
            if (!(e2 instanceof er8) && !vu5.a(e2, nda.c)) {
                String a2 = a.a();
                j4f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return d9d.e;
        }
        return d9d.c;
    }
}

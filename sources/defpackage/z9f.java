package defpackage;
public abstract class z9f {
    public static final bea a(bea beaVar, jqf jqfVar) {
        beaVar.getClass();
        jqfVar.getClass();
        if (qv5.a(beaVar.e(), dea.b)) {
            yae.a(beaVar);
            return beaVar;
        } else if (beaVar.isInline()) {
            return a(beaVar.i(0), jqfVar);
        } else {
            return beaVar;
        }
    }

    public static final cad b(n06 n06Var, bea beaVar) {
        beaVar.getClass();
        h5f e = beaVar.e();
        if (e instanceof co8) {
            return cad.f;
        }
        if (qv5.a(e, qjb.c)) {
            return cad.d;
        }
        if (qv5.a(e, qjb.d)) {
            bea a = a(beaVar.i(0), n06Var.b);
            h5f e2 = a.e();
            if (!(e2 instanceof ur8) && !qv5.a(e2, dea.c)) {
                String a2 = a.a();
                h5f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return cad.e;
        }
        return cad.c;
    }
}

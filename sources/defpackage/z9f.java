package defpackage;
public abstract class z9f {
    public static final aea a(aea aeaVar, jqf jqfVar) {
        aeaVar.getClass();
        jqfVar.getClass();
        if (ov5.a(aeaVar.e(), cea.b)) {
            yae.a(aeaVar);
            return aeaVar;
        } else if (aeaVar.isInline()) {
            return a(aeaVar.i(0), jqfVar);
        } else {
            return aeaVar;
        }
    }

    public static final cad b(l06 l06Var, aea aeaVar) {
        aeaVar.getClass();
        h5f e = aeaVar.e();
        if (e instanceof bo8) {
            return cad.f;
        }
        if (ov5.a(e, pjb.c)) {
            return cad.d;
        }
        if (ov5.a(e, pjb.d)) {
            aea a = a(aeaVar.i(0), l06Var.b);
            h5f e2 = a.e();
            if (!(e2 instanceof tr8) && !ov5.a(e2, cea.c)) {
                String a2 = a.a();
                h5f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return cad.e;
        }
        return cad.c;
    }
}

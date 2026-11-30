package defpackage;
public abstract class w7f {
    public static final hca a(hca hcaVar, hof hofVar) {
        hcaVar.getClass();
        hofVar.getClass();
        if (xt5.a(hcaVar.e(), jca.b)) {
            q3e.a(hcaVar);
            return hcaVar;
        } else if (hcaVar.isInline()) {
            return a(hcaVar.i(0), hofVar);
        } else {
            return hcaVar;
        }
    }

    public static final a8d b(uy5 uy5Var, hca hcaVar) {
        hcaVar.getClass();
        g3f e = hcaVar.e();
        if (e instanceof hm8) {
            return a8d.f;
        }
        if (xt5.a(e, rhb.c)) {
            return a8d.d;
        }
        if (xt5.a(e, rhb.d)) {
            hca a = a(hcaVar.i(0), uy5Var.b);
            g3f e2 = a.e();
            if (!(e2 instanceof aq8) && !xt5.a(e2, jca.c)) {
                String a2 = a.a();
                g3f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return a8d.e;
        }
        return a8d.c;
    }
}

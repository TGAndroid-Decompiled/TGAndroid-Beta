package defpackage;
public abstract class yhf {
    public static final nja a(nja njaVar, eyf eyfVar) {
        njaVar.getClass();
        eyfVar.getClass();
        if (ry5.a(njaVar.e(), pja.b)) {
            nde.a(njaVar);
            return njaVar;
        } else if (njaVar.isInline()) {
            return a(njaVar.i(0), eyfVar);
        } else {
            return njaVar;
        }
    }

    public static final yhd b(q36 q36Var, nja njaVar) {
        njaVar.getClass();
        gdf e = njaVar.e();
        if (e instanceof jt8) {
            return yhd.f;
        }
        if (ry5.a(e, zpb.c)) {
            return yhd.d;
        }
        if (ry5.a(e, zpb.d)) {
            nja a = a(njaVar.i(0), q36Var.b);
            gdf e2 = a.e();
            if (!(e2 instanceof dx8) && !ry5.a(e2, pja.c)) {
                String a2 = a.a();
                gdf e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return yhd.e;
        }
        return yhd.c;
    }
}

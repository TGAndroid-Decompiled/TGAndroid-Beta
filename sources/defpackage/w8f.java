package defpackage;
public abstract class w8f {
    public static final ida a(ida idaVar, gpf gpfVar) {
        idaVar.getClass();
        gpfVar.getClass();
        if (uu5.a(idaVar.e(), kda.b)) {
            w9e.a(idaVar);
            return idaVar;
        } else if (idaVar.isInline()) {
            return a(idaVar.i(0), gpfVar);
        } else {
            return idaVar;
        }
    }

    public static final a9d b(rz5 rz5Var, ida idaVar) {
        idaVar.getClass();
        g4f e = idaVar.e();
        if (e instanceof jn8) {
            return a9d.f;
        }
        if (uu5.a(e, tib.c)) {
            return a9d.d;
        }
        if (uu5.a(e, tib.d)) {
            ida a = a(idaVar.i(0), rz5Var.b);
            g4f e2 = a.e();
            if (!(e2 instanceof br8) && !uu5.a(e2, kda.c)) {
                String a2 = a.a();
                g4f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return a9d.e;
        }
        return a9d.c;
    }
}

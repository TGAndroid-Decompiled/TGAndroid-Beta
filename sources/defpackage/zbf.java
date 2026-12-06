package defpackage;
public abstract class zbf {
    public static final tfa a(tfa tfaVar, esf esfVar) {
        tfaVar.getClass();
        esfVar.getClass();
        if (dw5.a(tfaVar.e(), vfa.b)) {
            tce.a(tfaVar);
            return tfaVar;
        } else if (tfaVar.isInline()) {
            return a(tfaVar.i(0), esfVar);
        } else {
            return tfaVar;
        }
    }

    public static final xbd b(b16 b16Var, tfa tfaVar) {
        tfaVar.getClass();
        g7f e = tfaVar.e();
        if (e instanceof sp8) {
            return xbd.f;
        }
        if (dw5.a(e, llb.c)) {
            return xbd.d;
        }
        if (dw5.a(e, llb.d)) {
            tfa a = a(tfaVar.i(0), b16Var.b);
            g7f e2 = a.e();
            if (!(e2 instanceof kt8) && !dw5.a(e2, vfa.c)) {
                String a2 = a.a();
                g7f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return xbd.e;
        }
        return xbd.c;
    }
}

package defpackage;

import java.util.Set;
public final class ycc implements xcc {
    public final Set a;
    public final wb0 b;
    public final adc c;

    public ycc(Set set, wb0 wb0Var, adc adcVar) {
        this.a = set;
        this.b = wb0Var;
        this.c = adcVar;
    }

    public final zcc a(String str, v54 v54Var, qac qacVar) {
        Set set = this.a;
        if (set.contains(v54Var)) {
            return new zcc(this.b, str, v54Var, qacVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", v54Var, set));
    }
}

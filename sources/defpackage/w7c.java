package defpackage;

import java.util.Set;
public final class w7c implements v7c {
    public final Set a;
    public final ta0 b;
    public final y7c c;

    public w7c(Set set, ta0 ta0Var, y7c y7cVar) {
        this.a = set;
        this.b = ta0Var;
        this.c = y7cVar;
    }

    public final x7c a(String str, w34 w34Var, p5c p5cVar) {
        Set set = this.a;
        if (set.contains(w34Var)) {
            return new x7c(this.b, str, w34Var, p5cVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", w34Var, set));
    }
}

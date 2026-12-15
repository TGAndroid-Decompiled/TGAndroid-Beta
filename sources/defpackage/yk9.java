package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class yk9 {
    public final is4 a;
    public final bv5 b;
    public final long c;
    public final List d;
    public final sb9 e;

    public yk9(is4 is4Var, bv5 bv5Var, o8a o8aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        o7f.f(!bv5Var.isEmpty());
        this.a = is4Var;
        this.b = bv5.q(bv5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = o8aVar.b(this);
        long j = o8aVar.c;
        long j2 = o8aVar.b;
        String str = smc.a;
        this.c = smc.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract e93 b();

    public sb9 d() {
        return null;
    }
}

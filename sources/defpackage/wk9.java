package defpackage;

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
public abstract class wk9 {
    public final is4 a;
    public final zu5 b;
    public final long c;
    public final List d;
    public final qb9 e;

    public wk9(is4 is4Var, zu5 zu5Var, m8a m8aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        m7f.f(!zu5Var.isEmpty());
        this.a = is4Var;
        this.b = zu5.q(zu5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = m8aVar.b(this);
        long j = m8aVar.c;
        long j2 = m8aVar.b;
        String str = pmc.a;
        this.c = pmc.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract e93 b();

    public qb9 d() {
        return null;
    }
}

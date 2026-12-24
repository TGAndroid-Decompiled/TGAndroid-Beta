package defpackage;
public abstract class z3f {
    public static s2b a;

    public static final void a() {
        try {
            s2b s2bVar = a;
            if (s2bVar == null) {
                s2bVar = (s2b) ((ya3) ((hs4) hr4.c().b(hs4.class))).o.mo24get();
                s2bVar.getClass();
                a = s2bVar;
            }
            if (s2bVar != null) {
                if (s2bVar.i) {
                    if (s2bVar != null) {
                        s2bVar.a();
                        return;
                    } else {
                        q46.e("sharedSessionRepository");
                        throw null;
                    }
                }
                return;
            }
            q46.e("sharedSessionRepository");
            throw null;
        } catch (Exception unused) {
        }
    }
}

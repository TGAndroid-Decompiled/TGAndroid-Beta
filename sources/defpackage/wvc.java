package defpackage;
public final class wvc implements i23 {
    public final wvc a;
    public final td3 b;

    public wvc(wvc wvcVar, td3 td3Var) {
        this.a = wvcVar;
        this.b = td3Var;
    }

    public final void a(td3 td3Var) {
        if (this.b != td3Var) {
            wvc wvcVar = this.a;
            if (wvcVar != null) {
                wvcVar.a(td3Var);
                return;
            }
            return;
        }
        w5c.h("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, q15 q15Var) {
        return q15Var.invoke(obj, this);
    }

    @Override
    public final i23 get(j23 j23Var) {
        return t2f.a(this, j23Var);
    }

    @Override
    public final j23 getKey() {
        return vrf.e;
    }

    @Override
    public final k23 minusKey(j23 j23Var) {
        return t2f.b(this, j23Var);
    }

    @Override
    public final k23 plus(k23 k23Var) {
        return t2f.c(this, k23Var);
    }
}

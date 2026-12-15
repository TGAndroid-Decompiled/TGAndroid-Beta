package defpackage;
public final class wkc implements b03 {
    public final wkc a;
    public final jb3 b;

    public wkc(wkc wkcVar, jb3 jb3Var) {
        this.a = wkcVar;
        this.b = jb3Var;
    }

    public final void a(jb3 jb3Var) {
        if (this.b != jb3Var) {
            wkc wkcVar = this.a;
            if (wkcVar != null) {
                wkcVar.a(jb3Var);
                return;
            }
            return;
        }
        vrb.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override
    public final Object fold(Object obj, jw4 jw4Var) {
        return jw4Var.invoke(obj, this);
    }

    @Override
    public final b03 get(c03 c03Var) {
        return bpe.a(this, c03Var);
    }

    @Override
    public final c03 getKey() {
        return kn7.d;
    }

    @Override
    public final d03 minusKey(c03 c03Var) {
        return bpe.b(this, c03Var);
    }

    @Override
    public final d03 plus(d03 d03Var) {
        return bpe.c(this, d03Var);
    }
}

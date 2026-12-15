package defpackage;
public enum w5c extends t6c {
    public w5c() {
        super("CommentEndBang", 49);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        s3c s3cVar = d4cVar.n;
        char d = ul1Var.d();
        s5c s5cVar = t6c.k0;
        if (d != 0) {
            if (d != '-') {
                o4c o4cVar = t6c.a;
                if (d != '>') {
                    if (d != 65535) {
                        StringBuilder sb = s3cVar.e;
                        sb.append("--!");
                        sb.append(d);
                        d4cVar.c = s5cVar;
                        return;
                    }
                    d4cVar.l(this);
                    d4cVar.i();
                    d4cVar.c = o4cVar;
                    return;
                }
                d4cVar.i();
                d4cVar.c = o4cVar;
                return;
            }
            s3cVar.e.append("--!");
            d4cVar.c = t6c.l0;
            return;
        }
        d4cVar.m(this);
        StringBuilder sb2 = s3cVar.e;
        sb2.append("--!");
        sb2.append((char) 65533);
        d4cVar.c = s5cVar;
    }
}

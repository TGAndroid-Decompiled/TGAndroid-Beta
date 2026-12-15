package defpackage;
public enum y6c extends e7c {
    public y6c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        z4c z4cVar = e7c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            o4cVar.j();
            o4cVar.c = z4cVar;
            return;
        }
        o4cVar.j();
        o4cVar.c = z4cVar;
    }
}

package defpackage;
public enum x6c extends c7c {
    public x6c() {
        super("CdataSection", 66);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        String c;
        StringBuilder sb = m4cVar.h;
        String[] strArr = ul1Var.h;
        char[] cArr = ul1Var.a;
        int p = ul1Var.p("]]>");
        if (p != -1) {
            c = ul1.c(cArr, strArr, ul1Var.e, p);
            ul1Var.e += p;
        } else {
            ul1Var.b();
            int i = ul1Var.e;
            c = ul1.c(cArr, strArr, i, ul1Var.c - i);
            ul1Var.e = ul1Var.c;
        }
        sb.append(c);
        if (!ul1Var.k("]]>") && !ul1Var.j()) {
            return;
        }
        String sb2 = sb.toString();
        ?? w06Var = new w06(5, (byte) 2);
        w06Var.e = sb2;
        m4cVar.g(w06Var);
        m4cVar.c = c7c.a;
    }
}

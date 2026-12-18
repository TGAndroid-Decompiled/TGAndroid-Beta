package defpackage;
public enum zcc extends lfc {
    public zcc() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(vcc vccVar, qm1 qm1Var) {
        vccVar.h("</".concat(vccVar.h.toString()));
        qm1Var.q();
        vccVar.c = lfc.c;
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.o()) {
            String e = qm1Var.e();
            vccVar.i.y(e);
            vccVar.h.append(e);
            return;
        }
        char d = qm1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                if (d != '>') {
                    e(vccVar, qm1Var);
                } else if (vccVar.n()) {
                    vccVar.k();
                    vccVar.c = lfc.a;
                } else {
                    e(vccVar, qm1Var);
                }
            } else if (vccVar.n()) {
                vccVar.c = lfc.i0;
            } else {
                e(vccVar, qm1Var);
            }
        } else if (vccVar.n()) {
            vccVar.c = lfc.a0;
        } else {
            e(vccVar, qm1Var);
        }
    }
}

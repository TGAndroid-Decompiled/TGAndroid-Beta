package defpackage;
public final class xc3 implements pe6 {
    public final byte a = 1;
    public final iqc b;

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                iqc iqcVar = this.b;
                ((pk) obj).s(iqcVar);
                int i = iqcVar.a;
                return;
            default:
                ((so8) obj).b(this.b);
                return;
        }
    }

    public xc3(iqc iqcVar) {
        this.b = iqcVar;
    }
}

package defpackage;
public final class xc3 implements se6 {
    public final byte a = 0;
    public final sqc b;

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                sqc sqcVar = this.b;
                ((pk) obj).s(sqcVar);
                int i = sqcVar.a;
                return;
            default:
                ((wo8) obj).b(this.b);
                return;
        }
    }

    public xc3(sqc sqcVar) {
        this.b = sqcVar;
    }
}

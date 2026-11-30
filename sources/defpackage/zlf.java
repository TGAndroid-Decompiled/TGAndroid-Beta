package defpackage;
public final class zlf extends eef {
    public final nnf n;

    public zlf(nnf nnfVar) {
        this.n = nnfVar;
    }

    @Override
    public final String a() {
        ngf ngfVar = (ngf) this.n.a.get();
        if (ngfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return uv6.o("tag=[", String.valueOf(ngfVar.a), "]");
    }
}

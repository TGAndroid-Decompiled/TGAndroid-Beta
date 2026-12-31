package defpackage;
public final class zpi extends gii {
    public final nri n;

    public zpi(nri nriVar) {
        this.n = nriVar;
    }

    @Override
    public final String a() {
        oki okiVar = (oki) this.n.a.get();
        if (okiVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return zo6.o("tag=[", String.valueOf(okiVar.a), "]");
    }
}

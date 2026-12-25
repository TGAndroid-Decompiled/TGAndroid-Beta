package defpackage;
public final class x3g extends dwf {
    public final l5g n;

    public x3g(l5g l5gVar) {
        this.n = l5gVar;
    }

    @Override
    public final String a() {
        lyf lyfVar = (lyf) this.n.a.get();
        if (lyfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return jz6.n("tag=[", String.valueOf(lyfVar.a), "]");
    }
}

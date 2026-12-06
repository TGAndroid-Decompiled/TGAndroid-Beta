package defpackage;
public final class wpf extends bif {
    public final krf n;

    public wpf(krf krfVar) {
        this.n = krfVar;
    }

    @Override
    public final String a() {
        kkf kkfVar = (kkf) this.n.a.get();
        if (kkfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return xg4.y("tag=[", String.valueOf(kkfVar.a), "]");
    }
}

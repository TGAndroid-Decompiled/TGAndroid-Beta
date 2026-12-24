package defpackage;
public final class wvf extends aof {
    public final kxf n;

    public wvf(kxf kxfVar) {
        this.n = kxfVar;
    }

    @Override
    public final String a() {
        jqf jqfVar = (jqf) this.n.a.get();
        if (jqfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return ho4.x("tag=[", String.valueOf(jqfVar.a), "]");
    }
}

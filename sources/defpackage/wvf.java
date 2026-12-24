package defpackage;
public final class wvf extends bof {
    public final kxf n;

    public wvf(kxf kxfVar) {
        this.n = kxfVar;
    }

    @Override
    public final String a() {
        kqf kqfVar = (kqf) this.n.a.get();
        if (kqfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return ho4.x("tag=[", String.valueOf(kqfVar.a), "]");
    }
}

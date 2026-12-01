package defpackage;
public final class ymf extends dff {
    public final mof n;

    public ymf(mof mofVar) {
        this.n = mofVar;
    }

    @Override
    public final String a() {
        mhf mhfVar = (mhf) this.n.a.get();
        if (mhfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return rw6.o("tag=[", String.valueOf(mhfVar.a), "]");
    }
}

package defpackage;
public final class ygd extends ihd {
    public final transient ihd r;

    public ygd(ihd ihdVar) {
        super((byte) 3);
        this.r = ihdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        ihd ihdVar = this.r;
        nef.a(i, ihdVar.size());
        return ihdVar.get((ihdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        ihd ihdVar = this.r;
        int lastIndexOf = ihdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (ihdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        ihd ihdVar = this.r;
        int indexOf = ihdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (ihdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final ihd y() {
        return this.r;
    }

    @Override
    public final ihd subList(int i, int i2) {
        ihd ihdVar = this.r;
        nef.b(i, i2, ihdVar.size());
        return ihdVar.subList(ihdVar.size() - i2, ihdVar.size() - i).y();
    }
}

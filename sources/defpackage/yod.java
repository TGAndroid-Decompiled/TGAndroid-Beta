package defpackage;
public final class yod extends lpd {
    public final transient lpd r;

    public yod(lpd lpdVar) {
        super((byte) 4);
        this.r = lpdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        lpd lpdVar = this.r;
        a8f.a(i, lpdVar.size());
        return lpdVar.get((lpdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        lpd lpdVar = this.r;
        int lastIndexOf = lpdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (lpdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        lpd lpdVar = this.r;
        int indexOf = lpdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (lpdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final lpd y() {
        return this.r;
    }

    @Override
    public final lpd subList(int i, int i2) {
        lpd lpdVar = this.r;
        a8f.b(i, i2, lpdVar.size());
        return lpdVar.subList(lpdVar.size() - i2, lpdVar.size() - i).y();
    }
}

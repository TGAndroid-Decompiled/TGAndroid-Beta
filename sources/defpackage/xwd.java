package defpackage;
public final class xwd extends hxd {
    public final transient hxd r;

    public xwd(hxd hxdVar) {
        super((byte) 3);
        this.r = hxdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        hxd hxdVar = this.r;
        jwf.a(i, hxdVar.size());
        return hxdVar.get((hxdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        hxd hxdVar = this.r;
        int lastIndexOf = hxdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (hxdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        hxd hxdVar = this.r;
        int indexOf = hxdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (hxdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final hxd y() {
        return this.r;
    }

    @Override
    public final hxd subList(int i, int i2) {
        hxd hxdVar = this.r;
        jwf.b(i, i2, hxdVar.size());
        return hxdVar.subList(hxdVar.size() - i2, hxdVar.size() - i).y();
    }
}

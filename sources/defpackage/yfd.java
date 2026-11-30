package defpackage;
public final class yfd extends igd {
    public final transient igd r;

    public yfd(igd igdVar) {
        super((byte) 3);
        this.r = igdVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        igd igdVar = this.r;
        mdf.a(i, igdVar.size());
        return igdVar.get((igdVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        igd igdVar = this.r;
        int lastIndexOf = igdVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (igdVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        igd igdVar = this.r;
        int indexOf = igdVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (igdVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final igd y() {
        return this.r;
    }

    @Override
    public final igd subList(int i, int i2) {
        igd igdVar = this.r;
        mdf.b(i, i2, igdVar.size());
        return igdVar.subList(igdVar.size() - i2, igdVar.size() - i).y();
    }
}

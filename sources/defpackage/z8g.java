package defpackage;
public final class z8g extends j9g {
    public final transient j9g r;

    public z8g(j9g j9gVar) {
        super((byte) 3);
        this.r = j9gVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        j9g j9gVar = this.r;
        d9i.a(i, j9gVar.size());
        return j9gVar.get((j9gVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        j9g j9gVar = this.r;
        int lastIndexOf = j9gVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (j9gVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        j9g j9gVar = this.r;
        int indexOf = j9gVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (j9gVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final j9g y() {
        return this.r;
    }

    @Override
    public final j9g subList(int i, int i2) {
        j9g j9gVar = this.r;
        d9i.b(i, i2, j9gVar.size());
        return j9gVar.subList(j9gVar.size() - i2, j9gVar.size() - i).y();
    }
}

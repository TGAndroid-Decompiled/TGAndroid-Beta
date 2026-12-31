package defpackage;
public final class zug extends mvg {
    public final transient mvg r;

    public zug(mvg mvgVar) {
        super((byte) 4);
        this.r = mvgVar;
    }

    @Override
    public final boolean contains(Object obj) {
        return this.r.contains(obj);
    }

    @Override
    public final Object get(int i) {
        mvg mvgVar = this.r;
        rgi.a(i, mvgVar.size());
        return mvgVar.get((mvgVar.size() - 1) - i);
    }

    @Override
    public final int indexOf(Object obj) {
        mvg mvgVar = this.r;
        int lastIndexOf = mvgVar.lastIndexOf(obj);
        if (lastIndexOf < 0) {
            return -1;
        }
        return (mvgVar.size() - 1) - lastIndexOf;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        mvg mvgVar = this.r;
        int indexOf = mvgVar.indexOf(obj);
        if (indexOf < 0) {
            return -1;
        }
        return (mvgVar.size() - 1) - indexOf;
    }

    @Override
    public final int size() {
        return this.r.size();
    }

    @Override
    public final mvg y() {
        return this.r;
    }

    @Override
    public final mvg subList(int i, int i2) {
        mvg mvgVar = this.r;
        rgi.b(i, i2, mvgVar.size());
        return mvgVar.subList(mvgVar.size() - i2, mvgVar.size() - i).y();
    }
}

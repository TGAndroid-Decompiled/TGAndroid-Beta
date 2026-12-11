package defpackage;
public final class z3a extends xre {
    public final d4a a;

    public z3a(d4a d4aVar) {
        this.a = d4aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        d4a d4aVar = this.a;
        return ((a4a) d4aVar.n.get(i)).equals(d4aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        d4a d4aVar = this.a;
        if (((a4a) d4aVar.n.get(i)).a.h == ((a4a) d4aVar.r.get(i2)).a.h) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        return this.a.r.size();
    }

    @Override
    public final int d() {
        return this.a.n.size();
    }
}

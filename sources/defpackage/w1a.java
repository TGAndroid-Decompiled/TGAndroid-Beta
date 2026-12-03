package defpackage;
public final class w1a extends rpe {
    public final a2a a;

    public w1a(a2a a2aVar) {
        this.a = a2aVar;
    }

    @Override
    public final boolean a(int i, int i2) {
        a2a a2aVar = this.a;
        return ((x1a) a2aVar.n.get(i)).equals(a2aVar.r.get(i2));
    }

    @Override
    public final boolean b(int i, int i2) {
        a2a a2aVar = this.a;
        if (((x1a) a2aVar.n.get(i)).a.h == ((x1a) a2aVar.r.get(i2)).a.h) {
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

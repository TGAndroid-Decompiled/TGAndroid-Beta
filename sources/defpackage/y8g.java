package defpackage;
public final class y8g implements f9g {
    public final v5g a;
    public final p9g b;

    public y8g(p9g p9gVar, a7g a7gVar, v5g v5gVar) {
        this.b = p9gVar;
        this.a = v5gVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        o9g o9gVar = ((h7g) obj).zzc;
        if (o9gVar.d) {
            o9gVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(h7g h7gVar, h7g h7gVar2) {
        this.b.getClass();
        if (!h7gVar.zzc.equals(h7gVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        g9g.o(this.b, obj, obj2);
    }

    @Override
    public final int d(h7g h7gVar) {
        this.b.getClass();
        o9g o9gVar = h7gVar.zzc;
        int i = o9gVar.c;
        if (i == -1) {
            o9gVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int e(h7g h7gVar) {
        this.b.getClass();
        h7gVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean f(Object obj) {
        ax2.u(obj);
        throw null;
    }

    @Override
    public final void g(Object obj, vld vldVar) {
        ax2.u(obj);
        throw null;
    }

    @Override
    public final h7g zzc() {
        v5g v5gVar = this.a;
        if (v5gVar instanceof h7g) {
            return (h7g) ((h7g) v5gVar).h(4, null);
        }
        return ((g7g) ((h7g) v5gVar).h(5, null)).b();
    }
}

package defpackage;
public abstract class xvd implements Cloneable {
    public final zvd a;
    public zvd b;
    public boolean c = false;

    public xvd(zvd zvdVar) {
        this.a = zvdVar;
        this.b = (zvd) zvdVar.a(4);
    }

    public final void a(zvd zvdVar) {
        b();
        zvd zvdVar2 = this.b;
        w6e w6eVar = w6e.c;
        w6eVar.getClass();
        w6eVar.a(zvdVar2.getClass()).d(zvdVar2, zvdVar);
    }

    public final void b() {
        if (this.c) {
            zvd zvdVar = (zvd) this.b.a(4);
            zvd zvdVar2 = this.b;
            w6e w6eVar = w6e.c;
            w6eVar.getClass();
            w6eVar.a(zvdVar.getClass()).d(zvdVar, zvdVar2);
            this.b = zvdVar;
            this.c = false;
        }
    }

    public final zvd c() {
        boolean z = this.c;
        zvd zvdVar = this.b;
        if (z) {
            return zvdVar;
        }
        w6e w6eVar = w6e.c;
        w6eVar.getClass();
        w6eVar.a(zvdVar.getClass()).b(zvdVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        xvd xvdVar = (xvd) this.a.a(5);
        xvdVar.a(c());
        return xvdVar;
    }
}

package defpackage;
public abstract class z1e implements Cloneable {
    public final b2e a;
    public b2e b;
    public boolean c = false;

    public z1e(b2e b2eVar) {
        this.a = b2eVar;
        this.b = (b2e) b2eVar.a(4);
    }

    public final void a(b2e b2eVar) {
        b();
        b2e b2eVar2 = this.b;
        wce wceVar = wce.c;
        wceVar.getClass();
        wceVar.a(b2eVar2.getClass()).d(b2eVar2, b2eVar);
    }

    public final void b() {
        if (this.c) {
            b2e b2eVar = (b2e) this.b.a(4);
            b2e b2eVar2 = this.b;
            wce wceVar = wce.c;
            wceVar.getClass();
            wceVar.a(b2eVar.getClass()).d(b2eVar, b2eVar2);
            this.b = b2eVar;
            this.c = false;
        }
    }

    public final b2e c() {
        boolean z = this.c;
        b2e b2eVar = this.b;
        if (z) {
            return b2eVar;
        }
        wce wceVar = wce.c;
        wceVar.getClass();
        wceVar.a(b2eVar.getClass()).b(b2eVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        z1e z1eVar = (z1e) this.a.a(5);
        z1eVar.a(c());
        return z1eVar;
    }
}

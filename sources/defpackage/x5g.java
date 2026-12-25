package defpackage;
public abstract class x5g implements Cloneable {
    public final y5g a;
    public y5g b;

    public x5g(y5g y5gVar) {
        this.a = y5gVar;
        if (!y5gVar.g()) {
            this.b = (y5g) y5gVar.h(4, null);
        } else {
            to6.k("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.y5g a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x5g.a():y5g");
    }

    public final y5g b() {
        boolean g = this.b.g();
        y5g y5gVar = this.b;
        if (!g) {
            return y5gVar;
        }
        y5gVar.getClass();
        t7g.c.a(y5gVar.getClass()).a(y5gVar);
        y5gVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            y5g y5gVar = (y5g) this.a.h(4, null);
            t7g.c.a(y5gVar.getClass()).c(y5gVar, this.b);
            this.b = y5gVar;
        }
    }

    public final Object clone() {
        x5g x5gVar = (x5g) this.a.h(5, null);
        x5gVar.b = b();
        return x5gVar;
    }
}

package defpackage;
public abstract class yof implements Cloneable {
    public final zof a;
    public zof b;

    public yof(zof zofVar) {
        this.a = zofVar;
        if (!zofVar.g()) {
            this.b = (zof) zofVar.h(4, null);
        } else {
            te6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.zof a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yof.a():zof");
    }

    public final zof b() {
        boolean g = this.b.g();
        zof zofVar = this.b;
        if (!g) {
            return zofVar;
        }
        zofVar.getClass();
        uqf.c.a(zofVar.getClass()).a(zofVar);
        zofVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            zof zofVar = (zof) this.a.h(4, null);
            uqf.c.a(zofVar.getClass()).c(zofVar, this.b);
            this.b = zofVar;
        }
    }

    public final Object clone() {
        yof yofVar = (yof) this.a.h(5, null);
        yofVar.b = b();
        return yofVar;
    }
}

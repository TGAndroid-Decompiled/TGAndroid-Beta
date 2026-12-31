package defpackage;
public abstract class zri implements Cloneable {
    public final asi a;
    public asi b;

    public zri(asi asiVar) {
        this.a = asiVar;
        if (!asiVar.g()) {
            this.b = (asi) asiVar.h(4, null);
        } else {
            qf6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.asi a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zri.a():asi");
    }

    public final asi b() {
        boolean g = this.b.g();
        asi asiVar = this.b;
        if (!g) {
            return asiVar;
        }
        asiVar.getClass();
        vti.c.a(asiVar.getClass()).a(asiVar);
        asiVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            asi asiVar = (asi) this.a.h(4, null);
            vti.c.a(asiVar.getClass()).c(asiVar, this.b);
            this.b = asiVar;
        }
    }

    public final Object clone() {
        zri zriVar = (zri) this.a.h(5, null);
        zriVar.b = b();
        return zriVar;
    }
}

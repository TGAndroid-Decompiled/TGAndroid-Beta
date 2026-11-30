package defpackage;
public abstract class znf implements Cloneable {
    public final aof a;
    public aof b;

    public znf(aof aofVar) {
        this.a = aofVar;
        if (!aofVar.g()) {
            this.b = (aof) aofVar.h(4, null);
        } else {
            wd6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.aof a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.znf.a():aof");
    }

    public final aof b() {
        boolean g = this.b.g();
        aof aofVar = this.b;
        if (!g) {
            return aofVar;
        }
        aofVar.getClass();
        vpf.c.a(aofVar.getClass()).a(aofVar);
        aofVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            aof aofVar = (aof) this.a.h(4, null);
            vpf.c.a(aofVar.getClass()).c(aofVar, this.b);
            this.b = aofVar;
        }
    }

    public final Object clone() {
        znf znfVar = (znf) this.a.h(5, null);
        znfVar.b = b();
        return znfVar;
    }
}

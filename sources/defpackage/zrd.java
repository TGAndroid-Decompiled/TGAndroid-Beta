package defpackage;
public abstract class zrd implements Cloneable {
    public final bsd a;
    public bsd b;
    public boolean c = false;

    public zrd(bsd bsdVar) {
        this.a = bsdVar;
        this.b = (bsd) bsdVar.a(4);
    }

    public final void a(bsd bsdVar) {
        b();
        bsd bsdVar2 = this.b;
        z2e z2eVar = z2e.c;
        z2eVar.getClass();
        z2eVar.a(bsdVar2.getClass()).d(bsdVar2, bsdVar);
    }

    public final void b() {
        if (this.c) {
            bsd bsdVar = (bsd) this.b.a(4);
            bsd bsdVar2 = this.b;
            z2e z2eVar = z2e.c;
            z2eVar.getClass();
            z2eVar.a(bsdVar.getClass()).d(bsdVar, bsdVar2);
            this.b = bsdVar;
            this.c = false;
        }
    }

    public final bsd c() {
        boolean z = this.c;
        bsd bsdVar = this.b;
        if (z) {
            return bsdVar;
        }
        z2e z2eVar = z2e.c;
        z2eVar.getClass();
        z2eVar.a(bsdVar.getClass()).b(bsdVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        zrd zrdVar = (zrd) this.a.a(5);
        zrdVar.a(c());
        return zrdVar;
    }
}

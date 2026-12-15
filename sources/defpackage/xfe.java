package defpackage;
public abstract class xfe implements Cloneable {
    public final vhe a;
    public vhe b;

    public xfe(vhe vheVar) {
        this.a = vheVar;
        if (!vheVar.m()) {
            this.b = (vhe) vheVar.d(4);
        } else {
            hi6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final vhe a() {
        boolean m = this.b.m();
        vhe vheVar = this.b;
        if (m) {
            vheVar.getClass();
            bqe.c.a(vheVar.getClass()).zzf(vheVar);
            vheVar.j();
            vheVar = this.b;
        }
        vheVar.getClass();
        if (vhe.c(vheVar, true)) {
            return vheVar;
        }
        throw new nte();
    }

    public final void b() {
        if (!this.b.m()) {
            vhe vheVar = (vhe) this.a.d(4);
            bqe.c.a(vheVar.getClass()).zzg(vheVar, this.b);
            this.b = vheVar;
        }
    }

    public final Object clone() {
        xfe xfeVar = (xfe) this.a.d(5);
        boolean m = this.b.m();
        vhe vheVar = this.b;
        if (m) {
            vheVar.getClass();
            bqe.c.a(vheVar.getClass()).zzf(vheVar);
            vheVar.j();
            vheVar = this.b;
        }
        xfeVar.b = vheVar;
        return xfeVar;
    }
}

package defpackage;
public abstract class zfe implements Cloneable {
    public final xhe a;
    public xhe b;

    public zfe(xhe xheVar) {
        this.a = xheVar;
        if (!xheVar.m()) {
            this.b = (xhe) xheVar.d(4);
        } else {
            ji6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final xhe a() {
        boolean m = this.b.m();
        xhe xheVar = this.b;
        if (m) {
            xheVar.getClass();
            dqe.c.a(xheVar.getClass()).zzf(xheVar);
            xheVar.j();
            xheVar = this.b;
        }
        xheVar.getClass();
        if (xhe.c(xheVar, true)) {
            return xheVar;
        }
        throw new pte();
    }

    public final void b() {
        if (!this.b.m()) {
            xhe xheVar = (xhe) this.a.d(4);
            dqe.c.a(xheVar.getClass()).zzg(xheVar, this.b);
            this.b = xheVar;
        }
    }

    public final Object clone() {
        zfe zfeVar = (zfe) this.a.d(5);
        boolean m = this.b.m();
        xhe xheVar = this.b;
        if (m) {
            xheVar.getClass();
            dqe.c.a(xheVar.getClass()).zzf(xheVar);
            xheVar.j();
            xheVar = this.b;
        }
        zfeVar.b = xheVar;
        return zfeVar;
    }
}

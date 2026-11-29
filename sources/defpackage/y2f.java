package defpackage;
public final class y2f implements x4f {
    public final qle a;
    public final m7f b;
    public final wse c;

    public y2f(m7f m7fVar, wse wseVar, qle qleVar) {
        this.b = m7fVar;
        wseVar.getClass();
        this.c = wseVar;
        this.a = qleVar;
    }

    @Override
    public final boolean a(Object obj) {
        this.c.getClass();
        ht2.u(obj);
        throw null;
    }

    @Override
    public final void b(Object obj) {
        this.b.getClass();
        ((nve) obj).zzb.e = false;
        this.c.getClass();
        ht2.u(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, uid uidVar) {
        nve nveVar = (nve) obj;
        if (nveVar.zzb == q7f.f) {
            nveVar.zzb = q7f.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void d(Object obj, ptd ptdVar) {
        this.c.getClass();
        ht2.u(obj);
        throw null;
    }

    @Override
    public final void e(nve nveVar, nve nveVar2) {
        f5f.h(this.b, nveVar, nveVar2);
    }

    @Override
    public final boolean f(nve nveVar, nve nveVar2) {
        this.b.getClass();
        if (!nveVar.zzb.equals(nveVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g(nve nveVar) {
        this.b.getClass();
        return nveVar.zzb.hashCode();
    }

    @Override
    public final Object zza() {
        return ((jve) ((nve) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        q7f q7fVar = ((nve) obj).zzb;
        int i = q7fVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < q7fVar.a; i3++) {
            i2 += lre.i(3, (sqe) q7fVar.c[i3]) + lre.s(2, q7fVar.b[i3] >>> 3) + (lre.t(8) << 1);
        }
        q7fVar.d = i2;
        return i2;
    }
}

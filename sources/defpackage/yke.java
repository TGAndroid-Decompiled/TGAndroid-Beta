package defpackage;
public final class yke implements ime {
    public final a3e a;
    public final ihd b;

    public yke(ihd ihdVar, a3e a3eVar) {
        rnd rndVar = j9e.a;
        this.b = ihdVar;
        this.a = a3eVar;
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, np6 np6Var) {
        kde kdeVar = (kde) obj;
        if (kdeVar.zzc == ppe.f) {
            kdeVar.zzc = ppe.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(kde kdeVar, kde kdeVar2) {
        if (!kdeVar.zzc.equals(kdeVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final int c(kde kdeVar) {
        return kdeVar.zzc.hashCode();
    }

    @Override
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int e(kde kdeVar) {
        ppe ppeVar = kdeVar.zzc;
        int i = ppeVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < ppeVar.a; i3++) {
                int b = k7e.b(ppeVar.b[i3] >>> 3) + k7e.b(16);
                int b2 = k7e.b(24);
                int j = ((h6e) ppeVar.c[i3]).j();
                i2 += (k7e.b(8) << 1) + b + ttb.g(j, j, b2);
            }
            ppeVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final void f(Object obj, gxd gxdVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final kde zze() {
        a3e a3eVar = this.a;
        if (a3eVar instanceof kde) {
            return (kde) ((kde) a3eVar).d(4);
        }
        mbe mbeVar = (mbe) ((kde) a3eVar).d(5);
        boolean m = mbeVar.b.m();
        kde kdeVar = mbeVar.b;
        if (!m) {
            return kdeVar;
        }
        kdeVar.getClass();
        qle.c.a(kdeVar.getClass()).zzf(kdeVar);
        kdeVar.j();
        return mbeVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        ppe ppeVar = ((kde) obj).zzc;
        if (ppeVar.e) {
            ppeVar.e = false;
        }
        rnd rndVar = j9e.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        wme.o(obj, obj2);
    }
}

package defpackage;
public final class zje implements jle {
    public final a2e a;
    public final jgd b;

    public zje(jgd jgdVar, a2e a2eVar) {
        rmd rmdVar = k8e.a;
        this.b = jgdVar;
        this.a = a2eVar;
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, vo6 vo6Var) {
        lce lceVar = (lce) obj;
        if (lceVar.zzc == qoe.f) {
            lceVar.zzc = qoe.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(lce lceVar, lce lceVar2) {
        if (!lceVar.zzc.equals(lceVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, ac9 ac9Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int d(lce lceVar) {
        return lceVar.zzc.hashCode();
    }

    @Override
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int f(lce lceVar) {
        qoe qoeVar = lceVar.zzc;
        int i = qoeVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < qoeVar.a; i3++) {
                int b = l6e.b(qoeVar.b[i3] >>> 3) + l6e.b(16);
                int b2 = l6e.b(24);
                int j = ((i5e) qoeVar.c[i3]).j();
                i2 += (l6e.b(8) << 1) + b + nsb.g(j, j, b2);
            }
            qoeVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final lce zze() {
        a2e a2eVar = this.a;
        if (a2eVar instanceof lce) {
            return (lce) ((lce) a2eVar).d(4);
        }
        nae naeVar = (nae) ((lce) a2eVar).d(5);
        boolean m = naeVar.b.m();
        lce lceVar = naeVar.b;
        if (!m) {
            return lceVar;
        }
        lceVar.getClass();
        rke.c.a(lceVar.getClass()).zzf(lceVar);
        lceVar.j();
        return naeVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        qoe qoeVar = ((lce) obj).zzc;
        if (qoeVar.e) {
            qoeVar.e = false;
        }
        rmd rmdVar = k8e.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        xle.o(obj, obj2);
    }
}

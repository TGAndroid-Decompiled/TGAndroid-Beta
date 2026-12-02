package defpackage;
public final class zke implements jme {
    public final b3e a;
    public final jhd b;

    public zke(jhd jhdVar, b3e b3eVar) {
        snd sndVar = k9e.a;
        this.b = jhdVar;
        this.a = b3eVar;
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, op6 op6Var) {
        lde ldeVar = (lde) obj;
        if (ldeVar.zzc == qpe.f) {
            ldeVar.zzc = qpe.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(lde ldeVar, lde ldeVar2) {
        if (!ldeVar.zzc.equals(ldeVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final int c(lde ldeVar) {
        return ldeVar.zzc.hashCode();
    }

    @Override
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int e(lde ldeVar) {
        qpe qpeVar = ldeVar.zzc;
        int i = qpeVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < qpeVar.a; i3++) {
                int b = l7e.b(qpeVar.b[i3] >>> 3) + l7e.b(16);
                int b2 = l7e.b(24);
                int j = ((i6e) qpeVar.c[i3]).j();
                i2 += (l7e.b(8) << 1) + b + utb.g(j, j, b2);
            }
            qpeVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final void f(Object obj, hxd hxdVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final lde zze() {
        b3e b3eVar = this.a;
        if (b3eVar instanceof lde) {
            return (lde) ((lde) b3eVar).d(4);
        }
        nbe nbeVar = (nbe) ((lde) b3eVar).d(5);
        boolean m = nbeVar.b.m();
        lde ldeVar = nbeVar.b;
        if (!m) {
            return ldeVar;
        }
        ldeVar.getClass();
        rle.c.a(ldeVar.getClass()).zzf(ldeVar);
        ldeVar.j();
        return nbeVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        qpe qpeVar = ((lde) obj).zzc;
        if (qpeVar.e) {
            qpeVar.e = false;
        }
        snd sndVar = k9e.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        xme.o(obj, obj2);
    }
}

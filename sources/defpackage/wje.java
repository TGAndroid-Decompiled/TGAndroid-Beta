package defpackage;
public final class wje implements gle {
    public final x1e a;
    public final ggd b;

    public wje(ggd ggdVar, x1e x1eVar) {
        omd omdVar = h8e.a;
        this.b = ggdVar;
        this.a = x1eVar;
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, uo6 uo6Var) {
        ice iceVar = (ice) obj;
        if (iceVar.zzc == noe.f) {
            iceVar.zzc = noe.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(ice iceVar, ice iceVar2) {
        if (!iceVar.zzc.equals(iceVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, xb9 xb9Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int d(ice iceVar) {
        return iceVar.zzc.hashCode();
    }

    @Override
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int f(ice iceVar) {
        noe noeVar = iceVar.zzc;
        int i = noeVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < noeVar.a; i3++) {
                int b = i6e.b(noeVar.b[i3] >>> 3) + i6e.b(16);
                int b2 = i6e.b(24);
                int j = ((f5e) noeVar.c[i3]).j();
                i2 += (i6e.b(8) << 1) + b + ksb.g(j, j, b2);
            }
            noeVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final ice zze() {
        x1e x1eVar = this.a;
        if (x1eVar instanceof ice) {
            return (ice) ((ice) x1eVar).d(4);
        }
        kae kaeVar = (kae) ((ice) x1eVar).d(5);
        boolean m = kaeVar.b.m();
        ice iceVar = kaeVar.b;
        if (!m) {
            return iceVar;
        }
        iceVar.getClass();
        oke.c.a(iceVar.getClass()).zzf(iceVar);
        iceVar.j();
        return kaeVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        noe noeVar = ((ice) obj).zzc;
        if (noeVar.e) {
            noeVar.e = false;
        }
        omd omdVar = h8e.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        ule.o(obj, obj2);
    }
}

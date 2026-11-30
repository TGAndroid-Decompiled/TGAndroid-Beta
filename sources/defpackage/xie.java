package defpackage;
public final class xie implements hke {
    public final y0e a;
    public final gfd b;

    public xie(gfd gfdVar, y0e y0eVar) {
        old oldVar = h7e.a;
        this.b = gfdVar;
        this.a = y0eVar;
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, xn6 xn6Var) {
        jbe jbeVar = (jbe) obj;
        if (jbeVar.zzc == one.f) {
            jbeVar.zzc = one.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(jbe jbeVar, jbe jbeVar2) {
        if (!jbeVar.zzc.equals(jbeVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final int c(jbe jbeVar) {
        return jbeVar.zzc.hashCode();
    }

    @Override
    public final boolean d(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void e(Object obj, eb9 eb9Var) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int f(jbe jbeVar) {
        one oneVar = jbeVar.zzc;
        int i = oneVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < oneVar.a; i3++) {
                int b = i5e.b(oneVar.b[i3] >>> 3) + i5e.b(16);
                int b2 = i5e.b(24);
                int j = ((f4e) oneVar.c[i3]).j();
                i2 += (i5e.b(8) << 1) + b + irb.g(j, j, b2);
            }
            oneVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final jbe zze() {
        y0e y0eVar = this.a;
        if (y0eVar instanceof jbe) {
            return (jbe) ((jbe) y0eVar).d(4);
        }
        l9e l9eVar = (l9e) ((jbe) y0eVar).d(5);
        boolean m = l9eVar.b.m();
        jbe jbeVar = l9eVar.b;
        if (!m) {
            return jbeVar;
        }
        jbeVar.getClass();
        pje.c.a(jbeVar.getClass()).zzf(jbeVar);
        jbeVar.j();
        return l9eVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        one oneVar = ((jbe) obj).zzc;
        if (oneVar.e) {
            oneVar.e = false;
        }
        old oldVar = h7e.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        vke.o(obj, obj2);
    }
}

package defpackage;
public final class zkf implements xmf {
    public final r3f a;
    public final mpf b;
    public final xaf c;

    public zkf(mpf mpfVar, xaf xafVar, r3f r3fVar) {
        this.b = mpfVar;
        xafVar.getClass();
        this.c = xafVar;
        this.a = r3fVar;
    }

    @Override
    public final boolean a(Object obj) {
        this.c.getClass();
        xv2.u(obj);
        throw null;
    }

    @Override
    public final void b(Object obj) {
        this.b.getClass();
        ((odf) obj).zzb.e = false;
        this.c.getClass();
        xv2.u(obj);
        throw null;
    }

    @Override
    public final void c(Object obj, l2f l2fVar) {
        this.c.getClass();
        xv2.u(obj);
        throw null;
    }

    @Override
    public final void d(Object obj, byte[] bArr, int i, int i2, y0e y0eVar) {
        odf odfVar = (odf) obj;
        if (odfVar.zzb == qpf.f) {
            odfVar.zzb = qpf.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void e(odf odfVar, odf odfVar2) {
        fnf.h(this.b, odfVar, odfVar2);
    }

    @Override
    public final boolean f(odf odfVar, odf odfVar2) {
        this.b.getClass();
        if (!odfVar.zzb.equals(odfVar2.zzb)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g(odf odfVar) {
        this.b.getClass();
        return odfVar.zzb.hashCode();
    }

    @Override
    public final Object zza() {
        return ((kdf) ((odf) this.a).d(5)).e();
    }

    @Override
    public final int zzb(Object obj) {
        this.b.getClass();
        qpf qpfVar = ((odf) obj).zzb;
        int i = qpfVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < qpfVar.a; i3++) {
            i2 += m9f.i(3, (t8f) qpfVar.c[i3]) + m9f.s(2, qpfVar.b[i3] >>> 3) + (m9f.t(8) << 1);
        }
        qpfVar.d = i2;
        return i2;
    }
}

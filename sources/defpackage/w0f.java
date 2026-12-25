package defpackage;
public final class w0f implements g2f {
    public final zie a;
    public final i6d b;

    public w0f(i6d i6dVar, zie zieVar) {
        uud uudVar = ipe.a;
        this.b = i6dVar;
        this.a = zieVar;
    }

    @Override
    public final void a(Object obj, mkd mkdVar) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void b(Object obj, byte[] bArr, int i, int i2, az6 az6Var) {
        jte jteVar = (jte) obj;
        if (jteVar.zzc == n5f.f) {
            jteVar.zzc = n5f.b();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean c(jte jteVar, jte jteVar2) {
        if (!jteVar.zzc.equals(jteVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final int d(jte jteVar) {
        return jteVar.zzc.hashCode();
    }

    @Override
    public final boolean e(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final int f(jte jteVar) {
        n5f n5fVar = jteVar.zzc;
        int i = n5fVar.d;
        if (i == -1) {
            int i2 = 0;
            for (int i3 = 0; i3 < n5fVar.a; i3++) {
                int b = jne.b(n5fVar.b[i3] >>> 3) + jne.b(16);
                int b2 = jne.b(24);
                int h = ((gme) n5fVar.c[i3]).h();
                i2 += (jne.b(8) << 1) + b + u9e.d(h, h, b2);
            }
            n5fVar.d = i2;
            return i2;
        }
        return i;
    }

    @Override
    public final jte zze() {
        zie zieVar = this.a;
        if (zieVar instanceof jte) {
            return (jte) ((jte) zieVar).d(4);
        }
        lre lreVar = (lre) ((jte) zieVar).d(5);
        boolean m = lreVar.b.m();
        jte jteVar = lreVar.b;
        if (!m) {
            return jteVar;
        }
        jteVar.getClass();
        o1f.c.a(jteVar.getClass()).zzf(jteVar);
        jteVar.j();
        return lreVar.b;
    }

    @Override
    public final void zzf(Object obj) {
        this.b.getClass();
        n5f n5fVar = ((jte) obj).zzc;
        if (n5fVar.e) {
            n5fVar.e = false;
        }
        uud uudVar = ipe.a;
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        u2f.o(obj, obj2);
    }
}

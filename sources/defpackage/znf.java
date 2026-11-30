package defpackage;
public final class znf implements gof {
    public final wkf a;
    public final qof b;

    public znf(qof qofVar, bmf bmfVar, wkf wkfVar) {
        this.b = qofVar;
        this.a = wkfVar;
    }

    @Override
    public final void a(Object obj) {
        this.b.getClass();
        pof pofVar = ((imf) obj).zzc;
        if (pofVar.d) {
            pofVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override
    public final boolean b(imf imfVar, imf imfVar2) {
        this.b.getClass();
        if (!imfVar.zzc.equals(imfVar2.zzc)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        hof.o(this.b, obj, obj2);
    }

    @Override
    public final int d(imf imfVar) {
        this.b.getClass();
        pof pofVar = imfVar.zzc;
        int i = pofVar.c;
        if (i == -1) {
            pofVar.c = 0;
            return 0;
        }
        return i;
    }

    @Override
    public final int e(imf imfVar) {
        this.b.getClass();
        imfVar.zzc.getClass();
        return 506991;
    }

    @Override
    public final boolean f(Object obj) {
        ks2.u(obj);
        throw null;
    }

    @Override
    public final void g(Object obj, ltd ltdVar) {
        ks2.u(obj);
        throw null;
    }

    @Override
    public final imf zzc() {
        wkf wkfVar = this.a;
        if (wkfVar instanceof imf) {
            return (imf) ((imf) wkfVar).h(4, null);
        }
        return ((hmf) ((imf) wkfVar).h(5, null)).b();
    }
}

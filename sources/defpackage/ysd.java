package defpackage;
public final class ysd extends gaf {
    @Override
    public final ssd a(zxd zxdVar) {
        ssd ssdVar;
        ssd ssdVar2 = ssd.d;
        synchronized (zxdVar) {
            ssdVar = zxdVar.b;
            if (ssdVar != ssdVar2) {
                zxdVar.b = ssdVar2;
            }
        }
        return ssdVar;
    }

    @Override
    public final atd b(zxd zxdVar) {
        atd atdVar;
        atd atdVar2 = atd.c;
        synchronized (zxdVar) {
            atdVar = zxdVar.c;
            if (atdVar != atdVar2) {
                zxdVar.c = atdVar2;
            }
        }
        return atdVar;
    }

    @Override
    public final void c(atd atdVar, atd atdVar2) {
        atdVar.b = atdVar2;
    }

    @Override
    public final void d(atd atdVar, Thread thread) {
        atdVar.a = thread;
    }

    @Override
    public final boolean e(zxd zxdVar, ssd ssdVar, ssd ssdVar2) {
        synchronized (zxdVar) {
            if (zxdVar.b == ssdVar) {
                zxdVar.b = ssdVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(gtd gtdVar, Object obj, Object obj2) {
        synchronized (gtdVar) {
            if (gtdVar.a == obj) {
                gtdVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(gtd gtdVar, atd atdVar, atd atdVar2) {
        synchronized (gtdVar) {
            if (gtdVar.c == atdVar) {
                gtdVar.c = atdVar2;
                return true;
            }
            return false;
        }
    }
}

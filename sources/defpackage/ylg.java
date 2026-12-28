package defpackage;
public final class ylg extends i4i {
    @Override
    public final slg a(wqg wqgVar) {
        slg slgVar;
        slg slgVar2 = slg.d;
        synchronized (wqgVar) {
            slgVar = wqgVar.b;
            if (slgVar != slgVar2) {
                wqgVar.b = slgVar2;
            }
        }
        return slgVar;
    }

    @Override
    public final amg b(wqg wqgVar) {
        amg amgVar;
        amg amgVar2 = amg.c;
        synchronized (wqgVar) {
            amgVar = wqgVar.c;
            if (amgVar != amgVar2) {
                wqgVar.c = amgVar2;
            }
        }
        return amgVar;
    }

    @Override
    public final void c(amg amgVar, amg amgVar2) {
        amgVar.b = amgVar2;
    }

    @Override
    public final void d(amg amgVar, Thread thread) {
        amgVar.a = thread;
    }

    @Override
    public final boolean e(wqg wqgVar, slg slgVar, slg slgVar2) {
        synchronized (wqgVar) {
            if (wqgVar.b == slgVar) {
                wqgVar.b = slgVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(gmg gmgVar, Object obj, Object obj2) {
        synchronized (gmgVar) {
            if (gmgVar.a == obj) {
                gmgVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(gmg gmgVar, amg amgVar, amg amgVar2) {
        synchronized (gmgVar) {
            if (gmgVar.c == amgVar) {
                gmgVar.c = amgVar2;
                return true;
            }
            return false;
        }
    }
}

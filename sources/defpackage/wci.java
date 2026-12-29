package defpackage;
public abstract class wci {
    public jhi a(phi phiVar) {
        jhi jhiVar;
        jhi jhiVar2 = jhi.d;
        synchronized (phiVar) {
            jhiVar = phiVar.b;
            if (jhiVar != jhiVar2) {
                phiVar.b = jhiVar2;
            }
        }
        return jhiVar;
    }

    public nhi b(phi phiVar) {
        nhi nhiVar;
        nhi nhiVar2 = nhi.c;
        synchronized (phiVar) {
            nhiVar = phiVar.c;
            if (nhiVar != nhiVar2) {
                phiVar.c = nhiVar2;
            }
        }
        return nhiVar;
    }

    public void c(nhi nhiVar, nhi nhiVar2) {
        nhiVar.b = nhiVar2;
    }

    public void d(nhi nhiVar, Thread thread) {
        nhiVar.a = thread;
    }

    public boolean e(phi phiVar, jhi jhiVar, jhi jhiVar2) {
        synchronized (phiVar) {
            if (phiVar.b == jhiVar) {
                phiVar.b = jhiVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(phi phiVar, Object obj, Object obj2) {
        synchronized (phiVar) {
            if (phiVar.a == obj) {
                phiVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(phi phiVar, nhi nhiVar, nhi nhiVar2) {
        synchronized (phiVar) {
            if (phiVar.c == nhiVar) {
                phiVar.c = nhiVar2;
                return true;
            }
            return false;
        }
    }
}

package defpackage;
public final class y2e extends jkf {
    @Override
    public final s2e a(w7e w7eVar) {
        s2e s2eVar;
        s2e s2eVar2 = s2e.d;
        synchronized (w7eVar) {
            s2eVar = w7eVar.b;
            if (s2eVar != s2eVar2) {
                w7eVar.b = s2eVar2;
            }
        }
        return s2eVar;
    }

    @Override
    public final a3e b(w7e w7eVar) {
        a3e a3eVar;
        a3e a3eVar2 = a3e.c;
        synchronized (w7eVar) {
            a3eVar = w7eVar.c;
            if (a3eVar != a3eVar2) {
                w7eVar.c = a3eVar2;
            }
        }
        return a3eVar;
    }

    @Override
    public final void c(a3e a3eVar, a3e a3eVar2) {
        a3eVar.b = a3eVar2;
    }

    @Override
    public final void d(a3e a3eVar, Thread thread) {
        a3eVar.a = thread;
    }

    @Override
    public final boolean e(w7e w7eVar, s2e s2eVar, s2e s2eVar2) {
        synchronized (w7eVar) {
            if (w7eVar.b == s2eVar) {
                w7eVar.b = s2eVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(g3e g3eVar, Object obj, Object obj2) {
        synchronized (g3eVar) {
            if (g3eVar.a == obj) {
                g3eVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(g3e g3eVar, a3e a3eVar, a3e a3eVar2) {
        synchronized (g3eVar) {
            if (g3eVar.c == a3eVar) {
                g3eVar.c = a3eVar2;
                return true;
            }
            return false;
        }
    }
}

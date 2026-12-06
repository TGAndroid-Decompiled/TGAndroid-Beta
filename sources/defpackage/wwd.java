package defpackage;
public final class wwd extends jef {
    @Override
    public final qwd a(w1e w1eVar) {
        qwd qwdVar;
        qwd qwdVar2 = qwd.d;
        synchronized (w1eVar) {
            qwdVar = w1eVar.b;
            if (qwdVar != qwdVar2) {
                w1eVar.b = qwdVar2;
            }
        }
        return qwdVar;
    }

    @Override
    public final ywd b(w1e w1eVar) {
        ywd ywdVar;
        ywd ywdVar2 = ywd.c;
        synchronized (w1eVar) {
            ywdVar = w1eVar.c;
            if (ywdVar != ywdVar2) {
                w1eVar.c = ywdVar2;
            }
        }
        return ywdVar;
    }

    @Override
    public final void c(ywd ywdVar, ywd ywdVar2) {
        ywdVar.b = ywdVar2;
    }

    @Override
    public final void d(ywd ywdVar, Thread thread) {
        ywdVar.a = thread;
    }

    @Override
    public final boolean e(w1e w1eVar, qwd qwdVar, qwd qwdVar2) {
        synchronized (w1eVar) {
            if (w1eVar.b == qwdVar) {
                w1eVar.b = qwdVar2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean f(exd exdVar, Object obj, Object obj2) {
        synchronized (exdVar) {
            if (exdVar.a == obj) {
                exdVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    @Override
    public final boolean g(exd exdVar, ywd ywdVar, ywd ywdVar2) {
        synchronized (exdVar) {
            if (exdVar.c == ywdVar) {
                exdVar.c = ywdVar2;
                return true;
            }
            return false;
        }
    }
}

package defpackage;
public abstract class xyf {
    public b4g a(h4g h4gVar) {
        b4g b4gVar;
        b4g b4gVar2 = b4g.d;
        synchronized (h4gVar) {
            b4gVar = h4gVar.b;
            if (b4gVar != b4gVar2) {
                h4gVar.b = b4gVar2;
            }
        }
        return b4gVar;
    }

    public f4g b(h4g h4gVar) {
        f4g f4gVar;
        f4g f4gVar2 = f4g.c;
        synchronized (h4gVar) {
            f4gVar = h4gVar.c;
            if (f4gVar != f4gVar2) {
                h4gVar.c = f4gVar2;
            }
        }
        return f4gVar;
    }

    public void c(f4g f4gVar, f4g f4gVar2) {
        f4gVar.b = f4gVar2;
    }

    public void d(f4g f4gVar, Thread thread) {
        f4gVar.a = thread;
    }

    public boolean e(h4g h4gVar, b4g b4gVar, b4g b4gVar2) {
        synchronized (h4gVar) {
            if (h4gVar.b == b4gVar) {
                h4gVar.b = b4gVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(h4g h4gVar, Object obj, Object obj2) {
        synchronized (h4gVar) {
            if (h4gVar.a == obj) {
                h4gVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(h4g h4gVar, f4g f4gVar, f4g f4gVar2) {
        synchronized (h4gVar) {
            if (h4gVar.c == f4gVar) {
                h4gVar.c = f4gVar2;
                return true;
            }
            return false;
        }
    }
}

package defpackage;
public abstract class yrf {
    public void a(ypf ypfVar, ypf ypfVar2) {
        ypfVar.b = ypfVar2;
    }

    public void b(ypf ypfVar, Thread thread) {
        ypfVar.a = thread;
    }

    public boolean c(zuf zufVar, g2f g2fVar, g2f g2fVar2) {
        synchronized (zufVar) {
            if (zufVar.b == g2fVar) {
                zufVar.b = g2fVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(zuf zufVar, Object obj, Object obj2) {
        synchronized (zufVar) {
            if (zufVar.a == obj) {
                zufVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(zuf zufVar, ypf ypfVar, ypf ypfVar2) {
        synchronized (zufVar) {
            if (zufVar.c == ypfVar) {
                zufVar.c = ypfVar2;
                return true;
            }
            return false;
        }
    }
}

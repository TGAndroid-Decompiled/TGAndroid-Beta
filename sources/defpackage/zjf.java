package defpackage;
public abstract class zjf {
    public vqf a(brf brfVar) {
        vqf vqfVar;
        vqf vqfVar2 = vqf.d;
        synchronized (brfVar) {
            vqfVar = brfVar.b;
            if (vqfVar != vqfVar2) {
                brfVar.b = vqfVar2;
            }
        }
        return vqfVar;
    }

    public zqf b(brf brfVar) {
        zqf zqfVar;
        zqf zqfVar2 = zqf.c;
        synchronized (brfVar) {
            zqfVar = brfVar.c;
            if (zqfVar != zqfVar2) {
                brfVar.c = zqfVar2;
            }
        }
        return zqfVar;
    }

    public void c(zqf zqfVar, zqf zqfVar2) {
        zqfVar.b = zqfVar2;
    }

    public void d(zqf zqfVar, Thread thread) {
        zqfVar.a = thread;
    }

    public boolean e(brf brfVar, vqf vqfVar, vqf vqfVar2) {
        synchronized (brfVar) {
            if (brfVar.b == vqfVar) {
                brfVar.b = vqfVar2;
                return true;
            }
            return false;
        }
    }

    public boolean f(brf brfVar, Object obj, Object obj2) {
        synchronized (brfVar) {
            if (brfVar.a == obj) {
                brfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean g(brf brfVar, zqf zqfVar, zqf zqfVar2) {
        synchronized (brfVar) {
            if (brfVar.c == zqfVar) {
                brfVar.c = zqfVar2;
                return true;
            }
            return false;
        }
    }
}

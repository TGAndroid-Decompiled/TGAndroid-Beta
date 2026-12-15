package defpackage;
public abstract class x74 extends g03 {
    public static final int f = 0;
    public long c;
    public boolean d;
    public kt e;

    public final void f(boolean z) {
        long j;
        long j2 = this.c;
        if (z) {
            j = 4294967296L;
        } else {
            j = 1;
        }
        long j3 = j2 - j;
        this.c = j3;
        if (j3 <= 0 && this.d) {
            shutdown();
        }
    }

    public final void g(boolean z) {
        long j;
        long j2 = this.c;
        if (z) {
            j = 4294967296L;
        } else {
            j = 1;
        }
        this.c = j + j2;
        if (!z) {
            this.d = true;
        }
    }

    public abstract long h();

    public final boolean i() {
        Object removeFirst;
        kt ktVar = this.e;
        if (ktVar == null) {
            return false;
        }
        if (ktVar.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = ktVar.removeFirst();
        }
        zr3 zr3Var = (zr3) removeFirst;
        if (zr3Var == null) {
            return false;
        }
        zr3Var.run();
        return true;
    }

    public abstract void shutdown();
}

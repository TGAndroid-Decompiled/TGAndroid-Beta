package defpackage;
public abstract class y74 implements Runnable, Comparable, bs3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public y74(long j) {
        this.a = j;
    }

    public final e1c b() {
        Object obj = this._heap;
        if (obj instanceof e1c) {
            return (e1c) obj;
        }
        return null;
    }

    public final int c(long j, z74 z74Var, a84 a84Var) {
        y74 y74Var;
        boolean z;
        synchronized (this) {
            if (this._heap == jod.a) {
                return 2;
            }
            synchronized (z74Var) {
                y74[] y74VarArr = z74Var.a;
                if (y74VarArr != null) {
                    y74Var = y74VarArr[0];
                } else {
                    y74Var = null;
                }
                int i = a84.s;
                if (cy.a.getIntVolatile(a84Var, a84.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (y74Var == null) {
                    z74Var.c = j;
                } else {
                    long j2 = y74Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = z74Var.c;
                    if (j - j3 > 0) {
                        z74Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                z74Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((y74) obj).a) > 0L ? 1 : ((this.a - ((y74) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(z74 z74Var) {
        if (this._heap != jod.a) {
            this._heap = z74Var;
        } else {
            ei6.j("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        z74 z74Var;
        synchronized (this) {
            Object obj = this._heap;
            vk9 vk9Var = jod.a;
            if (obj == vk9Var) {
                return;
            }
            if (obj instanceof z74) {
                z74Var = (z74) obj;
            } else {
                z74Var = null;
            }
            if (z74Var != null) {
                z74Var.c(this);
            }
            this._heap = vk9Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}

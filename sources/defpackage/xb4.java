package defpackage;
public abstract class xb4 implements Runnable, Comparable, uv3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public xb4(long j) {
        this.a = j;
    }

    public final avd b() {
        Object obj = this._heap;
        if (obj instanceof avd) {
            return (avd) obj;
        }
        return null;
    }

    public final int c(long j, yb4 yb4Var, zb4 zb4Var) {
        xb4 xb4Var;
        boolean z;
        synchronized (this) {
            if (this._heap == alf.a) {
                return 2;
            }
            synchronized (yb4Var) {
                xb4[] xb4VarArr = yb4Var.a;
                if (xb4VarArr != null) {
                    xb4Var = xb4VarArr[0];
                } else {
                    xb4Var = null;
                }
                int i = zb4.s;
                if (cz.a.getIntVolatile(zb4Var, zb4.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (xb4Var == null) {
                    yb4Var.c = j;
                } else {
                    long j2 = xb4Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = yb4Var.c;
                    if (j - j3 > 0) {
                        yb4Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                yb4Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((xb4) obj).a) > 0L ? 1 : ((this.a - ((xb4) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(yb4 yb4Var) {
        if (this._heap != alf.a) {
            this._heap = yb4Var;
        } else {
            po6.j("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        yb4 yb4Var;
        synchronized (this) {
            Object obj = this._heap;
            dy2 dy2Var = alf.a;
            if (obj == dy2Var) {
                return;
            }
            if (obj instanceof yb4) {
                yb4Var = (yb4) obj;
            } else {
                yb4Var = null;
            }
            if (yb4Var != null) {
                yb4Var.c(this);
            }
            this._heap = dy2Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}

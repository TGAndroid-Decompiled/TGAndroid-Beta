package defpackage;
public abstract class xa4 implements Runnable, Comparable, tu3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public xa4(long j) {
        this.a = j;
    }

    public final u9c b() {
        Object obj = this._heap;
        if (obj instanceof u9c) {
            return (u9c) obj;
        }
        return null;
    }

    public final int c(long j, ya4 ya4Var, za4 za4Var) {
        xa4 xa4Var;
        boolean z;
        synchronized (this) {
            if (this._heap == czd.a) {
                return 2;
            }
            synchronized (ya4Var) {
                xa4[] xa4VarArr = ya4Var.a;
                if (xa4VarArr != null) {
                    xa4Var = xa4VarArr[0];
                } else {
                    xa4Var = null;
                }
                int i = za4.s;
                if (ey.a.getIntVolatile(za4Var, za4.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (xa4Var == null) {
                    ya4Var.c = j;
                } else {
                    long j2 = xa4Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = ya4Var.c;
                    if (j - j3 > 0) {
                        ya4Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                ya4Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((xa4) obj).a) > 0L ? 1 : ((this.a - ((xa4) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(ya4 ya4Var) {
        if (this._heap != czd.a) {
            this._heap = ya4Var;
        } else {
            nn6.k("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        ya4 ya4Var;
        synchronized (this) {
            Object obj = this._heap;
            cv3 cv3Var = czd.a;
            if (obj == cv3Var) {
                return;
            }
            if (obj instanceof ya4) {
                ya4Var = (ya4) obj;
            } else {
                ya4Var = null;
            }
            if (ya4Var != null) {
                ya4Var.c(this);
            }
            this._heap = cv3Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}

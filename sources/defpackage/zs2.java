package defpackage;

import java.util.List;
public final class zs2 implements uda {
    public final se9 a;
    public long b;

    public zs2(List list, List list2) {
        boolean z;
        fs5 p = is5.p();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        for (int i = 0; i < list.size(); i++) {
            p.c(new ys2((uda) list.get(i), (List) list2.get(i)));
        }
        this.a = p.f();
        this.b = -9223372036854775807L;
    }

    @Override
    public final long e() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            se9 se9Var = this.a;
            if (i >= se9Var.d) {
                break;
            }
            long e = ((ys2) se9Var.get(i)).a.e();
            if (e != Long.MIN_VALUE) {
                j = Math.min(j, e);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override
    public final boolean f() {
        int i = 0;
        while (true) {
            se9 se9Var = this.a;
            if (i >= se9Var.d) {
                return false;
            }
            if (((ys2) se9Var.get(i)).a.f()) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final boolean r(we6 we6Var) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        do {
            long e = e();
            if (e == Long.MIN_VALUE) {
                return z3;
            }
            int i = 0;
            z = false;
            while (true) {
                se9 se9Var = this.a;
                if (i < se9Var.d) {
                    long e2 = ((ys2) se9Var.get(i)).a.e();
                    if (e2 != Long.MIN_VALUE && e2 <= we6Var.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (e2 == e || z2) {
                        z |= ((ys2) se9Var.get(i)).a.r(we6Var);
                    }
                    i++;
                } else {
                    z3 |= z;
                }
            }
        } while (z);
        return z3;
    }

    @Override
    public final long s() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            se9 se9Var = this.a;
            if (i >= se9Var.d) {
                break;
            }
            ys2 ys2Var = (ys2) se9Var.get(i);
            long s = ys2Var.a.s();
            is5 is5Var = ys2Var.b;
            if ((is5Var.contains(1) || is5Var.contains(2) || is5Var.contains(4)) && s != Long.MIN_VALUE) {
                j = Math.min(j, s);
            }
            if (s != Long.MIN_VALUE) {
                j2 = Math.min(j2, s);
            }
            i++;
        }
        if (j != Long.MAX_VALUE) {
            this.b = j;
            return j;
        } else if (j2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        } else {
            long j3 = this.b;
            if (j3 != -9223372036854775807L) {
                return j3;
            }
            return j2;
        }
    }

    @Override
    public final void u(long j) {
        int i = 0;
        while (true) {
            se9 se9Var = this.a;
            if (i < se9Var.d) {
                ((ys2) se9Var.get(i)).u(j);
                i++;
            } else {
                return;
            }
        }
    }
}

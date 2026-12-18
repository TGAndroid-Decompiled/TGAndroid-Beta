package defpackage;

import java.util.List;
public final class zu2 implements ipa {
    public final hp9 a;
    public long b;

    public zu2(List list, List list2) {
        boolean z;
        sz5 p = uz5.p();
        if (list.size() == list2.size()) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        for (int i = 0; i < list.size(); i++) {
            p.c(new yu2((ipa) list.get(i), (List) list2.get(i)));
        }
        this.a = p.g();
        this.b = -9223372036854775807L;
    }

    @Override
    public final boolean f() {
        int i = 0;
        while (true) {
            hp9 hp9Var = this.a;
            if (i >= hp9Var.d) {
                return false;
            }
            if (((yu2) hp9Var.get(i)).a.f()) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final long i() {
        int i = 0;
        long j = Long.MAX_VALUE;
        while (true) {
            hp9 hp9Var = this.a;
            if (i >= hp9Var.d) {
                break;
            }
            long i2 = ((yu2) hp9Var.get(i)).a.i();
            if (i2 != Long.MIN_VALUE) {
                j = Math.min(j, i2);
            }
            i++;
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override
    public final boolean u(wm6 wm6Var) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        do {
            long i = i();
            if (i == Long.MIN_VALUE) {
                return z3;
            }
            int i2 = 0;
            z = false;
            while (true) {
                hp9 hp9Var = this.a;
                if (i2 < hp9Var.d) {
                    long i3 = ((yu2) hp9Var.get(i2)).a.i();
                    if (i3 != Long.MIN_VALUE && i3 <= wm6Var.a) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i3 == i || z2) {
                        z |= ((yu2) hp9Var.get(i2)).a.u(wm6Var);
                    }
                    i2++;
                } else {
                    z3 |= z;
                }
            }
        } while (z);
        return z3;
    }

    @Override
    public final long v() {
        int i = 0;
        long j = Long.MAX_VALUE;
        long j2 = Long.MAX_VALUE;
        while (true) {
            hp9 hp9Var = this.a;
            if (i >= hp9Var.d) {
                break;
            }
            yu2 yu2Var = (yu2) hp9Var.get(i);
            long v = yu2Var.a.v();
            uz5 uz5Var = yu2Var.b;
            if ((uz5Var.contains(1) || uz5Var.contains(2) || uz5Var.contains(4)) && v != Long.MIN_VALUE) {
                j = Math.min(j, v);
            }
            if (v != Long.MIN_VALUE) {
                j2 = Math.min(j2, v);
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
    public final void w(long j) {
        int i = 0;
        while (true) {
            hp9 hp9Var = this.a;
            if (i < hp9Var.d) {
                ((yu2) hp9Var.get(i)).w(j);
                i++;
            } else {
                return;
            }
        }
    }
}

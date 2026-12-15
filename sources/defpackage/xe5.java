package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xe5 extends rte {
    public final sf5 a;

    public xe5(sf5 sf5Var) {
        this.a = sf5Var;
    }

    @Override
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override
    public final boolean b(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        sf5 sf5Var = this.a;
        nf5 nf5Var = sf5Var.E1;
        int i8 = nf5Var.x;
        if (i8 >= 0) {
            if (i == sf5Var.S4) {
                if (i2 != i8) {
                    if (i2 != i8) {
                        return false;
                    }
                }
                return true;
            } else if (i2 == i8) {
                return false;
            }
        }
        int i9 = nf5Var.y;
        if (i9 >= 0) {
            if (i == sf5Var.f5) {
                if (i2 != i9) {
                    if (i2 != i9) {
                        return false;
                    }
                }
                return true;
            } else if (i2 == i9) {
                return false;
            }
        }
        int i10 = nf5Var.E;
        if (i10 >= 0) {
            if (i == sf5Var.g5) {
                if (i2 != i10) {
                    if (i2 != i10) {
                        return false;
                    }
                }
                return true;
            } else if (i2 == i10) {
                return false;
            }
        }
        int i11 = nf5Var.L;
        if (i11 >= 0) {
            if (i == sf5Var.R4) {
                if (i2 != i11) {
                    if (i2 != i11) {
                        return false;
                    }
                }
                return true;
            } else if (i2 == i11) {
                return false;
            }
        }
        int i12 = nf5Var.K;
        if (i12 >= 0) {
            if (i == sf5Var.e5) {
                if (i2 != i12) {
                    if (i2 != i12) {
                        return false;
                    }
                }
                return true;
            } else if (i2 == i12) {
                return false;
            }
        }
        int i13 = nf5Var.J;
        if (i13 < 0 || i13 != i2 || i != sf5Var.d5) {
            int i14 = sf5Var.y2 - 1;
            int i15 = nf5Var.G - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else if (i2 != i15) {
                if (i2 >= nf5Var.H && i2 < nf5Var.I && i >= (i7 = sf5Var.b5) && i < sf5Var.c5) {
                    return ((af2) sf5Var.u2.get(i - i7)).equals((af2) sf5Var.f2.get(i2 - nf5Var.H));
                }
                if (i2 >= nf5Var.d && i2 < nf5Var.e && i >= (i6 = sf5Var.T4) && i < sf5Var.U4) {
                    TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sf5Var.t2.get(i - i6);
                    if (xa7.C1(groupCallParticipant.peer) == xa7.C1(((TLRPC.GroupCallParticipant) sf5Var.P2.g.get(i2 - nf5Var.d)).peer)) {
                        if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (i2 >= nf5Var.f && i2 < nf5Var.h && i >= (i5 = sf5Var.V4) && i < sf5Var.W4) {
                    return ((Long) sf5Var.v2.get(i - i5)).equals((Long) sf5Var.P2.j.get(i2 - nf5Var.f));
                } else {
                    if (i2 >= nf5Var.n && i2 < nf5Var.r && i >= (i4 = sf5Var.X4) && i < sf5Var.Y4) {
                        return ((Long) sf5Var.w2.get(i - i4)).equals((Long) sf5Var.P2.m.get(i2 - nf5Var.n));
                    }
                    if (i2 >= nf5Var.s && i2 < nf5Var.w && i >= (i3 = sf5Var.Z4) && i < sf5Var.a5) {
                        return ((Long) sf5Var.x2.get(i - i3)).equals((Long) sf5Var.P2.l.get(i2 - nf5Var.s));
                    }
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override
    public final int c() {
        return this.a.E1.G;
    }

    @Override
    public final int d() {
        return this.a.y2;
    }
}

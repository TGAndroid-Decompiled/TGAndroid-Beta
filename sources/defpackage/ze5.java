package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ze5 extends bue {
    public final uf5 a;

    public ze5(uf5 uf5Var) {
        this.a = uf5Var;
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
        uf5 uf5Var = this.a;
        pf5 pf5Var = uf5Var.E1;
        int i8 = pf5Var.x;
        if (i8 >= 0) {
            if (i == uf5Var.S4) {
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
        int i9 = pf5Var.y;
        if (i9 >= 0) {
            if (i == uf5Var.f5) {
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
        int i10 = pf5Var.E;
        if (i10 >= 0) {
            if (i == uf5Var.g5) {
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
        int i11 = pf5Var.L;
        if (i11 >= 0) {
            if (i == uf5Var.R4) {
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
        int i12 = pf5Var.K;
        if (i12 >= 0) {
            if (i == uf5Var.e5) {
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
        int i13 = pf5Var.J;
        if (i13 < 0 || i13 != i2 || i != uf5Var.d5) {
            int i14 = uf5Var.y2 - 1;
            int i15 = pf5Var.G - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else if (i2 != i15) {
                if (i2 >= pf5Var.H && i2 < pf5Var.I && i >= (i7 = uf5Var.b5) && i < uf5Var.c5) {
                    return ((af2) uf5Var.u2.get(i - i7)).equals((af2) uf5Var.f2.get(i2 - pf5Var.H));
                }
                if (i2 >= pf5Var.d && i2 < pf5Var.e && i >= (i6 = uf5Var.T4) && i < uf5Var.U4) {
                    TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) uf5Var.t2.get(i - i6);
                    if (ab7.C1(groupCallParticipant.peer) == ab7.C1(((TLRPC.GroupCallParticipant) uf5Var.P2.g.get(i2 - pf5Var.d)).peer)) {
                        if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (i2 >= pf5Var.f && i2 < pf5Var.h && i >= (i5 = uf5Var.V4) && i < uf5Var.W4) {
                    return ((Long) uf5Var.v2.get(i - i5)).equals((Long) uf5Var.P2.j.get(i2 - pf5Var.f));
                } else {
                    if (i2 >= pf5Var.n && i2 < pf5Var.r && i >= (i4 = uf5Var.X4) && i < uf5Var.Y4) {
                        return ((Long) uf5Var.w2.get(i - i4)).equals((Long) uf5Var.P2.m.get(i2 - pf5Var.n));
                    }
                    if (i2 >= pf5Var.s && i2 < pf5Var.w && i >= (i3 = uf5Var.Z4) && i < uf5Var.a5) {
                        return ((Long) uf5Var.x2.get(i - i3)).equals((Long) uf5Var.P2.l.get(i2 - pf5Var.s));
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

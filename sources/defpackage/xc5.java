package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xc5 extends mre {
    public final td5 a;

    public xc5(td5 td5Var) {
        this.a = td5Var;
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
        td5 td5Var = this.a;
        od5 od5Var = td5Var.E1;
        int i8 = od5Var.x;
        if (i8 >= 0) {
            if (i == td5Var.S4) {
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
        int i9 = od5Var.y;
        if (i9 >= 0) {
            if (i == td5Var.f5) {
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
        int i10 = od5Var.E;
        if (i10 >= 0) {
            if (i == td5Var.g5) {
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
        int i11 = od5Var.L;
        if (i11 >= 0) {
            if (i == td5Var.R4) {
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
        int i12 = od5Var.K;
        if (i12 >= 0) {
            if (i == td5Var.e5) {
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
        int i13 = od5Var.J;
        if (i13 < 0 || i13 != i2 || i != td5Var.d5) {
            int i14 = td5Var.y2 - 1;
            int i15 = od5Var.G - 1;
            if (i == i14) {
                if (i2 != i15) {
                    return false;
                }
            } else if (i2 != i15) {
                if (i2 >= od5Var.H && i2 < od5Var.I && i >= (i7 = td5Var.b5) && i < td5Var.c5) {
                    return ((re2) td5Var.u2.get(i - i7)).equals((re2) td5Var.f2.get(i2 - od5Var.H));
                }
                if (i2 >= od5Var.d && i2 < od5Var.e && i >= (i6 = td5Var.T4) && i < td5Var.U4) {
                    TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) td5Var.t2.get(i - i6);
                    if (k97.C1(groupCallParticipant.peer) == k97.C1(((TLRPC.GroupCallParticipant) td5Var.P2.g.get(i2 - od5Var.d)).peer)) {
                        if (i != i2 && groupCallParticipant.lastActiveDate != groupCallParticipant.active_date) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (i2 >= od5Var.f && i2 < od5Var.h && i >= (i5 = td5Var.V4) && i < td5Var.W4) {
                    return ((Long) td5Var.v2.get(i - i5)).equals((Long) td5Var.P2.j.get(i2 - od5Var.f));
                } else {
                    if (i2 >= od5Var.n && i2 < od5Var.r && i >= (i4 = td5Var.X4) && i < td5Var.Y4) {
                        return ((Long) td5Var.w2.get(i - i4)).equals((Long) td5Var.P2.m.get(i2 - od5Var.n));
                    }
                    if (i2 >= od5Var.s && i2 < od5Var.w && i >= (i3 = td5Var.Z4) && i < td5Var.a5) {
                        return ((Long) td5Var.x2.get(i - i3)).equals((Long) td5Var.P2.l.get(i2 - od5Var.s));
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

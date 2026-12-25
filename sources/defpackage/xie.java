package defpackage;
public abstract class xie {
    public static void a(long j, yd8 yd8Var, llc[] llcVarArr) {
        int i;
        int i2;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (yd8Var.a() > 1) {
                int i3 = 0;
                while (true) {
                    if (yd8Var.a() == 0) {
                        i = -1;
                        break;
                    }
                    int A = yd8Var.A();
                    i3 += A;
                    if (A != 255) {
                        i = i3;
                        break;
                    }
                }
                int i4 = 0;
                while (true) {
                    if (yd8Var.a() == 0) {
                        i4 = -1;
                        break;
                    }
                    int A2 = yd8Var.A();
                    i4 += A2;
                    if (A2 != 255) {
                        break;
                    }
                }
                int i5 = yd8Var.b + i4;
                if (i4 != -1 && i4 <= yd8Var.a()) {
                    if (i == 4 && i4 >= 8) {
                        int A3 = yd8Var.A();
                        int H = yd8Var.H();
                        if (H == 49) {
                            i2 = yd8Var.m();
                        } else {
                            i2 = 0;
                        }
                        int A4 = yd8Var.A();
                        if (H == 47) {
                            yd8Var.O(1);
                        }
                        if (A3 == 181 && ((H == 49 || H == 47) && A4 == 3)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (H == 49) {
                            if (i2 != 1195456820) {
                                z2 = false;
                            }
                            z &= z2;
                        }
                        if (z) {
                            b(j, yd8Var, llcVarArr);
                        }
                    }
                } else {
                    b2e.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i5 = yd8Var.c;
                }
                yd8Var.N(i5);
            } else {
                return;
            }
        }
    }

    public static void b(long j, yd8 yd8Var, llc[] llcVarArr) {
        boolean z;
        int A = yd8Var.A();
        if ((A & 64) != 0) {
            yd8Var.O(1);
            int i = (A & 31) * 3;
            int i2 = yd8Var.b;
            for (llc llcVar : llcVarArr) {
                yd8Var.N(i2);
                llcVar.e(i, yd8Var);
                if (j != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                tjf.q(z);
                llcVar.a(j, 1, i, 0, null);
            }
        }
    }
}

package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class vua extends t5f {
    public final d38 a = new d38();
    public final ze1 b = new ze1();
    public syb c;

    @Override
    public final ak7 b(ck7 ck7Var, ByteBuffer byteBuffer) {
        Object obj;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        boolean z6;
        boolean z7;
        long j2;
        long j3;
        syb sybVar = this.c;
        if (sybVar == null || ck7Var.r != sybVar.e()) {
            syb sybVar2 = new syb(ck7Var.e);
            this.c = sybVar2;
            sybVar2.a(ck7Var.e - ck7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        d38 d38Var = this.a;
        d38Var.L(limit, array);
        ze1 ze1Var = this.b;
        ze1Var.j(limit, array);
        ze1Var.n(39);
        long f = (ze1Var.f(1) << 32) | ze1Var.f(32);
        ze1Var.n(20);
        int f2 = ze1Var.f(12);
        int f3 = ze1Var.f(8);
        d38Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            syb sybVar3 = this.c;
                            long d = et8.d(f, d38Var);
                            obj = new et8(d, sybVar3.b(d), (byte) 1);
                        }
                    } else {
                        syb sybVar4 = this.c;
                        d38Var.C();
                        if ((d38Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = d38Var.A();
                            if ((A & 64) != 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if ((A & 32) != 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if ((A & 16) != 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (z5 && !z7) {
                                j2 = et8.d(f, d38Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = d38Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    d38Var.A();
                                    if (!z7) {
                                        j3 = et8.d(f, d38Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    sybVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                d38Var.A();
                                d38Var.C();
                            }
                            d38Var.H();
                            d38Var.A();
                            d38Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new wua(j, sybVar4.b(j), list);
                    }
                } else {
                    int A3 = d38Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        d38Var.C();
                        if ((d38Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = d38Var.A();
                            if ((A4 & 64) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if ((A4 & 32) != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z2) {
                                d38Var.C();
                            } else {
                                int A5 = d38Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    d38Var.A();
                                    d38Var.C();
                                    arrayList4.add(new raf((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                d38Var.A();
                                d38Var.C();
                            }
                            d38Var.H();
                            d38Var.A();
                            d38Var.A();
                        }
                        arrayList2.add(new ef1(arrayList3));
                    }
                    obj = new yua(arrayList2);
                }
            } else {
                long C = d38Var.C();
                int i4 = f2 - 4;
                d38Var.k(0, i4, new byte[i4]);
                obj = new et8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new ak7(new yj7[0]);
        }
        return new ak7(obj);
    }
}

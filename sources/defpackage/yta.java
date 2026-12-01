package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class yta extends r4f {
    public final j28 a = new j28();
    public final ne1 b = new ne1();
    public uxb c;

    @Override
    public final fj7 b(hj7 hj7Var, ByteBuffer byteBuffer) {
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
        uxb uxbVar = this.c;
        if (uxbVar == null || hj7Var.r != uxbVar.e()) {
            uxb uxbVar2 = new uxb(hj7Var.e);
            this.c = uxbVar2;
            uxbVar2.a(hj7Var.e - hj7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        j28 j28Var = this.a;
        j28Var.L(limit, array);
        ne1 ne1Var = this.b;
        ne1Var.j(limit, array);
        ne1Var.n(39);
        long f = (ne1Var.f(1) << 32) | ne1Var.f(32);
        ne1Var.n(20);
        int f2 = ne1Var.f(12);
        int f3 = ne1Var.f(8);
        j28Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            uxb uxbVar3 = this.c;
                            long d = ls8.d(f, j28Var);
                            obj = new ls8(d, uxbVar3.b(d), (byte) 1);
                        }
                    } else {
                        uxb uxbVar4 = this.c;
                        j28Var.C();
                        if ((j28Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = j28Var.A();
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
                                j2 = ls8.d(f, j28Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = j28Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    j28Var.A();
                                    if (!z7) {
                                        j3 = ls8.d(f, j28Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    uxbVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                j28Var.A();
                                j28Var.C();
                            }
                            j28Var.H();
                            j28Var.A();
                            j28Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new zta(j, uxbVar4.b(j), list);
                    }
                } else {
                    int A3 = j28Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        j28Var.C();
                        if ((j28Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = j28Var.A();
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
                                j28Var.C();
                            } else {
                                int A5 = j28Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    j28Var.A();
                                    j28Var.C();
                                    arrayList4.add(new n9f((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                j28Var.A();
                                j28Var.C();
                            }
                            j28Var.H();
                            j28Var.A();
                            j28Var.A();
                        }
                        arrayList2.add(new xb9(arrayList3));
                    }
                    obj = new bua(arrayList2);
                }
            } else {
                long C = j28Var.C();
                int i4 = f2 - 4;
                j28Var.k(0, i4, new byte[i4]);
                obj = new ls8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new fj7(new dj7[0]);
        }
        return new fj7(obj);
    }
}

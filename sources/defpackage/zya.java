package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class zya extends h1i {
    public final r88 a = new r88();
    public final pf1 b = new pf1();
    public bre c;

    @Override
    public final on7 b(qn7 qn7Var, ByteBuffer byteBuffer) {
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
        bre breVar = this.c;
        if (breVar == null || qn7Var.r != breVar.e()) {
            bre breVar2 = new bre(qn7Var.e);
            this.c = breVar2;
            breVar2.a(qn7Var.e - qn7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        r88 r88Var = this.a;
        r88Var.L(limit, array);
        pf1 pf1Var = this.b;
        pf1Var.j(limit, array);
        pf1Var.n(39);
        long f = (pf1Var.f(1) << 32) | pf1Var.f(32);
        pf1Var.n(20);
        int f2 = pf1Var.f(12);
        int f3 = pf1Var.f(8);
        r88Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            bre breVar3 = this.c;
                            long d = yx8.d(f, r88Var);
                            obj = new yx8(d, breVar3.b(d), (byte) 1);
                        }
                    } else {
                        bre breVar4 = this.c;
                        r88Var.C();
                        if ((r88Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = r88Var.A();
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
                                j2 = yx8.d(f, r88Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = r88Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    r88Var.A();
                                    if (!z7) {
                                        j3 = yx8.d(f, r88Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    breVar4.b(j3);
                                    arrayList.add(new d8i((byte) 27));
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                r88Var.A();
                                r88Var.C();
                            }
                            r88Var.H();
                            r88Var.A();
                            r88Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new aza(j, breVar4.b(j), list);
                    }
                } else {
                    int A3 = r88Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        r88Var.C();
                        if ((r88Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = r88Var.A();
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
                                r88Var.C();
                            } else {
                                int A5 = r88Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    r88Var.A();
                                    r88Var.C();
                                    arrayList4.add(new jbi((byte) 27));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                r88Var.A();
                                r88Var.C();
                            }
                            r88Var.H();
                            r88Var.A();
                            r88Var.A();
                        }
                        arrayList2.add(new xa8(arrayList3));
                    }
                    obj = new cza(arrayList2);
                }
            } else {
                long C = r88Var.C();
                int i4 = f2 - 4;
                r88Var.k(0, i4, new byte[i4]);
                obj = new yx8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new on7(new mn7[0]);
        }
        return new on7(obj);
    }
}

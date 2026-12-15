package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class vya extends maf {
    public final v68 a = new v68();
    public final nf1 b = new nf1();
    public g3c c;

    @Override
    public final nm7 b(pm7 pm7Var, ByteBuffer byteBuffer) {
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
        g3c g3cVar = this.c;
        if (g3cVar == null || pm7Var.r != g3cVar.e()) {
            g3c g3cVar2 = new g3c(pm7Var.e);
            this.c = g3cVar2;
            g3cVar2.a(pm7Var.e - pm7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        v68 v68Var = this.a;
        v68Var.L(limit, array);
        nf1 nf1Var = this.b;
        nf1Var.j(limit, array);
        nf1Var.n(39);
        long f = (nf1Var.f(1) << 32) | nf1Var.f(32);
        nf1Var.n(20);
        int f2 = nf1Var.f(12);
        int f3 = nf1Var.f(8);
        v68Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            g3c g3cVar3 = this.c;
                            long d = uw8.d(f, v68Var);
                            obj = new uw8(d, g3cVar3.b(d), (byte) 1);
                        }
                    } else {
                        g3c g3cVar4 = this.c;
                        v68Var.C();
                        if ((v68Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = v68Var.A();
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
                                j2 = uw8.d(f, v68Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = v68Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    v68Var.A();
                                    if (!z7) {
                                        j3 = uw8.d(f, v68Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    g3cVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                v68Var.A();
                                v68Var.C();
                            }
                            v68Var.H();
                            v68Var.A();
                            v68Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new wya(j, g3cVar4.b(j), list);
                    }
                } else {
                    int A3 = v68Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        v68Var.C();
                        if ((v68Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = v68Var.A();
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
                                v68Var.C();
                            } else {
                                int A5 = v68Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    v68Var.A();
                                    v68Var.C();
                                    arrayList4.add(new cff((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                v68Var.A();
                                v68Var.C();
                            }
                            v68Var.H();
                            v68Var.A();
                            v68Var.A();
                        }
                        arrayList2.add(new c09(arrayList3));
                    }
                    obj = new yya(arrayList2);
                }
            } else {
                long C = v68Var.C();
                int i4 = f2 - 4;
                v68Var.k(0, i4, new byte[i4]);
                obj = new uw8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new nm7(new lm7[0]);
        }
        return new nm7(obj);
    }
}

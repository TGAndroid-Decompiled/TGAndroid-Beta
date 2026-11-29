package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class yra extends i2f {
    public final n08 a = new n08();
    public final ze1 b = new ze1();
    public wvb c;

    @Override
    public final yh7 b(ai7 ai7Var, ByteBuffer byteBuffer) {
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
        wvb wvbVar = this.c;
        if (wvbVar == null || ai7Var.r != wvbVar.e()) {
            wvb wvbVar2 = new wvb(ai7Var.e);
            this.c = wvbVar2;
            wvbVar2.a(ai7Var.e - ai7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        n08 n08Var = this.a;
        n08Var.L(limit, array);
        ze1 ze1Var = this.b;
        ze1Var.j(limit, array);
        ze1Var.n(39);
        long f = (ze1Var.f(1) << 32) | ze1Var.f(32);
        ze1Var.n(20);
        int f2 = ze1Var.f(12);
        int f3 = ze1Var.f(8);
        n08Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            wvb wvbVar3 = this.c;
                            long d = jq8.d(f, n08Var);
                            obj = new jq8(d, wvbVar3.b(d), (byte) 1);
                        }
                    } else {
                        wvb wvbVar4 = this.c;
                        n08Var.C();
                        if ((n08Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = n08Var.A();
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
                                j2 = jq8.d(f, n08Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = n08Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    n08Var.A();
                                    if (!z7) {
                                        j3 = jq8.d(f, n08Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    wvbVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                n08Var.A();
                                n08Var.C();
                            }
                            n08Var.H();
                            n08Var.A();
                            n08Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new zra(j, wvbVar4.b(j), list);
                    }
                } else {
                    int A3 = n08Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        n08Var.C();
                        if ((n08Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = n08Var.A();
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
                                n08Var.C();
                            } else {
                                int A5 = n08Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    n08Var.A();
                                    n08Var.C();
                                    arrayList4.add(new i7f((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                n08Var.A();
                                n08Var.C();
                            }
                            n08Var.H();
                            n08Var.A();
                            n08Var.A();
                        }
                        arrayList2.add(new ha9(arrayList3));
                    }
                    obj = new bsa(arrayList2);
                }
            } else {
                long C = n08Var.C();
                int i4 = f2 - 4;
                n08Var.k(0, i4, new byte[i4]);
                obj = new jq8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new yh7(new wh7[0]);
        }
        return new yh7(obj);
    }
}

package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class xsa extends q3f {
    public final i18 a = new i18();
    public final ae1 b = new ae1();
    public rwb c;

    @Override
    public final fi7 b(hi7 hi7Var, ByteBuffer byteBuffer) {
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
        rwb rwbVar = this.c;
        if (rwbVar == null || hi7Var.r != rwbVar.e()) {
            rwb rwbVar2 = new rwb(hi7Var.e);
            this.c = rwbVar2;
            rwbVar2.a(hi7Var.e - hi7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        i18 i18Var = this.a;
        i18Var.L(limit, array);
        ae1 ae1Var = this.b;
        ae1Var.j(limit, array);
        ae1Var.n(39);
        long f = (ae1Var.f(1) << 32) | ae1Var.f(32);
        ae1Var.n(20);
        int f2 = ae1Var.f(12);
        int f3 = ae1Var.f(8);
        i18Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            rwb rwbVar3 = this.c;
                            long d = kr8.d(f, i18Var);
                            obj = new kr8(d, rwbVar3.b(d), (byte) 1);
                        }
                    } else {
                        rwb rwbVar4 = this.c;
                        i18Var.C();
                        if ((i18Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = i18Var.A();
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
                                j2 = kr8.d(f, i18Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = i18Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    i18Var.A();
                                    if (!z7) {
                                        j3 = kr8.d(f, i18Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    rwbVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                i18Var.A();
                                i18Var.C();
                            }
                            i18Var.H();
                            i18Var.A();
                            i18Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new ysa(j, rwbVar4.b(j), list);
                    }
                } else {
                    int A3 = i18Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        i18Var.C();
                        if ((i18Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = i18Var.A();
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
                                i18Var.C();
                            } else {
                                int A5 = i18Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    i18Var.A();
                                    i18Var.C();
                                    arrayList4.add(new o8f((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                i18Var.A();
                                i18Var.C();
                            }
                            i18Var.H();
                            i18Var.A();
                            i18Var.A();
                        }
                        arrayList2.add(new eb9(arrayList3));
                    }
                    obj = new ata(arrayList2);
                }
            } else {
                long C = i18Var.C();
                int i4 = f2 - 4;
                i18Var.k(0, i4, new byte[i4]);
                obj = new kr8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new fi7(new di7[0]);
        }
        return new fi7(obj);
    }
}

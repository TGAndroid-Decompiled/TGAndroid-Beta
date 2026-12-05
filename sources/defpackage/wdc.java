package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class wdc implements ea4 {
    public final byte a;
    public final int b;
    public final List c;
    public final l48 d;
    public final SparseIntArray e;
    public final md f;
    public final zlb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final i49 k;
    public fn4 l;
    public ga4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public zdc r;
    public int s;
    public int t;

    public wdc(int i, int i2, zlb zlbVar, h0c h0cVar, md mdVar) {
        this.f = mdVar;
        this.a = i;
        this.b = i2;
        this.g = zlbVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(h0cVar);
        } else {
            this.c = Collections.singletonList(h0cVar);
        }
        this.d = new l48(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new i49((byte) 1);
        this.m = ga4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (zdc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new f5a(new dkb(this)));
        this.r = null;
    }

    @Override
    public final int b(fa4 fa4Var, u21 u21Var) {
        boolean z;
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        int i;
        boolean z2;
        byte b5;
        byte b6;
        boolean z3;
        long j;
        long j2 = ((bd3) fa4Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            i49 i49Var = this.k;
            if (i2 != 0 && !z && !i49Var.d) {
                int i3 = this.t;
                h0c h0cVar = i49Var.b;
                l48 l48Var = i49Var.c;
                if (i3 <= 0) {
                    i49Var.a((bd3) fa4Var);
                    return 0;
                } else if (!i49Var.f) {
                    bd3 bd3Var = (bd3) fa4Var;
                    long j4 = bd3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (bd3Var.d != j5) {
                        u21Var.a = j5;
                        return 1;
                    }
                    l48Var.K(min);
                    bd3Var.f = 0;
                    bd3Var.d(l48Var.a, 0, min, false);
                    int i4 = l48Var.b;
                    int i5 = l48Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = l48Var.a;
                        int i7 = -4;
                        int i8 = 0;
                        while (true) {
                            if (i7 > 4) {
                                break;
                            }
                            int i9 = (i7 * 188) + i6;
                            if (i9 >= i4 && i9 < i5 && bArr[i9] == 71) {
                                i8++;
                                if (i8 == 5) {
                                    long a = aaf.a(l48Var, i6, i3);
                                    if (a != -9223372036854775807L) {
                                        j3 = a;
                                        break;
                                    }
                                }
                            } else {
                                i8 = 0;
                            }
                            i7++;
                        }
                        i6--;
                    }
                    i49Var.h = j3;
                    i49Var.f = true;
                    return 0;
                } else if (i49Var.h == -9223372036854775807L) {
                    i49Var.a((bd3) fa4Var);
                    return 0;
                } else if (!i49Var.e) {
                    bd3 bd3Var2 = (bd3) fa4Var;
                    int min2 = (int) Math.min(112800L, bd3Var2.c);
                    if (bd3Var2.d != 0) {
                        u21Var.a = 0L;
                        return 1;
                    }
                    l48Var.K(min2);
                    bd3Var2.f = 0;
                    bd3Var2.d(l48Var.a, 0, min2, false);
                    int i10 = l48Var.b;
                    int i11 = l48Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (l48Var.a[i10] == 71) {
                                j = aaf.a(l48Var, i10, i3);
                                if (j != -9223372036854775807L) {
                                    break;
                                }
                            }
                            i10++;
                        } else {
                            j = -9223372036854775807L;
                            break;
                        }
                    }
                    i49Var.g = j;
                    i49Var.e = true;
                    return 0;
                } else {
                    long j6 = i49Var.g;
                    if (j6 == -9223372036854775807L) {
                        i49Var.a((bd3) fa4Var);
                        return 0;
                    }
                    i49Var.i = h0cVar.c(i49Var.h) - h0cVar.b(j6);
                    i49Var.a((bd3) fa4Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = i49Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    fn4 fn4Var = new fn4(new Object(), new xp(this.t, i49Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = fn4Var;
                    this.m.m0(fn4Var.a);
                } else {
                    b = 1;
                    z3 = false;
                    b2 = b7;
                    this.m.m0(new od0(j7));
                }
            } else {
                b = 1;
                z3 = false;
                b2 = b7;
            }
            if (this.q) {
                this.q = z3;
                d(0L, 0L);
                if (((bd3) fa4Var).d != 0) {
                    u21Var.a = 0L;
                    return b;
                }
            }
            fn4 fn4Var2 = this.l;
            r2 = z3;
            if (fn4Var2 != null) {
                r2 = z3;
                if (fn4Var2.c != null) {
                    return fn4Var2.a((bd3) fa4Var, u21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        l48 l48Var2 = this.d;
        byte[] bArr2 = l48Var2.a;
        if (9400 - l48Var2.b < 188) {
            int a2 = l48Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, l48Var2.b, bArr2, r2, a2);
            }
            l48Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = l48Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = l48Var2.c;
                int read = ((bd3) fa4Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        zdc zdcVar = (zdc) sparseArray.valueAt(i13);
                        if (zdcVar instanceof ld8) {
                            ld8 ld8Var = (ld8) zdcVar;
                            if (z && !ld8Var.e()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = ld8Var.c;
                            if (((b8 == 3 && ld8Var.j == -1) || b8 == b) && ((!z || !(ld8Var.a instanceof ci5)) && b6 != 0)) {
                                ld8Var.a(1, new l48());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                l48Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = l48Var2.b;
                int i15 = l48Var2.c;
                byte[] bArr3 = l48Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                l48Var2.N(i16);
                int i17 = i16 + 188;
                zdc zdcVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw o48.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = l48Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = l48Var2.m();
                if ((8388608 & m) != 0) {
                    l48Var2.N(i17);
                    return r2;
                }
                if ((4194304 & m) != 0) {
                    i = 1;
                } else {
                    i = r2;
                }
                int i20 = (2096896 & m) >> 8;
                if ((m & 32) != 0) {
                    z2 = true;
                } else {
                    z2 = r2;
                }
                if ((m & 16) != 0) {
                    zdcVar2 = (zdc) sparseArray.get(i20);
                }
                if (zdcVar2 == null) {
                    l48Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        l48Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        zdcVar2.d();
                    }
                }
                if (z2) {
                    int A = l48Var2.A();
                    if ((l48Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    l48Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    l48Var2.M(i17);
                    zdcVar2.a(i, l48Var2);
                    l48Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                l48Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.fa4 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wdc.c(fa4):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        fn4 fn4Var;
        boolean z2;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        q4f.p(z);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            h0c h0cVar = (h0c) list.get(i);
            if (h0cVar.e() == -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long d = h0cVar.d();
                if (d != -9223372036854775807L && d != 0 && d != j2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                h0cVar.g(j2);
            }
        }
        if (j2 != 0 && (fn4Var = this.l) != null) {
            fn4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((zdc) sparseArray.valueAt(i2)).d();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        if ((this.b & 1) == 0) {
            ga4Var = new bl4(ga4Var, this.g);
        }
        this.m = ga4Var;
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

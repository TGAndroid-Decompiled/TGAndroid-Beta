package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class z8c implements n84 {
    public final byte a;
    public final int b;
    public final List c;
    public final b08 d;
    public final SparseIntArray e;
    public final dd f;
    public final ghb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final wz8 k;
    public zk4 l;
    public p84 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public c9c r;
    public int s;
    public int t;

    public z8c(int i, int i2, ghb ghbVar, kvb kvbVar, dd ddVar) {
        this.f = ddVar;
        this.a = i;
        this.b = i2;
        this.g = ghbVar;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(kvbVar);
        } else {
            this.c = Collections.singletonList(kvbVar);
        }
        this.d = new b08(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new wz8((byte) 1);
        this.m = p84.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (c9c) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new x0a(new z9b(this)));
        this.r = null;
    }

    @Override
    public final int b(o84 o84Var, w11 w11Var) {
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
        long j2 = ((lb3) o84Var).c;
        byte b7 = this.a;
        if (b7 == 2) {
            z = true;
        } else {
            z = false;
        }
        if (this.o) {
            int i2 = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
            long j3 = -9223372036854775807L;
            wz8 wz8Var = this.k;
            if (i2 != 0 && !z && !wz8Var.d) {
                int i3 = this.t;
                kvb kvbVar = wz8Var.b;
                b08 b08Var = wz8Var.c;
                if (i3 <= 0) {
                    wz8Var.a((lb3) o84Var);
                    return 0;
                } else if (!wz8Var.f) {
                    lb3 lb3Var = (lb3) o84Var;
                    long j4 = lb3Var.c;
                    int min = (int) Math.min(112800L, j4);
                    long j5 = j4 - min;
                    if (lb3Var.d != j5) {
                        w11Var.a = j5;
                        return 1;
                    }
                    b08Var.K(min);
                    lb3Var.f = 0;
                    lb3Var.d(b08Var.a, 0, min, false);
                    int i4 = b08Var.b;
                    int i5 = b08Var.c;
                    int i6 = i5 - 188;
                    while (true) {
                        if (i6 < i4) {
                            break;
                        }
                        byte[] bArr = b08Var.a;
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
                                    long a = p3f.a(b08Var, i6, i3);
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
                    wz8Var.h = j3;
                    wz8Var.f = true;
                    return 0;
                } else if (wz8Var.h == -9223372036854775807L) {
                    wz8Var.a((lb3) o84Var);
                    return 0;
                } else if (!wz8Var.e) {
                    lb3 lb3Var2 = (lb3) o84Var;
                    int min2 = (int) Math.min(112800L, lb3Var2.c);
                    if (lb3Var2.d != 0) {
                        w11Var.a = 0L;
                        return 1;
                    }
                    b08Var.K(min2);
                    lb3Var2.f = 0;
                    lb3Var2.d(b08Var.a, 0, min2, false);
                    int i10 = b08Var.b;
                    int i11 = b08Var.c;
                    while (true) {
                        if (i10 < i11) {
                            if (b08Var.a[i10] == 71) {
                                j = p3f.a(b08Var, i10, i3);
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
                    wz8Var.g = j;
                    wz8Var.e = true;
                    return 0;
                } else {
                    long j6 = wz8Var.g;
                    if (j6 == -9223372036854775807L) {
                        wz8Var.a((lb3) o84Var);
                        return 0;
                    }
                    wz8Var.i = kvbVar.c(wz8Var.h) - kvbVar.b(j6);
                    wz8Var.a((lb3) o84Var);
                    return 0;
                }
            }
            if (!this.p) {
                this.p = true;
                long j7 = wz8Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b7;
                    z3 = false;
                    zk4 zk4Var = new zk4(new Object(), new kp(this.t, wz8Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = zk4Var;
                    this.m.m0(zk4Var.a);
                } else {
                    b = 1;
                    z3 = false;
                    b2 = b7;
                    this.m.m0(new qc0(j7));
                }
            } else {
                b = 1;
                z3 = false;
                b2 = b7;
            }
            if (this.q) {
                this.q = z3;
                d(0L, 0L);
                if (((lb3) o84Var).d != 0) {
                    w11Var.a = 0L;
                    return b;
                }
            }
            zk4 zk4Var2 = this.l;
            r2 = z3;
            if (zk4Var2 != null) {
                r2 = z3;
                if (zk4Var2.c != null) {
                    return zk4Var2.a((lb3) o84Var, w11Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b7;
        }
        b08 b08Var2 = this.d;
        byte[] bArr2 = b08Var2.a;
        if (9400 - b08Var2.b < 188) {
            int a2 = b08Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, b08Var2.b, bArr2, r2, a2);
            }
            b08Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = b08Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 < 188) {
                int i12 = b08Var2.c;
                int read = ((lb3) o84Var).read(bArr2, i12, 9400 - i12);
                if (read == -1) {
                    int i13 = r2;
                    while (i13 < sparseArray.size()) {
                        c9c c9cVar = (c9c) sparseArray.valueAt(i13);
                        if (c9cVar instanceof b98) {
                            b98 b98Var = (b98) c9cVar;
                            if (z && !b98Var.e()) {
                                b6 = r2;
                            } else {
                                b6 = b;
                            }
                            byte b8 = b98Var.c;
                            if (((b8 == 3 && b98Var.j == -1) || b8 == b) && ((!z || !(b98Var.a instanceof xe5)) && b6 != 0)) {
                                b98Var.a(1, new b08());
                            }
                        }
                        i13++;
                        b = 1;
                    }
                    return -1;
                }
                b08Var2.M(i12 + read);
                b = 1;
            } else {
                int i14 = b08Var2.b;
                int i15 = b08Var2.c;
                byte[] bArr3 = b08Var2.a;
                int i16 = i14;
                while (i16 < i15 && bArr3[i16] != 71) {
                    i16++;
                }
                b08Var2.N(i16);
                int i17 = i16 + 188;
                c9c c9cVar2 = null;
                if (i17 > i15) {
                    int i18 = (i16 - i14) + this.s;
                    this.s = i18;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i18 > 376) {
                        throw e08.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i19 = b08Var2.c;
                if (i17 > i19) {
                    return r2;
                }
                int m = b08Var2.m();
                if ((8388608 & m) != 0) {
                    b08Var2.N(i17);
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
                    c9cVar2 = (c9c) sparseArray.get(i20);
                }
                if (c9cVar2 == null) {
                    b08Var2.N(i17);
                    return r2;
                }
                if (b3 != b4) {
                    int i21 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i22 = sparseIntArray.get(i20, i21 - 1);
                    sparseIntArray.put(i20, i21);
                    if (i22 == i21) {
                        b08Var2.N(i17);
                        return r2;
                    } else if (i21 != ((i22 + 1) & 15)) {
                        c9cVar2.d();
                    }
                }
                if (z2) {
                    int A = b08Var2.A();
                    if ((b08Var2.A() & 64) != 0) {
                        b5 = b4;
                    } else {
                        b5 = r2;
                    }
                    i |= b5;
                    b08Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i20, r2)) {
                    b08Var2.M(i17);
                    c9cVar2.a(i, b08Var2);
                    b08Var2.M(i19);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                b08Var2.N(i17);
                return r2;
            }
        }
    }

    @Override
    public final boolean c(defpackage.o84 r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z8c.c(o84):boolean");
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        zk4 zk4Var;
        boolean z2;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        yye.p(z);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            kvb kvbVar = (kvb) list.get(i);
            if (kvbVar.e() == -9223372036854775807L) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                long d = kvbVar.d();
                if (d != -9223372036854775807L && d != 0 && d != j2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            if (z2) {
                kvbVar.g(j2);
            }
        }
        if (j2 != 0 && (zk4Var = this.l) != null) {
            zk4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 < sparseArray.size()) {
                ((c9c) sparseArray.valueAt(i2)).d();
                i2++;
            } else {
                this.s = 0;
                return;
            }
        }
    }

    @Override
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        if ((this.b & 1) == 0) {
            p84Var = new si4(p84Var, this.g);
        }
        this.m = p84Var;
    }

    @Override
    public final n84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

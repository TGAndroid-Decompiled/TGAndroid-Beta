package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.UUID;
public final class zt4 implements fa4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final dr4 Q;
    public long A;
    public long B;
    public yt4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public ha4 I;
    public v7c[] J;
    public v7c[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final mkb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final d38 i;
    public final syb j;
    public final jx4 o;
    public final ll8 p;
    public final sfd q;
    public te9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public d38 w;
    public long x;
    public int y;
    public long z;
    public final aj2 k = new aj2((byte) 27);
    public final d38 l = new d38(16);
    public final d38 e = new d38(lmd.a);
    public final d38 f = new d38(6);
    public final d38 g = new d38();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        cr4 cr4Var = new cr4();
        cr4Var.s = jk7.n("application/x-emsg");
        Q = new dr4(cr4Var);
    }

    public zt4(mkb mkbVar, int i, syb sybVar, List list, ll8 ll8Var) {
        this.a = mkbVar;
        this.b = i;
        this.j = sybVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = ll8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new d38(bArr);
        hs5 hs5Var = js5.b;
        this.r = te9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = ha4.v;
        this.J = new v7c[0];
        this.K = new v7c[0];
        this.o = new jx4(new iw3(this, (byte) 24));
        this.q = new sfd((byte) 22);
        this.N = -1L;
        this.O = -1L;
    }

    public static int g(int i) {
        int i2;
        if ((i & 1) != 0) {
            i2 = 64;
        } else {
            i2 = 0;
        }
        if ((i & 2) != 0) {
            return i2 | 128;
        }
        return i2;
    }

    public static it3 i(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            yl7 yl7Var = (yl7) arrayList.get(i);
            if (yl7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = yl7Var.e.a;
                d39 b = q3f.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    bmd.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new ht3(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new it3(null, false, (ht3[]) arrayList2.toArray(new ht3[0]));
    }

    public static void k(d38 d38Var, int i, q7c q7cVar) {
        boolean z;
        d38Var.N(i + 8);
        int m = d38Var.m();
        byte[] bArr = xz0.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = d38Var.E();
            if (E == 0) {
                Arrays.fill(q7cVar.l, 0, q7cVar.e, false);
                return;
            }
            int i2 = q7cVar.e;
            d38 d38Var2 = q7cVar.n;
            if (E == i2) {
                Arrays.fill(q7cVar.l, 0, E, z);
                d38Var2.K(d38Var.a());
                q7cVar.k = true;
                q7cVar.o = true;
                d38Var.k(0, d38Var2.c, d38Var2.a);
                d38Var2.N(0);
                q7cVar.o = false;
                return;
            }
            StringBuilder m2 = dn9.m(E, "Senc sample count ", " is different from fragment sample count");
            m2.append(q7cVar.e);
            throw g38.a(m2.toString(), null);
        }
        throw g38.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, d38 d38Var) {
        long G;
        long G2;
        d38 d38Var2 = d38Var;
        d38Var2.N(8);
        int e = xz0.e(d38Var2.m());
        d38Var2.O(4);
        long C = d38Var2.C();
        if (e == 0) {
            G = d38Var2.C();
            G2 = d38Var2.C();
        } else {
            G = d38Var2.G();
            G2 = d38Var2.G();
        }
        long j2 = G2 + j;
        String str = hic.a;
        long b0 = hic.b0(G, 1000000L, C, RoundingMode.DOWN);
        d38Var2.O(2);
        int H = d38Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = d38Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = d38Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = hic.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                d38Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                d38Var2 = d38Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw g38.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new hj2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.ga4 r50, defpackage.t21 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt4.b(ga4, t21):int");
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        te9 te9Var;
        nta a = mod.a(ga4Var, true);
        if (a != null) {
            te9Var = js5.u(a);
        } else {
            hs5 hs5Var = js5.b;
            te9Var = te9.e;
        }
        this.r = te9Var;
        if (a == null) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        SparseArray sparseArray = this.d;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((yt4) sparseArray.valueAt(i)).e();
        }
        this.n.clear();
        this.y = 0;
        ((PriorityQueue) this.o.e).clear();
        this.z = j2;
        this.m.clear();
        this.O = -1L;
        h();
    }

    @Override
    public final List e() {
        return this.r;
    }

    @Override
    public final void f(ha4 ha4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            ha4Var = new qk4(ha4Var, this.a);
        }
        this.I = ha4Var;
        h();
        v7c[] v7cVarArr = new v7c[2];
        this.J = v7cVarArr;
        int i3 = 0;
        ll8 ll8Var = this.p;
        if (ll8Var != null) {
            v7cVarArr[0] = ll8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            v7cVarArr[i] = this.I.e0(100, 5);
            i4 = 101;
            i++;
        }
        v7c[] v7cVarArr2 = (v7c[]) hic.V(i, this.J);
        this.J = v7cVarArr2;
        for (v7c v7cVar : v7cVarArr2) {
            v7cVar.g(Q);
        }
        List list = this.c;
        this.K = new v7c[list.size()];
        while (i3 < this.K.length) {
            v7c e0 = this.I.e0(i4, 3);
            e0.g((dr4) list.get(i3));
            this.K[i3] = e0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(k4a k4aVar, t21 t21Var) {
        this.I.m0(k4aVar);
        this.L = true;
        t21Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt4.m(long):void");
    }

    @Override
    public final fa4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

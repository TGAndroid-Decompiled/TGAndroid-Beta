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
public final class yt4 implements ea4 {
    public static final byte[] P = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final cr4 Q;
    public long A;
    public long B;
    public xt4 C;
    public int D;
    public int E;
    public int F;
    public boolean G;
    public boolean H;
    public ga4 I;
    public u7c[] J;
    public u7c[] K;
    public boolean L;
    public boolean M;
    public long N;
    public long O;
    public final lkb a;
    public final int b;
    public final List c;
    public final byte[] h;
    public final c38 i;
    public final ryb j;
    public final ix4 o;
    public final kl8 p;
    public final rfd q;
    public se9 r;
    public byte s;
    public int t;
    public long u;
    public int v;
    public c38 w;
    public long x;
    public int y;
    public long z;
    public final aj2 k = new aj2((byte) 27);
    public final c38 l = new c38(16);
    public final c38 e = new c38(kmd.a);
    public final c38 f = new c38(6);
    public final c38 g = new c38();
    public final ArrayDeque m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        br4 br4Var = new br4();
        br4Var.s = ik7.n("application/x-emsg");
        Q = new cr4(br4Var);
    }

    public yt4(lkb lkbVar, int i, ryb rybVar, List list, kl8 kl8Var) {
        this.a = lkbVar;
        this.b = i;
        this.j = rybVar;
        this.c = DesugarCollections.unmodifiableList(list);
        this.p = kl8Var;
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new c38(bArr);
        gs5 gs5Var = is5.b;
        this.r = se9.e;
        this.A = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.B = -9223372036854775807L;
        this.I = ga4.v;
        this.J = new u7c[0];
        this.K = new u7c[0];
        this.o = new ix4(new iw3(this, (byte) 24));
        this.q = new rfd((byte) 22);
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
            xl7 xl7Var = (xl7) arrayList.get(i);
            if (xl7Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = xl7Var.e.a;
                c39 b = p3f.b(bArr);
                if (b == null) {
                    uuid = null;
                } else {
                    uuid = (UUID) b.c;
                }
                if (uuid == null) {
                    amd.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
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

    public static void k(c38 c38Var, int i, p7c p7cVar) {
        boolean z;
        c38Var.N(i + 8);
        int m = c38Var.m();
        byte[] bArr = xz0.a;
        if ((m & 1) == 0) {
            if ((m & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            int E = c38Var.E();
            if (E == 0) {
                Arrays.fill(p7cVar.l, 0, p7cVar.e, false);
                return;
            }
            int i2 = p7cVar.e;
            c38 c38Var2 = p7cVar.n;
            if (E == i2) {
                Arrays.fill(p7cVar.l, 0, E, z);
                c38Var2.K(c38Var.a());
                p7cVar.k = true;
                p7cVar.o = true;
                c38Var.k(0, c38Var2.c, c38Var2.a);
                c38Var2.N(0);
                p7cVar.o = false;
                return;
            }
            StringBuilder m2 = cn9.m(E, "Senc sample count ", " is different from fragment sample count");
            m2.append(p7cVar.e);
            throw f38.a(m2.toString(), null);
        }
        throw f38.d("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static Pair l(long j, c38 c38Var) {
        long G;
        long G2;
        c38 c38Var2 = c38Var;
        c38Var2.N(8);
        int e = xz0.e(c38Var2.m());
        c38Var2.O(4);
        long C = c38Var2.C();
        if (e == 0) {
            G = c38Var2.C();
            G2 = c38Var2.C();
        } else {
            G = c38Var2.G();
            G2 = c38Var2.G();
        }
        long j2 = G2 + j;
        String str = gic.a;
        long b0 = gic.b0(G, 1000000L, C, RoundingMode.DOWN);
        c38Var2.O(2);
        int H = c38Var2.H();
        int[] iArr = new int[H];
        long[] jArr = new long[H];
        long[] jArr2 = new long[H];
        long[] jArr3 = new long[H];
        long j3 = j2;
        long j4 = b0;
        int i = 0;
        while (i < H) {
            int m = c38Var2.m();
            if ((Integer.MIN_VALUE & m) == 0) {
                long C2 = c38Var2.C();
                iArr[i] = m & Integer.MAX_VALUE;
                jArr[i] = j3;
                jArr3[i] = j4;
                G += C2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                long b02 = gic.b0(G, 1000000L, C, RoundingMode.DOWN);
                jArr4[i] = b02 - jArr5[i];
                c38Var2.O(4);
                j3 += iArr[i];
                i++;
                H = H;
                c38Var2 = c38Var;
                j4 = b02;
                jArr2 = jArr4;
                jArr3 = jArr5;
            } else {
                throw f38.a("Unhandled indirect reference", null);
            }
        }
        return Pair.create(Long.valueOf(b0), new hj2(iArr, jArr, jArr2, jArr3));
    }

    @Override
    public final int b(defpackage.fa4 r50, defpackage.t21 r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yt4.b(fa4, t21):int");
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        se9 se9Var;
        mta a = lod.a(fa4Var, true);
        if (a != null) {
            se9Var = is5.u(a);
        } else {
            gs5 gs5Var = is5.b;
            se9Var = se9.e;
        }
        this.r = se9Var;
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
            ((xt4) sparseArray.valueAt(i)).e();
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
    public final void f(ga4 ga4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            ga4Var = new pk4(ga4Var, this.a);
        }
        this.I = ga4Var;
        h();
        u7c[] u7cVarArr = new u7c[2];
        this.J = u7cVarArr;
        int i3 = 0;
        kl8 kl8Var = this.p;
        if (kl8Var != null) {
            u7cVarArr[0] = kl8Var;
            i = 1;
        } else {
            i = 0;
        }
        int i4 = 100;
        if ((i2 & 4) != 0) {
            u7cVarArr[i] = this.I.e0(100, 5);
            i4 = 101;
            i++;
        }
        u7c[] u7cVarArr2 = (u7c[]) gic.V(i, this.J);
        this.J = u7cVarArr2;
        for (u7c u7cVar : u7cVarArr2) {
            u7cVar.g(Q);
        }
        List list = this.c;
        this.K = new u7c[list.size()];
        while (i3 < this.K.length) {
            u7c e0 = this.I.e0(i4, 3);
            e0.g((cr4) list.get(i3));
            this.K[i3] = e0;
            i3++;
            i4++;
        }
    }

    public final void h() {
        this.s = (byte) 0;
        this.v = 0;
    }

    public final void j(j4a j4aVar, t21 t21Var) {
        this.I.m0(j4aVar);
        this.L = true;
        t21Var.a = this.O;
        h();
    }

    public final void m(long r56) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yt4.m(long):void");
    }

    @Override
    public final ea4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}

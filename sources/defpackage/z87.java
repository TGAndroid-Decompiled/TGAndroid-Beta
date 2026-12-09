package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
public final class z87 implements qz6, pz6 {
    public final qz6[] a;
    public final boolean[] b;
    public final IdentityHashMap c;
    public final ArrayList d = new ArrayList();
    public final HashMap e = new HashMap();
    public pz6 f;
    public gac h;
    public qz6[] n;
    public jt2 r;

    public z87(um7 um7Var, long[] jArr, qz6... qz6VarArr) {
        this.a = qz6VarArr;
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        this.r = new jt2(mh9Var, mh9Var);
        this.c = new IdentityHashMap();
        this.n = new qz6[0];
        this.b = new boolean[qz6VarArr.length];
        for (int i = 0; i < qz6VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new f0c(qz6VarArr[i], j);
            }
        }
    }

    @Override
    public final void a(qz6 qz6Var) {
        ArrayList arrayList = this.d;
        arrayList.remove(qz6Var);
        if (!arrayList.isEmpty()) {
            return;
        }
        qz6[] qz6VarArr = this.a;
        int i = 0;
        for (qz6 qz6Var2 : qz6VarArr) {
            i += qz6Var2.r().a;
        }
        fac[] facVarArr = new fac[i];
        int i2 = 0;
        for (int i3 = 0; i3 < qz6VarArr.length; i3++) {
            gac r = qz6VarArr[i3].r();
            int i4 = r.a;
            int i5 = 0;
            while (i5 < i4) {
                fac a = r.a(i5);
                int i6 = a.a;
                ur4[] ur4VarArr = new ur4[i6];
                int i7 = 0;
                while (i7 < i6) {
                    ur4 ur4Var = a.d[i7];
                    tr4 a2 = ur4Var.a();
                    String str = ur4Var.n;
                    qz6[] qz6VarArr2 = qz6VarArr;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i3);
                    sb.append(":");
                    String str2 = ur4Var.a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sb.append(str2);
                    a2.a = sb.toString();
                    if (str != null) {
                        a2.m = i3 + ":" + str;
                    }
                    ur4VarArr[i7] = new ur4(a2);
                    i7++;
                    qz6VarArr = qz6VarArr2;
                }
                qz6[] qz6VarArr3 = qz6VarArr;
                fac facVar = new fac(i3 + ":" + a.b, ur4VarArr);
                this.e.put(facVar, a);
                facVarArr[i2] = facVar;
                i5++;
                i2++;
                qz6VarArr = qz6VarArr3;
            }
        }
        this.h = new gac(facVarArr);
        pz6 pz6Var = this.f;
        pz6Var.getClass();
        pz6Var.a(this);
    }

    @Override
    public final long c(n94[] n94VarArr, boolean[] zArr, x0a[] x0aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        x0a x0aVar;
        int[] iArr;
        Integer num;
        int intValue;
        int[] iArr2 = new int[n94VarArr.length];
        int[] iArr3 = new int[n94VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = n94VarArr.length;
            identityHashMap = this.c;
            if (i2 >= length) {
                break;
            }
            x0a x0aVar2 = x0aVarArr[i2];
            if (x0aVar2 == null) {
                num = null;
            } else {
                num = (Integer) identityHashMap.get(x0aVar2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr2[i2] = intValue;
            n94 n94Var = n94VarArr[i2];
            if (n94Var != null) {
                String str = n94Var.c().b;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = n94VarArr.length;
        x0a[] x0aVarArr2 = new x0a[length2];
        x0a[] x0aVarArr3 = new x0a[n94VarArr.length];
        n94[] n94VarArr2 = new n94[n94VarArr.length];
        qz6[] qz6VarArr = this.a;
        ArrayList arrayList = new ArrayList(qz6VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < qz6VarArr.length) {
            int i4 = i;
            while (i4 < n94VarArr.length) {
                if (iArr2[i4] == i3) {
                    x0aVar = x0aVarArr[i4];
                } else {
                    x0aVar = null;
                }
                x0aVarArr3[i4] = x0aVar;
                if (iArr3[i4] == i3) {
                    n94 n94Var2 = n94VarArr[i4];
                    n94Var2.getClass();
                    iArr = iArr2;
                    fac facVar = (fac) this.e.get(n94Var2.c());
                    facVar.getClass();
                    n94VarArr2[i4] = new y87(n94Var2, facVar);
                } else {
                    iArr = iArr2;
                    n94VarArr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            qz6[] qz6VarArr2 = qz6VarArr;
            int i5 = i3;
            long c = qz6VarArr2[i3].c(n94VarArr2, zArr, x0aVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = c;
            } else if (c != j2) {
                bqb.d("Children enabled at different positions.");
                return 0L;
            }
            boolean z = false;
            for (int i6 = 0; i6 < n94VarArr.length; i6++) {
                boolean z2 = true;
                if (iArr3[i6] == i5) {
                    x0a x0aVar3 = x0aVarArr3[i6];
                    x0aVar3.getClass();
                    x0aVarArr2[i6] = x0aVarArr3[i6];
                    identityHashMap.put(x0aVar3, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    if (x0aVarArr3[i6] != null) {
                        z2 = false;
                    }
                    p5f.p(z2);
                }
            }
            if (z) {
                arrayList.add(qz6VarArr2[i5]);
            }
            i3 = i5 + 1;
            qz6VarArr = qz6VarArr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(x0aVarArr2, i7, x0aVarArr, i7, length2);
        this.n = (qz6[]) arrayList.toArray(new qz6[i7]);
        this.r = new jt2(arrayList, z1f.b(arrayList, new y41((byte) 16)));
        return j2;
    }

    @Override
    public final void d() {
        for (qz6 qz6Var : this.a) {
            qz6Var.d();
        }
    }

    @Override
    public final boolean e() {
        return this.r.e();
    }

    @Override
    public final long g() {
        return this.r.g();
    }

    @Override
    public final long i(long j, x6a x6aVar) {
        qz6 qz6Var;
        qz6[] qz6VarArr = this.n;
        if (qz6VarArr.length > 0) {
            qz6Var = qz6VarArr[0];
        } else {
            qz6Var = this.a[0];
        }
        return qz6Var.i(j, x6aVar);
    }

    @Override
    public final void k() {
        for (qz6 qz6Var : this.a) {
            qz6Var.k();
        }
    }

    @Override
    public final long l(long j) {
        long l = this.n[0].l(j);
        int i = 1;
        while (true) {
            qz6[] qz6VarArr = this.n;
            if (i < qz6VarArr.length) {
                if (qz6VarArr[i].l(l) == l) {
                    i++;
                } else {
                    bqb.d("Unexpected child seekToUs result.");
                    return 0L;
                }
            } else {
                return l;
            }
        }
    }

    @Override
    public final void m(long j) {
        for (qz6 qz6Var : this.n) {
            qz6Var.m(j);
        }
    }

    @Override
    public final void o(iga igaVar) {
        qz6 qz6Var = (qz6) igaVar;
        pz6 pz6Var = this.f;
        pz6Var.getClass();
        pz6Var.o(this);
    }

    @Override
    public final long p() {
        long j;
        qz6 qz6Var;
        qz6[] qz6VarArr = this.n;
        int length = qz6VarArr.length;
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        while (i < length) {
            qz6 qz6Var2 = qz6VarArr[i];
            long p = qz6Var2.p();
            if (p != j2) {
                if (j3 == j2) {
                    qz6[] qz6VarArr2 = this.n;
                    int length2 = qz6VarArr2.length;
                    int i2 = 0;
                    while (true) {
                        j = j2;
                        if (i2 >= length2 || (qz6Var = qz6VarArr2[i2]) == qz6Var2) {
                            break;
                        } else if (qz6Var.l(p) == p) {
                            i2++;
                            j2 = j;
                        } else {
                            bqb.d("Unexpected child seekToUs result.");
                            return 0L;
                        }
                    }
                    j3 = p;
                } else {
                    j = j2;
                    if (p != j3) {
                        bqb.d("Conflicting discontinuities.");
                        return 0L;
                    }
                }
            } else {
                j = j2;
                if (j3 != j && qz6Var2.l(j3) != j3) {
                    bqb.d("Unexpected child seekToUs result.");
                    return 0L;
                }
            }
            i++;
            j2 = j;
        }
        return j3;
    }

    @Override
    public final void q(pz6 pz6Var, long j) {
        this.f = pz6Var;
        ArrayList arrayList = this.d;
        qz6[] qz6VarArr = this.a;
        Collections.addAll(arrayList, qz6VarArr);
        for (qz6 qz6Var : qz6VarArr) {
            qz6Var.q(this, j);
        }
    }

    @Override
    public final gac r() {
        gac gacVar = this.h;
        gacVar.getClass();
        return gacVar;
    }

    @Override
    public final boolean s(sg6 sg6Var) {
        ArrayList arrayList = this.d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((qz6) arrayList.get(i)).s(sg6Var);
            }
            return false;
        }
        return this.r.s(sg6Var);
    }

    @Override
    public final long t() {
        return this.r.t();
    }

    @Override
    public final void u(long j) {
        this.r.u(j);
    }
}

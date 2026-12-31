package defpackage;

import java.util.Arrays;
import java.util.HashMap;
public final class x9b implements ho3 {
    public final qab a;
    public final int b;
    public final long[] c;
    public final gab d;
    public final long[] e;
    public final long f;
    public final long g;
    public final int h;

    public x9b(qab qabVar, int i, long[] jArr, gab gabVar, long[] jArr2, long j, long j2, int i2) {
        this.a = qabVar;
        this.b = i;
        this.c = jArr;
        this.d = gabVar;
        this.e = jArr2;
        this.f = j;
        this.g = j2;
        this.h = i2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        int length;
        String str2;
        long j;
        long j2;
        int i;
        String str3;
        int i2;
        int i3;
        int[] iArr2 = iArr;
        qab qabVar = this.a;
        HashMap hashMap = qabVar.u;
        if (!qabVar.i) {
            if (this.b == qabVar.h) {
                qabVar.B();
                long j3 = this.c[0];
                if (j3 != Long.MAX_VALUE) {
                    qabVar.v = Math.min(qabVar.v, Math.max(j3, 1L));
                }
                gab gabVar = this.d;
                if (str == null) {
                    qabVar.I = null;
                    qabVar.o = null;
                    qabVar.A = false;
                    if (!qabVar.B) {
                        qabVar.z = false;
                        kab kabVar = qabVar.E;
                        if (kabVar != null) {
                            kabVar.q();
                            return;
                        }
                        return;
                    }
                    gabVar.c = true;
                    qabVar.q();
                    return;
                }
                qabVar.B = true;
                long[] jArr = this.e;
                long j4 = jArr[0];
                if (j4 >= qabVar.v) {
                    j4 = Long.MAX_VALUE;
                }
                StringBuilder sb = new StringBuilder();
                if (iArr2 == null) {
                    length = 0;
                } else {
                    length = iArr2.length;
                }
                int[] iArr3 = new int[length];
                int i4 = 0;
                int i5 = 0;
                int i6 = -1;
                while (iArr2 != null) {
                    if (i5 + 3 >= iArr2.length) {
                        break;
                    }
                    int i7 = i5 + 2;
                    long j5 = this.f;
                    long j6 = j5 + ((iArr2[i7] + iArr2[i]) / 2);
                    if (j6 >= this.g && j6 < j4 && iArr[i5] >= 0) {
                        int i8 = i5 + 1;
                        if (iArr[i8] <= str.length() && iArr[i5] < iArr[i8]) {
                            if (sb.length() > 0) {
                                if (i6 == i5 - 4 && (i2 = iArr[i5 - 3]) <= (i3 = iArr[i5])) {
                                    str3 = str.substring(i2, i3);
                                } else {
                                    str3 = " ";
                                }
                                sb.append(str3);
                            }
                            iArr3[i4] = sb.length();
                            sb.append((CharSequence) str, iArr[i5], iArr[i8]);
                            iArr3[i4 + 1] = sb.length();
                            int i9 = i4 + 3;
                            iArr3[i4 + 2] = (int) (j5 + iArr[i7]);
                            i4 += 4;
                            iArr3[i9] = (int) (j5 + iArr[i]);
                            i6 = i5;
                        }
                    }
                    i5 += 4;
                    iArr2 = iArr;
                }
                gabVar.a = sb.toString();
                gabVar.b = Arrays.copyOf(iArr3, i4);
                int i10 = this.h;
                if (z) {
                    if (jArr[0] < qabVar.v) {
                        hashMap.put(Integer.valueOf(i10 + 1), Long.valueOf(jArr[0]));
                    }
                    gabVar.c = true;
                    qabVar.I = null;
                    qabVar.o = null;
                    qabVar.A = false;
                    qabVar.m = -1;
                    if (qabVar.q != null) {
                        jab jabVar = new jab();
                        jabVar.a = i10;
                        jabVar.b = qabVar.p();
                        Long l = (Long) hashMap.get(Integer.valueOf(i10));
                        Long l2 = (Long) hashMap.get(Integer.valueOf(i10 + 1));
                        long j7 = -1;
                        if (l != null) {
                            j = l.longValue();
                        } else {
                            j = -1;
                        }
                        jabVar.c = j;
                        if (l2 != null) {
                            j2 = l2.longValue();
                        } else {
                            j2 = -1;
                        }
                        jabVar.d = j2;
                        long j8 = qabVar.v;
                        if (j8 != Long.MAX_VALUE) {
                            j7 = j8;
                        }
                        jabVar.e = j7;
                        jabVar.f = gabVar.a;
                        jabVar.g = gabVar.b;
                        jabVar.h = true;
                        jabVar.i = qabVar.f.o();
                        cof cofVar = qabVar.q;
                        wi7 wi7Var = cofVar.a;
                        wi7Var.a.b(new tc2(wi7Var, cofVar.b, cofVar.c, jabVar, cofVar.d));
                    }
                }
                if (z && (str2 = qabVar.L) != null) {
                    pab pabVar = (pab) qabVar.D(str2).get(Integer.valueOf(i10));
                    gab gabVar2 = (gab) qabVar.t.get(Integer.valueOf(i10));
                    if (pabVar != null && gabVar2 != null) {
                        qabVar.b(i10, gabVar2, pabVar);
                    }
                    qabVar.r();
                }
                qabVar.t();
                if (z) {
                    qabVar.q();
                }
            }
        }
    }
}

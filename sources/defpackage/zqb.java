package defpackage;

import java.util.Arrays;
import java.util.HashMap;
public final class zqb implements et3 {
    public final qrb a;
    public final int b;
    public final long[] c;
    public final hrb d;
    public final long[] e;
    public final long f;
    public final long g;
    public final int h;

    public zqb(qrb qrbVar, int i, long[] jArr, hrb hrbVar, long[] jArr2, long j, long j2, int i2) {
        this.a = qrbVar;
        this.b = i;
        this.c = jArr;
        this.d = hrbVar;
        this.e = jArr2;
        this.f = j;
        this.g = j2;
        this.h = i2;
    }

    @Override
    public final void a(String str, int[] iArr, boolean z) {
        int length;
        long j;
        long j2;
        int i;
        String str2;
        int i2;
        int i3;
        int[] iArr2 = iArr;
        qrb qrbVar = this.a;
        HashMap hashMap = qrbVar.u;
        if (!qrbVar.i) {
            if (this.b == qrbVar.h) {
                qrbVar.v();
                long j3 = this.c[0];
                if (j3 != Long.MAX_VALUE) {
                    qrbVar.v = Math.min(qrbVar.v, Math.max(j3, 1L));
                }
                hrb hrbVar = this.d;
                if (str == null) {
                    qrbVar.I = null;
                    qrbVar.o = null;
                    qrbVar.A = false;
                    if (!qrbVar.B) {
                        qrbVar.z = false;
                        lrb lrbVar = qrbVar.E;
                        if (lrbVar != null) {
                            lrbVar.B();
                            return;
                        }
                        return;
                    }
                    hrbVar.c = true;
                    qrbVar.o();
                    return;
                }
                qrbVar.B = true;
                long[] jArr = this.e;
                long j4 = jArr[0];
                if (j4 >= qrbVar.v) {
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
                                    str2 = str.substring(i2, i3);
                                } else {
                                    str2 = " ";
                                }
                                sb.append(str2);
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
                hrbVar.a = sb.toString();
                hrbVar.b = Arrays.copyOf(iArr3, i4);
                if (z) {
                    int i10 = (jArr[0] > qrbVar.v ? 1 : (jArr[0] == qrbVar.v ? 0 : -1));
                    int i11 = this.h;
                    if (i10 < 0) {
                        hashMap.put(Integer.valueOf(i11 + 1), Long.valueOf(jArr[0]));
                    }
                    hrbVar.c = true;
                    qrbVar.I = null;
                    qrbVar.o = null;
                    qrbVar.A = false;
                    qrbVar.m = -1;
                    if (qrbVar.q != null) {
                        krb krbVar = new krb();
                        krbVar.a = i11;
                        krbVar.b = qrbVar.n();
                        Long l = (Long) hashMap.get(Integer.valueOf(i11));
                        Long l2 = (Long) hashMap.get(Integer.valueOf(i11 + 1));
                        long j7 = -1;
                        if (l != null) {
                            j = l.longValue();
                        } else {
                            j = -1;
                        }
                        krbVar.c = j;
                        if (l2 != null) {
                            j2 = l2.longValue();
                        } else {
                            j2 = -1;
                        }
                        krbVar.d = j2;
                        long j8 = qrbVar.v;
                        if (j8 != Long.MAX_VALUE) {
                            j7 = j8;
                        }
                        krbVar.e = j7;
                        krbVar.f = hrbVar.a;
                        krbVar.g = hrbVar.b;
                        n2d n2dVar = qrbVar.q;
                        et7 et7Var = n2dVar.a;
                        et7Var.a.b(new tg2(et7Var, n2dVar.b, n2dVar.c, krbVar, n2dVar.d));
                    }
                }
                qrbVar.q();
                if (z) {
                    qrbVar.o();
                }
            }
        }
    }
}

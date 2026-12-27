package defpackage;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
public abstract class zj3 {
    public static final Object[] a = new Object[0];

    public static void a(re reVar, re reVar2) {
        boolean o0;
        int[] iArr = {0};
        do {
            o0 = reVar.o0(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int v0 = reVar.v0(iArr, 2);
            if (v0 != 0) {
                if (v0 != 1) {
                    if (v0 == 2) {
                        hs[] hsVarArr = new hs[2];
                        ak3.d(reVar, iArr, hsVarArr);
                        b(reVar, iArr, reVar2, hsVarArr[0], hsVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", zj3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    b(reVar, iArr, reVar2, ps4.e, ks4.e);
                }
            } else {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int l0 = (reVar.l0(i) & 255) + ((reVar.l0(i + 1) & 255) << 8);
                int i2 = i + 4;
                reVar2.getClass();
                byte[] array = ((ByteBuffer) reVar.c).array();
                int capacity = ((ByteBuffer) reVar2.c).capacity();
                int i3 = reVar2.b + l0;
                if (capacity < i3) {
                    reVar2.h0(i3 + 1024);
                }
                ((ByteBuffer) reVar2.c).put(array, i2, l0);
                reVar2.b += l0;
                iArr[0] = (i2 + l0) << 3;
            }
            if (reVar.b <= iArr[0] / 8) {
                o0 = true;
                continue;
            }
        } while (!o0);
    }

    public static void b(re reVar, int[] iArr, re reVar2, hs hsVar, hs hsVar2) {
        while (true) {
            int q = hsVar.q(reVar, iArr);
            if (q == 256) {
                return;
            }
            if (q >= 0 && q <= 255) {
                reVar2.t0(q);
            } else {
                int e = ak3.e(reVar, iArr, q);
                int c = ak3.c(reVar, iArr, hsVar2);
                int i = reVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = reVar2.l0(i4);
                    i3++;
                    i4++;
                }
                reVar2.u0(bArr);
            }
        }
    }

    public static final Object[] c(Collection collection) {
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArr = new Object[size];
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    objArr[i] = it.next();
                    if (i2 >= objArr.length) {
                        if (!it.hasNext()) {
                            return objArr;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr = Arrays.copyOf(objArr, i3);
                    } else if (!it.hasNext()) {
                        return Arrays.copyOf(objArr, i2);
                    }
                    i = i2;
                }
            }
        }
        return a;
    }

    public static final Object[] d(Collection collection, Object[] objArr) {
        Object[] objArr2;
        int size = collection.size();
        int i = 0;
        if (size == 0) {
            if (objArr.length > 0) {
                objArr[0] = null;
                return objArr;
            }
        } else {
            Iterator it = collection.iterator();
            if (!it.hasNext()) {
                if (objArr.length > 0) {
                    objArr[0] = null;
                }
            } else {
                if (size <= objArr.length) {
                    objArr2 = objArr;
                } else {
                    Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    newInstance.getClass();
                    objArr2 = (Object[]) newInstance;
                }
                while (true) {
                    int i2 = i + 1;
                    objArr2[i] = it.next();
                    if (i2 >= objArr2.length) {
                        if (!it.hasNext()) {
                            return objArr2;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr2 = Arrays.copyOf(objArr2, i3);
                    } else if (!it.hasNext()) {
                        if (objArr2 == objArr) {
                            objArr[i2] = null;
                            return objArr;
                        }
                        return Arrays.copyOf(objArr2, i2);
                    }
                    i = i2;
                }
            }
        }
        return objArr;
    }
}

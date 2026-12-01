package defpackage;

import j$.util.Objects;
import java.util.Arrays;
import java.util.Set;
public abstract class xsd extends u9d implements Set, j$.util.Set {
    public static final int r = 0;
    public transient hsd n;

    public static xsd y(int i, Object... objArr) {
        if (i != 0) {
            if (i != 1) {
                int z = z(i);
                Object[] objArr2 = new Object[z];
                int i2 = z - 1;
                int i3 = 0;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    Object obj = objArr[i5];
                    if (obj != null) {
                        int hashCode = obj.hashCode();
                        int rotateLeft = (int) (Integer.rotateLeft((int) (hashCode * (-862048943)), 15) * 461845907);
                        while (true) {
                            int i6 = rotateLeft & i2;
                            Object obj2 = objArr2[i6];
                            if (obj2 == null) {
                                objArr[i4] = obj;
                                objArr2[i6] = obj;
                                i3 += hashCode;
                                i4++;
                                break;
                            } else if (!obj2.equals(obj)) {
                                rotateLeft++;
                            }
                        }
                    } else {
                        u5d.j(nm9.j(i5, "at index "));
                        return null;
                    }
                }
                Arrays.fill(objArr, i4, i, (Object) null);
                if (i4 == 1) {
                    Object obj3 = objArr[0];
                    Objects.requireNonNull(obj3);
                    return new jxd(obj3);
                }
                if (z(i4) < z / 2) {
                    return y(i4, objArr);
                }
                if (i4 <= 0) {
                    objArr = Arrays.copyOf(objArr, i4);
                }
                return new fwd(i3, i2, i4, objArr, objArr2);
            }
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new jxd(obj4);
        }
        return fwd.G;
    }

    public static int z(int i) {
        int max = Math.max(i, 2);
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1);
            do {
                highestOneBit <<= 1;
            } while (highestOneBit * 0.7d < max);
            return highestOneBit;
        } else if (max < 1073741824) {
            return 1073741824;
        } else {
            te6.i("collection too large");
            return 0;
        }
    }

    public hsd A() {
        hsd hsdVar = this.n;
        if (hsdVar == null) {
            hsd B = B();
            this.n = B;
            return B;
        }
        return hsdVar;
    }

    public hsd B() {
        Object[] array = toArray(u9d.f);
        nqd nqdVar = hsd.n;
        return hsd.A(array.length, array);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof xsd) || !(this instanceof fwd) || !(((xsd) obj) instanceof fwd) || ((fwd) this).w == obj.hashCode()) {
                if (obj != this) {
                    if (obj instanceof Set) {
                        Set set = (Set) obj;
                        try {
                            if (size() == set.size()) {
                                if (containsAll(set)) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        } catch (ClassCastException | NullPointerException unused) {
                            return false;
                        }
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return qbf.a(this);
    }
}

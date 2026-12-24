package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public class w2 implements Iterator {
    public final byte a;
    public int b;
    public final Object c;

    public w2(Object[] objArr) {
        this.a = (byte) 1;
        objArr.getClass();
        this.c = objArr;
    }

    @Override
    public final boolean hasNext() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (this.b >= ((z2) obj).c()) {
                    return false;
                }
                return true;
            case 1:
                if (this.b >= ((Object[]) obj).length) {
                    return false;
                }
                return true;
            default:
                if (this.b >= ((pz) obj).a) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final Object next() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (hasNext()) {
                    int i = this.b;
                    this.b = i + 1;
                    return ((z2) obj).get(i);
                }
                ad5.n();
                return null;
            case 1:
                try {
                    int i2 = this.b;
                    this.b = i2 + 1;
                    return ((Object[]) obj)[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.b--;
                    throw new NoSuchElementException(e.getMessage());
                }
            default:
                pz pzVar = (pz) obj;
                String[] strArr = pzVar.c;
                int i3 = this.b;
                String str = strArr[i3];
                String str2 = pzVar.b[i3];
                if (str == null) {
                    str = "";
                }
                ?? obj2 = new Object();
                if (str2 != null) {
                    obj2.a = str2.trim();
                    if (str2.length() != 0) {
                        obj2.b = str;
                        obj2.c = pzVar;
                        this.b++;
                        return obj2;
                    }
                    vi6.i("String must not be empty");
                    return null;
                }
                vi6.i("Object must not be null");
                return null;
        }
    }

    @Override
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                pz pzVar = (pz) this.c;
                int i = this.b;
                int i2 = i - 1;
                this.b = i2;
                int i3 = pzVar.a;
                if (i2 < i3) {
                    int i4 = (i3 - i2) - 1;
                    if (i4 > 0) {
                        String[] strArr = pzVar.b;
                        System.arraycopy(strArr, i, strArr, i2, i4);
                        String[] strArr2 = pzVar.c;
                        System.arraycopy(strArr2, i, strArr2, i2, i4);
                    }
                    int i5 = pzVar.a - 1;
                    pzVar.a = i5;
                    pzVar.b[i5] = null;
                    pzVar.c[i5] = null;
                    return;
                }
                vi6.i("Must be false");
                return;
        }
    }

    public w2(z2 z2Var) {
        this.a = (byte) 0;
        this.c = z2Var;
    }

    public w2(pz pzVar) {
        this.a = (byte) 2;
        this.c = pzVar;
        this.b = 0;
    }
}

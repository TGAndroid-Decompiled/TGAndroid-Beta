package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
public final class vw4 extends AbstractList implements RandomAccess {
    public final fw4[] a;
    public final yw4 b;

    public vw4(fw4[] fw4VarArr, yw4 yw4Var) {
        this.a = fw4VarArr;
        this.b = yw4Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override
    public final Object get(int i) {
        return this.b.a(this.a[i]);
    }

    @Override
    public final int indexOf(Object obj) {
        fw4 fw4Var;
        if (obj instanceof ms6) {
            fw4Var = this.b.b((ms6) obj);
        } else {
            fw4Var = null;
        }
        if (fw4Var != null) {
            c23 c23Var = fw4.k;
            fw4[] fw4VarArr = this.a;
            int binarySearch = Arrays.binarySearch(fw4VarArr, fw4Var, c23Var);
            if (binarySearch >= 0 && fw4VarArr[binarySearch] == fw4Var) {
                return binarySearch;
            }
            for (int i = 0; i < fw4VarArr.length; i++) {
                if (fw4VarArr[i].a == fw4Var.a) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    @Override
    public final int lastIndexOf(Object obj) {
        return indexOf(obj);
    }

    @Override
    public final int size() {
        return this.a.length;
    }
}

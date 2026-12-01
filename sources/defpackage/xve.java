package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class xve {
    public static final Object a(cn7 cn7Var, mo8 mo8Var, Serializable serializable) {
        cn7Var.getClass();
        mo8Var.getClass();
        Object obj = cn7Var.a.get(mo8Var);
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            obj = Arrays.copyOf(bArr, bArr.length);
        }
        if (obj == null) {
            return serializable;
        }
        return obj;
    }
}

package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class xue {
    public static final Object a(dm7 dm7Var, kn8 kn8Var, Serializable serializable) {
        dm7Var.getClass();
        kn8Var.getClass();
        Object obj = dm7Var.a.get(kn8Var);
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

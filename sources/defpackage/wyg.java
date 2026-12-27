package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class wyg {
    public static final Object a(mx7 mx7Var, x09 x09Var, Serializable serializable) {
        mx7Var.getClass();
        x09Var.getClass();
        Object obj = mx7Var.a.get(x09Var);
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

package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class zwe {
    public static final Object a(tn7 tn7Var, fp8 fp8Var, Serializable serializable) {
        tn7Var.getClass();
        fp8Var.getClass();
        Object obj = tn7Var.a.get(fp8Var);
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

package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public abstract class ywe {
    public static final Object a(sn7 sn7Var, ep8 ep8Var, Serializable serializable) {
        sn7Var.getClass();
        ep8Var.getClass();
        Object obj = sn7Var.a.get(ep8Var);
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

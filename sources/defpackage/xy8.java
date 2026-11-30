package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class xy8 implements v34 {
    public final byte a;
    public final HashMap b;
    public final HashMap c;

    public xy8(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            case 3:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            default:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
        }
    }

    @Override
    public final v34 a(Class cls, us7 us7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, us7Var);
                hashMap.remove(cls);
                return this;
            case 2:
                hashMap2.put(cls, us7Var);
                hashMap.remove(cls);
                return this;
            default:
                hashMap2.put(cls, us7Var);
                hashMap.remove(cls);
                return this;
        }
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        wy8 wy8Var = new wy8(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        us7 us7Var = (us7) hashMap2.get(obj.getClass());
        if (us7Var != null) {
            us7Var.a(obj, wy8Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public xy8(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}

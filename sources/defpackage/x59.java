package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class x59 implements n64 {
    public final HashMap a;
    public final HashMap b;

    public x59() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override
    public final n64 a(Class cls, gz7 gz7Var) {
        this.a.put(cls, gz7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        w59 w59Var = new w59(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        gz7 gz7Var = (gz7) hashMap2.get(obj.getClass());
        if (gz7Var != null) {
            gz7Var.a(obj, w59Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public x59(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}

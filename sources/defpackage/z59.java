package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class z59 implements n64 {
    public final HashMap a;
    public final HashMap b;

    public z59() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override
    public final n64 a(Class cls, iz7 iz7Var) {
        this.a.put(cls, iz7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        y59 y59Var = new y59(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        iz7 iz7Var = (iz7) hashMap2.get(obj.getClass());
        if (iz7Var != null) {
            iz7Var.a(obj, y59Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public z59(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}

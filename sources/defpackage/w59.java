package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
public final class w59 implements m64 {
    public final HashMap a;
    public final HashMap b;

    public w59() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override
    public final m64 a(Class cls, fz7 fz7Var) {
        this.a.put(cls, fz7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        v59 v59Var = new v59(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        fz7 fz7Var = (fz7) hashMap2.get(obj.getClass());
        if (fz7Var != null) {
            fz7Var.a(obj, v59Var);
            return;
        }
        Class<?> cls = obj.getClass();
        throw new RuntimeException("No encoder for " + cls);
    }

    public w59(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}

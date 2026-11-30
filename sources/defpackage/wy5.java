package defpackage;

import java.util.Map;
public final class wy5 implements cu7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                du7 du7Var = (du7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                du7 du7Var2 = (du7) obj2;
                du7Var2.a(f09.f, entry.getKey());
                du7Var2.a(f09.g, entry.getValue());
                return;
            default:
                du7 du7Var3 = (du7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}

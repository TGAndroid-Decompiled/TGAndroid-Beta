package defpackage;

import java.util.Map;
public final class y06 implements gx7 {
    public final byte a;

    @Override
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                hx7 hx7Var = (hx7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                hx7 hx7Var2 = (hx7) obj2;
                hx7Var2.a(h39.f, entry.getKey());
                hx7Var2.a(h39.g, entry.getValue());
                return;
            default:
                hx7 hx7Var3 = (hx7) obj2;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}

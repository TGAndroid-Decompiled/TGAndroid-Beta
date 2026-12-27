package defpackage;

import java.util.Collection;
import java.util.Map;
public final class z06 extends o06 {
    public final u06 b;

    public z06(u06 u06Var) {
        this.b = u06Var;
    }

    @Override
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            Collection collection = (Collection) this.b.a().get(key);
            if (collection != null && collection.contains(value)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final jee iterator() {
        u06 u06Var = this.b;
        u06Var.getClass();
        return new y06(u06Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}

package defpackage;

import java.util.Collection;
import java.util.Map;
public final class yq5 extends mq5 {
    public final tq5 b;

    public yq5(tq5 tq5Var) {
        this.b = tq5Var;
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
    public final tdc iterator() {
        tq5 tq5Var = this.b;
        tq5Var.getClass();
        return new xq5(tq5Var);
    }

    @Override
    public final int size() {
        return this.b.f;
    }
}

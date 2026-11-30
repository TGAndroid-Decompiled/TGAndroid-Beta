package defpackage;

import java.util.Map;
public final class ym6 implements gt4 {
    public final an6 a;

    public ym6(an6 an6Var) {
        this.a = an6Var;
    }

    @Override
    public final Object apply(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        an6 an6Var = this.a;
        an6Var.getClass();
        entry.getClass();
        return new xm6(entry, an6Var);
    }
}

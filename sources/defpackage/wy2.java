package defpackage;

import j$.util.function.BiConsumer$CC;
import java.util.List;
import java.util.function.BiConsumer;
public final class wy2 implements BiConsumer {
    public final byte a;
    public final oy0 b;

    public wy2(oy0 oy0Var, byte b) {
        this.a = b;
        this.b = oy0Var;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        oy0 oy0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ((az2) oy0Var).W1.addAll((List) obj2);
                return;
            default:
                String str2 = (String) obj;
                ((e5a) oy0Var).f2.addAll((List) obj2);
                return;
        }
    }

    public final BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}

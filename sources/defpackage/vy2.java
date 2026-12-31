package defpackage;

import j$.util.function.BiConsumer$CC;
import java.util.List;
import java.util.function.BiConsumer;
public final class vy2 implements BiConsumer {
    public final byte a;
    public final sz0 b;

    public vy2(sz0 sz0Var, byte b) {
        this.a = b;
        this.b = sz0Var;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        byte b = this.a;
        sz0 sz0Var = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ((zy2) sz0Var).V1.addAll((List) obj2);
                return;
            default:
                String str2 = (String) obj;
                ((q6a) sz0Var).e2.addAll((List) obj2);
                return;
        }
    }

    public final BiConsumer andThen(BiConsumer biConsumer) {
        byte b = this.a;
        return BiConsumer$CC.$default$andThen(this, biConsumer);
    }
}

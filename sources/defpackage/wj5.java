package defpackage;

import java.util.LinkedHashMap;
public final class wj5 implements nr3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public wj5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((xj5) this.b).c.removeCallbacks((w0c) this.c);
                return;
            default:
                String str = (String) this.b;
                po7 po7Var = (po7) this.c;
                synchronized (qo7.b) {
                    LinkedHashMap linkedHashMap = qo7.c;
                    qo7 qo7Var = (qo7) linkedHashMap.get(str);
                    if (qo7Var != null) {
                        qo7Var.a.remove(po7Var);
                        if (qo7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            qo7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}

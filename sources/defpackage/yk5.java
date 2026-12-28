package defpackage;

import java.util.LinkedHashMap;
public final class yk5 implements ts3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public yk5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((zk5) this.b).c.removeCallbacks((tne) this.c);
                return;
            default:
                String str = (String) this.b;
                pp7 pp7Var = (pp7) this.c;
                synchronized (qp7.b) {
                    LinkedHashMap linkedHashMap = qp7.c;
                    qp7 qp7Var = (qp7) linkedHashMap.get(str);
                    if (qp7Var != null) {
                        qp7Var.a.remove(pp7Var);
                        if (qp7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            qp7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}

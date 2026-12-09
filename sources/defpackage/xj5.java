package defpackage;

import java.util.LinkedHashMap;
public final class xj5 implements or3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public xj5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((yj5) this.b).c.removeCallbacks((b1c) this.c);
                return;
            default:
                String str = (String) this.b;
                cp7 cp7Var = (cp7) this.c;
                synchronized (dp7.b) {
                    LinkedHashMap linkedHashMap = dp7.c;
                    dp7 dp7Var = (dp7) linkedHashMap.get(str);
                    if (dp7Var != null) {
                        dp7Var.a.remove(cp7Var);
                        if (dp7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            dp7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}

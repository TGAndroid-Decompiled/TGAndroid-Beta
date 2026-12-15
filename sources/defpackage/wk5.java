package defpackage;

import java.util.LinkedHashMap;
public final class wk5 implements es3 {
    public final byte a;
    public final Object b;
    public final Object c;

    public wk5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void dispose() {
        switch (this.a) {
            case 0:
                ((xk5) this.b).c.removeCallbacks((z2c) this.c);
                return;
            default:
                String str = (String) this.b;
                rp7 rp7Var = (rp7) this.c;
                synchronized (sp7.b) {
                    LinkedHashMap linkedHashMap = sp7.c;
                    sp7 sp7Var = (sp7) linkedHashMap.get(str);
                    if (sp7Var != null) {
                        sp7Var.a.remove(rp7Var);
                        if (sp7Var.a.isEmpty()) {
                            linkedHashMap.remove(str);
                            sp7Var.stopWatching();
                        }
                    }
                }
                return;
        }
    }
}

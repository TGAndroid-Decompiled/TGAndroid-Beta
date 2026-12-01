package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class wo8 extends yw4 {
    private static final wo8 DEFAULT_INSTANCE;
    private static volatile o28 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private pu5 strings_ = h19.d;

    static {
        wo8 wo8Var = new wo8();
        DEFAULT_INSTANCE = wo8Var;
        yw4.j(wo8.class, wo8Var);
    }

    public static wo8 m() {
        return DEFAULT_INSTANCE;
    }

    public static vo8 o() {
        return (vo8) ((ww4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        o28 o28Var;
        switch (yo8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new l79(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new wo8();
            case 4:
                return new ww4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                o28 o28Var2 = PARSER;
                if (o28Var2 == null) {
                    synchronized (wo8.class) {
                        o28 o28Var3 = PARSER;
                        o28Var = o28Var3;
                        if (o28Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            o28Var = obj;
                        }
                    }
                    return o28Var;
                }
                return o28Var2;
            default:
                s5d.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        pu5 pu5Var = this.strings_;
        boolean z = ((t3) pu5Var).a;
        h19 h19Var = pu5Var;
        if (!z) {
            int size = pu5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            h19 j = ((h19) pu5Var).j(i);
            this.strings_ = j;
            h19Var = j;
        }
        Charset charset = qu5.a;
        if (h19Var instanceof ArrayList) {
            ((ArrayList) h19Var).ensureCapacity(set.size() + h19Var.size());
        }
        int size2 = h19Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (h19Var.size() - size2) + " is null.";
                for (int size3 = h19Var.size() - 1; size3 >= size2; size3--) {
                    h19Var.remove(size3);
                }
                s5d.j(str);
                return;
            }
            h19Var.add(obj);
        }
    }

    public final pu5 n() {
        return this.strings_;
    }
}

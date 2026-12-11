package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class xr8 extends jy4 {
    private static final xr8 DEFAULT_INSTANCE;
    private static volatile q58 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private zw5 strings_ = p49.d;

    static {
        xr8 xr8Var = new xr8();
        DEFAULT_INSTANCE = xr8Var;
        jy4.j(xr8.class, xr8Var);
    }

    public static xr8 m() {
        return DEFAULT_INSTANCE;
    }

    public static wr8 o() {
        return (wr8) ((hy4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        q58 q58Var;
        switch (zr8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new ta9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new xr8();
            case 4:
                return new hy4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                q58 q58Var2 = PARSER;
                if (q58Var2 == null) {
                    synchronized (xr8.class) {
                        q58 q58Var3 = PARSER;
                        q58Var = q58Var3;
                        if (q58Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            q58Var = obj;
                        }
                    }
                    return q58Var;
                }
                return q58Var2;
            default:
                t8d.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        zw5 zw5Var = this.strings_;
        boolean z = ((t3) zw5Var).a;
        p49 p49Var = zw5Var;
        if (!z) {
            int size = zw5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            p49 j = ((p49) zw5Var).j(i);
            this.strings_ = j;
            p49Var = j;
        }
        Charset charset = ax5.a;
        if (p49Var instanceof ArrayList) {
            ((ArrayList) p49Var).ensureCapacity(set.size() + p49Var.size());
        }
        int size2 = p49Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (p49Var.size() - size2) + " is null.";
                for (int size3 = p49Var.size() - 1; size3 >= size2; size3--) {
                    p49Var.remove(size3);
                }
                t8d.i(str);
                return;
            }
            p49Var.add(obj);
        }
    }

    public final zw5 n() {
        return this.strings_;
    }
}

package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class zs8 extends az4 {
    private static final zs8 DEFAULT_INSTANCE;
    private static volatile v68 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private ar6 preferences_ = ar6.b;

    static {
        zs8 zs8Var = new zs8();
        DEFAULT_INSTANCE = zs8Var;
        az4.j(zs8.class, zs8Var);
    }

    public static xs8 n() {
        return (xs8) ((yy4) DEFAULT_INSTANCE.c(5));
    }

    public static zs8 o(FileInputStream fileInputStream) {
        zs8 zs8Var = DEFAULT_INSTANCE;
        gn2 gn2Var = new gn2(fileInputStream);
        ua4 a = ua4.a();
        az4 i = zs8Var.i();
        try {
            u59 u59Var = u59.c;
            u59Var.getClass();
            d3a a2 = u59Var.a(i.getClass());
            lg0 lg0Var = gn2Var.b;
            if (lg0Var == null) {
                lg0Var = new lg0(gn2Var);
            }
            a2.h(i, lg0Var, a);
            a2.c(i);
            if (az4.f(i, true)) {
                return (zs8) i;
            }
            throw new IOException(new njc().getMessage());
        } catch (my5 e) {
            if (e.a) {
                throw new IOException(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof my5) {
                throw ((my5) e2.getCause());
            }
            throw new IOException(e2.getMessage(), e2);
        } catch (njc e3) {
            throw new IOException(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof my5) {
                throw ((my5) e4.getCause());
            }
            throw e4;
        }
    }

    @Override
    public final Object c(int i) {
        v68 v68Var;
        switch (dt8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new yb9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", ys8.a});
            case 3:
                return new zs8();
            case 4:
                return new yy4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                v68 v68Var2 = PARSER;
                if (v68Var2 == null) {
                    synchronized (zs8.class) {
                        v68 v68Var3 = PARSER;
                        v68Var = v68Var3;
                        if (v68Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            v68Var = obj;
                        }
                    }
                    return v68Var;
                }
                return v68Var2;
            default:
                zad.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final ar6 m() {
        ar6 ar6Var = this.preferences_;
        if (!ar6Var.a) {
            ar6 c = ar6Var.c();
            this.preferences_ = c;
            return c;
        }
        return ar6Var;
    }
}

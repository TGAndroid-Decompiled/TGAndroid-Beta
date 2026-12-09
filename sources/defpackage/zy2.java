package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class zy2 implements nde {
    public final byte a;
    public Object b;
    public volatile Object c;

    public zy2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (nde) this.c;
                if (obj == pl2.f) {
                    obj = bh4.y("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return bh4.y("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        nde ndeVar = (nde) this.c;
        pl2 pl2Var = pl2.f;
        if (ndeVar != pl2Var) {
            synchronized (this) {
                if (((nde) this.c) != pl2Var) {
                    Object zza = ((nde) this.c).zza();
                    this.b = zza;
                    this.c = pl2Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public zy2(byte b) {
        this.a = b;
    }
}

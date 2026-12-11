package defpackage;

import java.util.concurrent.CopyOnWriteArraySet;
public final class wy2 implements gde {
    public final byte a;
    public Object b;
    public volatile Object c;

    public wy2() {
        this.a = (byte) 0;
        this.b = new CopyOnWriteArraySet();
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                Object obj = (gde) this.c;
                if (obj == pl2.f) {
                    obj = ah4.y("<supplier that returned ", String.valueOf(this.b), ">");
                }
                return ah4.y("Suppliers.memoize(", String.valueOf(obj), ")");
            default:
                return super.toString();
        }
    }

    @Override
    public final Object zza() {
        gde gdeVar = (gde) this.c;
        pl2 pl2Var = pl2.f;
        if (gdeVar != pl2Var) {
            synchronized (this) {
                if (((gde) this.c) != pl2Var) {
                    Object zza = ((gde) this.c).zza();
                    this.b = zza;
                    this.c = pl2Var;
                    return zza;
                }
            }
        }
        return this.b;
    }

    public wy2(byte b) {
        this.a = b;
    }
}

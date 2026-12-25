package defpackage;

import android.view.ViewGroup;
public final class z1c extends ViewGroup.MarginLayoutParams {
    public b2c a;
    public b2c b;

    public z1c() {
        super(-2, -2);
        b2c b2cVar = b2c.e;
        this.a = b2cVar;
        this.b = b2cVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = b2cVar;
        this.b = b2cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z1c.class != obj.getClass()) {
            return false;
        }
        z1c z1cVar = (z1c) obj;
        if (this.b.equals(z1cVar.b) && this.a.equals(z1cVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}

package defpackage;

import android.view.ViewGroup;
public final class xsb extends ViewGroup.MarginLayoutParams {
    public zsb a;
    public zsb b;

    public xsb() {
        super(-2, -2);
        zsb zsbVar = zsb.e;
        this.a = zsbVar;
        this.b = zsbVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = zsbVar;
        this.b = zsbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xsb.class != obj.getClass()) {
            return false;
        }
        xsb xsbVar = (xsb) obj;
        if (this.b.equals(xsbVar.b) && this.a.equals(xsbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}

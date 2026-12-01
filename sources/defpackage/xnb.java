package defpackage;

import android.view.ViewGroup;
public final class xnb extends ViewGroup.MarginLayoutParams {
    public znb a;
    public znb b;

    public xnb() {
        super(-2, -2);
        znb znbVar = znb.e;
        this.a = znbVar;
        this.b = znbVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = znbVar;
        this.b = znbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xnb.class != obj.getClass()) {
            return false;
        }
        xnb xnbVar = (xnb) obj;
        if (this.b.equals(xnbVar.b) && this.a.equals(xnbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}

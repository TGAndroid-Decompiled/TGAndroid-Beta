package defpackage;

import android.view.ViewGroup;
public final class ynb extends ViewGroup.MarginLayoutParams {
    public aob a;
    public aob b;

    public ynb() {
        super(-2, -2);
        aob aobVar = aob.e;
        this.a = aobVar;
        this.b = aobVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = aobVar;
        this.b = aobVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ynb.class != obj.getClass()) {
            return false;
        }
        ynb ynbVar = (ynb) obj;
        if (this.b.equals(ynbVar.b) && this.a.equals(ynbVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}

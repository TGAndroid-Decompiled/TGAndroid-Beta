package defpackage;

import android.view.ViewGroup;
public final class yge extends ViewGroup.MarginLayoutParams {
    public ahe a;
    public ahe b;

    public yge() {
        super(-2, -2);
        ahe aheVar = ahe.e;
        this.a = aheVar;
        this.b = aheVar;
        setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.a = aheVar;
        this.b = aheVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yge.class != obj.getClass()) {
            return false;
        }
        yge ygeVar = (yge) obj;
        if (this.b.equals(ygeVar.b) && this.a.equals(ygeVar.a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}

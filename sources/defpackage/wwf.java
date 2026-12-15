package defpackage;
public final class wwf {
    public static final wwf e = new wwf(new int[0], new Object[0], false);
    public final int[] a;
    public final Object[] b;
    public int c = -1;
    public boolean d;

    public wwf(int[] iArr, Object[] objArr, boolean z) {
        this.a = iArr;
        this.b = objArr;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof wwf)) {
            return false;
        }
        wwf wwfVar = (wwf) obj;
        return true;
    }

    public final int hashCode() {
        return 506991;
    }
}

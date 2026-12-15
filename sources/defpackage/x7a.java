package defpackage;
public final class x7a {
    public final a8a a;
    public final a8a b;

    public x7a(a8a a8aVar, a8a a8aVar2) {
        this.a = a8aVar;
        this.b = a8aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && x7a.class == obj.getClass()) {
                x7a x7aVar = (x7a) obj;
                if (this.a.equals(x7aVar.a) && this.b.equals(x7aVar.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        a8a a8aVar = this.a;
        sb.append(a8aVar);
        a8a a8aVar2 = this.b;
        if (a8aVar.equals(a8aVar2)) {
            str = "";
        } else {
            str = ", " + a8aVar2;
        }
        return o40.l(sb, str, "]");
    }
}

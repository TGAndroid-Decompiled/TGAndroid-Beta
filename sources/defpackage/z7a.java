package defpackage;
public final class z7a {
    public final c8a a;
    public final c8a b;

    public z7a(c8a c8aVar, c8a c8aVar2) {
        this.a = c8aVar;
        this.b = c8aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && z7a.class == obj.getClass()) {
                z7a z7aVar = (z7a) obj;
                if (this.a.equals(z7aVar.a) && this.b.equals(z7aVar.b)) {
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
        c8a c8aVar = this.a;
        sb.append(c8aVar);
        c8a c8aVar2 = this.b;
        if (c8aVar.equals(c8aVar2)) {
            str = "";
        } else {
            str = ", " + c8aVar2;
        }
        return o40.l(sb, str, "]");
    }
}

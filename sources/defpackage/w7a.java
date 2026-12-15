package defpackage;
public final class w7a {
    public final z7a a;
    public final z7a b;

    public w7a(z7a z7aVar, z7a z7aVar2) {
        this.a = z7aVar;
        this.b = z7aVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && w7a.class == obj.getClass()) {
                w7a w7aVar = (w7a) obj;
                if (this.a.equals(w7aVar.a) && this.b.equals(w7aVar.b)) {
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
        z7a z7aVar = this.a;
        sb.append(z7aVar);
        z7a z7aVar2 = this.b;
        if (z7aVar.equals(z7aVar2)) {
            str = "";
        } else {
            str = ", " + z7aVar2;
        }
        return o40.l(sb, str, "]");
    }
}

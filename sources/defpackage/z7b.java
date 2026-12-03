package defpackage;

import j$.util.Objects;
public final class z7b {
    public final String a;
    public final String b;
    public final a8b c;

    public z7b(String str, String str2, a8b a8bVar) {
        this.a = str;
        this.b = str2;
        this.c = a8bVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof z7b) {
                z7b z7bVar = (z7b) obj;
                if (this.a.equals(z7bVar.a) && this.b.equals(z7bVar.b) && this.c.equals(z7bVar.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}

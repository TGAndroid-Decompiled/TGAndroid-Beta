package defpackage;

import j$.util.Objects;
public final class w9b {
    public final String a;
    public final String b;
    public final x9b c;

    public w9b(String str, String str2, x9b x9bVar) {
        this.a = str;
        this.b = str2;
        this.c = x9bVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof w9b) {
                w9b w9bVar = (w9b) obj;
                if (this.a.equals(w9bVar.a) && this.b.equals(w9bVar.b) && this.c.equals(w9bVar.c)) {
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

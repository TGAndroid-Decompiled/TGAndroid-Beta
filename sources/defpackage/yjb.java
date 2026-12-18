package defpackage;

import j$.util.Objects;
public final class yjb {
    public final String a;
    public final String b;
    public final zjb c;

    public yjb(String str, String str2, zjb zjbVar) {
        this.a = str;
        this.b = str2;
        this.c = zjbVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yjb) {
                yjb yjbVar = (yjb) obj;
                if (this.a.equals(yjbVar.a) && this.b.equals(yjbVar.b) && this.c.equals(yjbVar.c)) {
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

package defpackage;
public final class zga {
    public final cha a;
    public final cha b;

    public zga(cha chaVar, cha chaVar2) {
        this.a = chaVar;
        this.b = chaVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zga.class == obj.getClass()) {
                zga zgaVar = (zga) obj;
                if (this.a.equals(zgaVar.a) && this.b.equals(zgaVar.b)) {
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
        cha chaVar = this.a;
        sb.append(chaVar);
        cha chaVar2 = this.b;
        if (chaVar.equals(chaVar2)) {
            str = "";
        } else {
            str = ", " + chaVar2;
        }
        return w50.k(sb, str, "]");
    }
}

package defpackage;
public final class zga {
    public final fha a;
    public final ks b;

    public zga(fha fhaVar, ks ksVar) {
        this.a = fhaVar;
        this.b = ksVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zga) {
                zga zgaVar = (zga) obj;
                if (!this.a.equals(zgaVar.a) || !this.b.equals(zgaVar.b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode();
        return this.b.hashCode() + ((hashCode + (o74.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + o74.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}

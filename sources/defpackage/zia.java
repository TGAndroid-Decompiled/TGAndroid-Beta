package defpackage;
public final class zia {
    public final fja a;
    public final rs b;

    public zia(fja fjaVar, rs rsVar) {
        this.a = fjaVar;
        this.b = rsVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zia) {
                zia ziaVar = (zia) obj;
                if (!this.a.equals(ziaVar.a) || !this.b.equals(ziaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (h84.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + h84.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}

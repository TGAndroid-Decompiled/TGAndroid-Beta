package defpackage;
public final class yka {
    public final ela a;
    public final rs b;

    public yka(ela elaVar, rs rsVar) {
        this.a = elaVar;
        this.b = rsVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yka) {
                yka ykaVar = (yka) obj;
                if (!this.a.equals(ykaVar.a) || !this.b.equals(ykaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (f84.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + f84.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}

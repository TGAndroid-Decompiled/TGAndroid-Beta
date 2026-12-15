package defpackage;
public final class wia {
    public final cja a;
    public final rs b;

    public wia(cja cjaVar, rs rsVar) {
        this.a = cjaVar;
        this.b = rsVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof wia) {
                wia wiaVar = (wia) obj;
                if (!this.a.equals(wiaVar.a) || !this.b.equals(wiaVar.b)) {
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

package defpackage;
public final class zqa {
    public final fra a;
    public final ss b;

    public zqa(fra fraVar, ss ssVar) {
        this.a = fraVar;
        this.b = ssVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zqa) {
                zqa zqaVar = (zqa) obj;
                if (!this.a.equals(zqaVar.a) || !this.b.equals(zqaVar.b)) {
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
        return this.b.hashCode() + ((hashCode + (fb4.SESSION_START.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + fb4.SESSION_START + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}

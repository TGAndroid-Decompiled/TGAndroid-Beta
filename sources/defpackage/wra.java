package defpackage;
public final class wra {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final wb3 e;
    public final String f;
    public final String g;

    public wra(String str, String str2, int i, long j, wb3 wb3Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = wb3Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof wra) {
                wra wraVar = (wra) obj;
                if (!n46.a(this.a, wraVar.a) || !n46.a(this.b, wraVar.b) || this.c != wraVar.c || this.d != wraVar.d || !this.e.equals(wraVar.e) || !this.f.equals(wraVar.f) || !n46.a(this.g, wraVar.g)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.d;
        return this.g.hashCode() + yw2.k((this.e.hashCode() + ((((yw2.k(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}

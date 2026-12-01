package defpackage;
public final class xea {
    public final String a;
    public final String b;
    public final int c;
    public final long d;
    public final z73 e;
    public final String f;
    public final String g;

    public xea(String str, String str2, int i, long j, z73 z73Var, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = j;
        this.e = z73Var;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof xea) {
                xea xeaVar = (xea) obj;
                if (!vu5.a(this.a, xeaVar.a) || !vu5.a(this.b, xeaVar.b) || this.c != xeaVar.c || this.d != xeaVar.d || !this.e.equals(xeaVar.e) || !this.f.equals(xeaVar.f) || !vu5.a(this.g, xeaVar.g)) {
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
        return this.g.hashCode() + et2.j((this.e.hashCode() + ((((et2.j(this.a.hashCode() * 31, 31, this.b) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31)) * 31, 31, this.f);
    }

    public final String toString() {
        return "SessionInfo(sessionId=" + this.a + ", firstSessionId=" + this.b + ", sessionIndex=" + this.c + ", eventTimestampUs=" + this.d + ", dataCollectionStatus=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ')';
    }
}

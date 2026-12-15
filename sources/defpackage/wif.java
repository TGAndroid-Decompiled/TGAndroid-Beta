package defpackage;

import java.util.Arrays;
public final class wif {
    public final tif a;
    public final Integer b;

    public wif(bza bzaVar) {
        this.a = (tif) bzaVar.b;
        this.b = (Integer) bzaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wif)) {
            return false;
        }
        wif wifVar = (wif) obj;
        if (x5f.a(this.a, wifVar.a) && x5f.a(this.b, wifVar.b) && x5f.a(null, null) && x5f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}

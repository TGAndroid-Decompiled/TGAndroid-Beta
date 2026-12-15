package defpackage;

import java.util.Map;
public final class wia {
    public static final via Companion = new Object();
    public static final z86[] d = {null, null, m3f.a(new qp8())};
    public final aja a;
    public final z1c b;
    public final Map c;

    public wia(int i, aja ajaVar, z1c z1cVar, Map map) {
        if (1 == (i & 1)) {
            this.a = ajaVar;
            if ((i & 2) == 0) {
                this.b = null;
            } else {
                this.b = z1cVar;
            }
            if ((i & 4) == 0) {
                this.c = null;
                return;
            } else {
                this.c = map;
                return;
            }
        }
        j7f.a(i, 1, uia.a.d());
        throw null;
    }

    public static wia a(wia wiaVar, aja ajaVar, z1c z1cVar, Map map, int i) {
        if ((i & 1) != 0) {
            ajaVar = wiaVar.a;
        }
        if ((i & 2) != 0) {
            z1cVar = wiaVar.b;
        }
        if ((i & 4) != 0) {
            map = wiaVar.c;
        }
        wiaVar.getClass();
        ajaVar.getClass();
        return new wia(ajaVar, z1cVar, map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wia)) {
            return false;
        }
        wia wiaVar = (wia) obj;
        if (gy5.a(this.a, wiaVar.a) && gy5.a(this.b, wiaVar.b) && gy5.a(this.c, wiaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        int i = 0;
        z1c z1cVar = this.b;
        if (z1cVar == null) {
            hashCode = 0;
        } else {
            hashCode = z1cVar.hashCode();
        }
        int i2 = (hashCode2 + hashCode) * 31;
        Map map = this.c;
        if (map != null) {
            i = map.hashCode();
        }
        return i2 + i;
    }

    public final String toString() {
        return "SessionData(sessionDetails=" + this.a + ", backgroundTime=" + this.b + ", processDataMap=" + this.c + ')';
    }

    public wia(aja ajaVar, z1c z1cVar, Map map) {
        ajaVar.getClass();
        this.a = ajaVar;
        this.b = z1cVar;
        this.c = map;
    }
}

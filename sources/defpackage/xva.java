package defpackage;

import java.util.ArrayList;
public final class xva implements vl7 {
    public final ArrayList a;

    public xva(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((wva) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((wva) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((wva) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        p5f.f(!z);
    }

    @Override
    public final ur4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xva.class == obj.getClass()) {
            return this.a.equals(((xva) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.a;
    }

    @Override
    public final void b(ez6 ez6Var) {
    }
}

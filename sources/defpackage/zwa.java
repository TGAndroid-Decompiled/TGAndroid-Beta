package defpackage;

import java.util.ArrayList;
public final class zwa implements fm7 {
    public final ArrayList a;

    public zwa(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((ywa) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((ywa) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((ywa) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        a7f.f(!z);
    }

    @Override
    public final fs4 a() {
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
        if (obj != null && zwa.class == obj.getClass()) {
            return this.a.equals(((zwa) obj).a);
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
    public final void b(nz6 nz6Var) {
    }
}

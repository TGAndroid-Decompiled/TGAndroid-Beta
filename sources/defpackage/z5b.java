package defpackage;

import java.util.ArrayList;
public final class z5b implements at7 {
    public final ArrayList a;

    public z5b(ArrayList arrayList) {
        this.a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((y5b) arrayList.get(0)).b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                } else if (((y5b) arrayList.get(i)).a < j) {
                    z = true;
                    break;
                } else {
                    j = ((y5b) arrayList.get(i)).b;
                    i++;
                }
            }
        }
        tjf.f(!z);
    }

    @Override
    public final gx4 a() {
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
        if (obj != null && z5b.class == obj.getClass()) {
            return this.a.equals(((z5b) obj).a);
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
    public final void b(j67 j67Var) {
    }
}

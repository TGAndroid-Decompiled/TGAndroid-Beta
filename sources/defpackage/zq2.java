package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLMethod;
public final class zq2 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;

    public zq2(uv7 uv7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = uv7Var;
        this.c = z;
        this.b = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        long j = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                br2 br2Var = (br2) obj;
                br2Var.i = null;
                br2Var.g.l(j);
                for (int size = br2Var.j.size() - 1; size >= 0; size--) {
                    if (fj3.n(((nxb) br2Var.j.get(size)).peer) == j) {
                        br2Var.j.remove(size);
                    }
                }
                br2Var.a();
                ar2 ar2Var = br2Var.h;
                if (ar2Var != null) {
                    ar2Var.O();
                }
                gj7 w1 = gj7.w1(br2Var.d);
                long j2 = br2Var.e;
                yq2 yq2Var = new yq2(br2Var, (byte) 2);
                ?? tLMethod = new TLMethod();
                tLMethod.community = w1.j1(j2);
                tLMethod.peer = w1.n1(j);
                tLMethod.reject = !z;
                w1.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new a15(w1, j2, yq2Var, (byte) 3));
                return;
            case 1:
                ((xp7) ((mk4) obj).a).d.h(j, z);
                return;
            case 2:
                HashSet hashSet = ((xx7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 3:
                ((jua) ((ti2) obj).c).d.h(j, z);
                return;
            case 4:
                j8b j8bVar = (j8b) obj;
                j8bVar.y1 = j;
                j8bVar.x1 = j;
                if (z) {
                    ig6 ig6Var = j8bVar.z1;
                    ig6Var.c = j;
                    j8bVar.A1.set(ig6Var);
                }
                j8bVar.D0();
                j8bVar.C1.a(true, true);
                i8b i8bVar = j8bVar.w1;
                if (i8bVar != null) {
                    i8bVar.setMyPrivacy(j8bVar.x1);
                    return;
                }
                return;
            case 5:
                xhb xhbVar = (xhb) obj;
                cib cibVar = xhbVar.d0;
                if (z) {
                    int i = cib.W1;
                    gj7.w1(cibVar.a).g3(Long.valueOf(j), new v24(xhbVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = cib.W1;
                gj7.w1(cibVar.a).j3(0, j, true);
                return;
            default:
                tte tteVar = (tte) obj;
                tteVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                tteVar.a.l(j);
                tteVar.b.l(j);
                tteVar.d.delete(j);
                tteVar.b(j);
                tub O0 = tteVar.getMessagesController().O0(Long.valueOf(j));
                if (O0 != null && (O0.forum || O0.monoforum)) {
                    tteVar.o(0, j, z);
                }
                tteVar.z(j, true);
                return;
        }
    }

    public zq2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
    }
}

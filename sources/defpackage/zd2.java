package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zd2 {
    public TLRPC.GroupCallParticipant a;
    public boolean b;
    public float c;

    public zd2(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        this.a = groupCallParticipant;
        this.b = z;
    }

    public final void a(int i, int i2, yd2 yd2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (!jc5.q5 && yd2Var.f.size() % 2 == 1) {
                yd2Var.D();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zd2.class == obj.getClass()) {
            zd2 zd2Var = (zd2) obj;
            if (this.b == zd2Var.b && a87.B1(this.a.peer) == a87.B1(zd2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}

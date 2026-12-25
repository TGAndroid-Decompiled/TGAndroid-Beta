package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xl5 extends f6f {
    public final ArrayList a;
    public final ArrayList b;
    public final am5 c;

    public xl5(am5 am5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = am5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override
    public final boolean b(int i, int i2) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        TLRPC.GroupCallParticipant groupCallParticipant2;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        am5 am5Var = this.c;
        if (i < size && i2 < am5Var.e.size()) {
            return ((eh2) arrayList.get(i)).equals(am5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = am5Var.e;
        ArrayList arrayList3 = am5Var.e;
        ArrayList arrayList4 = am5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 >= 0 && size3 < arrayList4.size() && size2 >= 0 && size2 < arrayList5.size()) {
            if (qh7.F1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == qh7.F1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer)) {
                return true;
            }
            return false;
        }
        if (i < arrayList.size()) {
            groupCallParticipant = ((eh2) arrayList.get(i)).a;
        } else {
            groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList5.get(size2);
        }
        if (i2 < arrayList3.size()) {
            groupCallParticipant2 = ((eh2) arrayList3.get(i2)).a;
        } else {
            groupCallParticipant2 = (TLRPC.GroupCallParticipant) arrayList4.get(size3);
        }
        if (qh7.F1(groupCallParticipant.peer) == qh7.F1(groupCallParticipant2.peer)) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        am5 am5Var = this.c;
        return am5Var.f.size() + am5Var.e.size();
    }

    @Override
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

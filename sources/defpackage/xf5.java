package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xf5 extends bue {
    public final ArrayList a;
    public final ArrayList b;
    public final ag5 c;

    public xf5(ag5 ag5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = ag5Var;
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
        ag5 ag5Var = this.c;
        if (i < size && i2 < ag5Var.e.size()) {
            return ((af2) arrayList.get(i)).equals(ag5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = ag5Var.e;
        ArrayList arrayList3 = ag5Var.e;
        ArrayList arrayList4 = ag5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 >= 0 && size3 < arrayList4.size() && size2 >= 0 && size2 < arrayList5.size()) {
            if (ab7.C1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == ab7.C1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer)) {
                return true;
            }
            return false;
        }
        if (i < arrayList.size()) {
            groupCallParticipant = ((af2) arrayList.get(i)).a;
        } else {
            groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList5.get(size2);
        }
        if (i2 < arrayList3.size()) {
            groupCallParticipant2 = ((af2) arrayList3.get(i2)).a;
        } else {
            groupCallParticipant2 = (TLRPC.GroupCallParticipant) arrayList4.get(size3);
        }
        if (ab7.C1(groupCallParticipant.peer) == ab7.C1(groupCallParticipant2.peer)) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        ag5 ag5Var = this.c;
        return ag5Var.f.size() + ag5Var.e.size();
    }

    @Override
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

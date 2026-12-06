package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wd5 extends mre {
    public final ArrayList a;
    public final ArrayList b;
    public final zd5 c;

    public wd5(zd5 zd5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = zd5Var;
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
        zd5 zd5Var = this.c;
        if (i < size && i2 < zd5Var.e.size()) {
            return ((re2) arrayList.get(i)).equals(zd5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = zd5Var.e;
        ArrayList arrayList3 = zd5Var.e;
        ArrayList arrayList4 = zd5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 >= 0 && size3 < arrayList4.size() && size2 >= 0 && size2 < arrayList5.size()) {
            if (k97.C1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == k97.C1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer)) {
                return true;
            }
            return false;
        }
        if (i < arrayList.size()) {
            groupCallParticipant = ((re2) arrayList.get(i)).a;
        } else {
            groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList5.get(size2);
        }
        if (i2 < arrayList3.size()) {
            groupCallParticipant2 = ((re2) arrayList3.get(i2)).a;
        } else {
            groupCallParticipant2 = (TLRPC.GroupCallParticipant) arrayList4.get(size3);
        }
        if (k97.C1(groupCallParticipant.peer) == k97.C1(groupCallParticipant2.peer)) {
            return true;
        }
        return false;
    }

    @Override
    public final int c() {
        zd5 zd5Var = this.c;
        return zd5Var.f.size() + zd5Var.e.size();
    }

    @Override
    public final int d() {
        return this.b.size() + this.a.size();
    }
}

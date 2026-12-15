package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class z67 extends zf9 {
    public final g77 c;

    public z67(g77 g77Var) {
        this.c = g77Var;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        g77 g77Var = this.c;
        ArrayList arrayList = g77Var.c;
        boolean isEmpty = arrayList.isEmpty();
        int i = 0;
        while (i < list.size()) {
            long j = ((TLRPC.TL_chatInviteImporter) list.get(i)).user_id;
            int i2 = i + 1;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                } else if (((TLRPC.TL_chatInviteImporter) list.get(i2)).user_id == j) {
                    list.remove(i);
                    i--;
                    break;
                } else {
                    i2++;
                }
            }
            i++;
        }
        arrayList.clear();
        arrayList.addAll(list);
        if (isEmpty) {
            p(!g77Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        g77 g77Var = this.c;
        int i = 1;
        return ((g77Var.c.isEmpty() || !g77Var.x) ? 0 : 0) + g77Var.c.size() + (!g77Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        g77 g77Var = this.c;
        if (i == 0 && !g77Var.B) {
            return 2;
        }
        if (i == b() - 1 && !g77Var.c.isEmpty() && g77Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        g77 g77Var = this.c;
        ArrayList arrayList = g77Var.c;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 0) {
            u67 u67Var = (u67) view;
            int i3 = i - (!g77Var.B ? 1 : 0);
            LongSparseArray longSparseArray = g77Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !g77Var.x) {
                z = false;
            } else {
                z = true;
            }
            sva svaVar = u67Var.d;
            u67Var.e = tL_chatInviteImporter;
            u67Var.f = z;
            u67Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            ad0 ad0Var = u67Var.a;
            ad0Var.q(user);
            u67Var.b.g(user, ad0Var);
            u67Var.c.l(klc.r(user), false);
            String s = fi6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                svaVar.l(fi6.M0(2131748790, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                svaVar.l(fi6.a0("RequestedToJoinAt", null, 2131745800, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                svaVar.l(fi6.a0("AddedBy", null, 2131754354, klc.k(user2, true), s), false);
            } else {
                svaVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        u67 u67Var;
        g77 g77Var = this.c;
        boolean z = g77Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        u67Var = new u67(viewGroup.getContext(), g77Var, z);
                    } else {
                        e eVar = g77Var.g;
                        do2 do2Var = new do2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (g77Var.B) {
                            xyb.h(vxb.X5, eVar.getResourceProvider(), do2Var);
                        }
                        do2Var.e(vxb.X5, vxb.U6, -1);
                        do2Var.setViewType(15);
                        do2Var.setMemberRequestButton(z);
                        do2Var.setIsSingleCell(true);
                        do2Var.setItemsCount(1);
                        do2Var.setTag(-33024);
                        u67Var = do2Var;
                    }
                } else {
                    u67Var = new View(viewGroup.getContext());
                }
            } else {
                n82 n82Var = new n82(viewGroup.getContext(), (byte) 12);
                n82Var.setTag(-33024);
                u67Var = n82Var;
            }
        } else {
            u67Var = new View(viewGroup.getContext());
        }
        return new bh9(u67Var);
    }
}

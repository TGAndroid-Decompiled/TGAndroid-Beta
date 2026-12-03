package defpackage;

import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class w47 extends lc9 {
    public final d57 c;

    public w47(d57 d57Var) {
        this.c = d57Var;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f == 0) {
            return true;
        }
        return false;
    }

    public final void E(List list) {
        d57 d57Var = this.c;
        ArrayList arrayList = d57Var.c;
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
            p(!d57Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override
    public final int b() {
        d57 d57Var = this.c;
        int i = 1;
        return ((d57Var.c.isEmpty() || !d57Var.x) ? 0 : 0) + d57Var.c.size() + (!d57Var.B ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        d57 d57Var = this.c;
        if (i == 0 && !d57Var.B) {
            return 2;
        }
        if (i == b() - 1 && !d57Var.c.isEmpty() && d57Var.x) {
            return 4;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        d57 d57Var = this.c;
        ArrayList arrayList = d57Var.c;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            r47 r47Var = (r47) view;
            int i3 = i - (!d57Var.B ? 1 : 0);
            LongSparseArray longSparseArray = d57Var.d;
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) arrayList.get(i3);
            if (i3 == arrayList.size() - 1 && !d57Var.x) {
                z = false;
            } else {
                z = true;
            }
            ura uraVar = r47Var.d;
            r47Var.e = tL_chatInviteImporter;
            r47Var.f = z;
            r47Var.setWillNotDraw(!z);
            TLRPC.User user = (TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id);
            pc0 pc0Var = r47Var.a;
            pc0Var.q(user);
            r47Var.b.g(user, pc0Var);
            r47Var.c.l(mhc.r(user), false);
            String s = qf6.s(tL_chatInviteImporter.date, false);
            if (tL_chatInviteImporter.via_chatlist) {
                uraVar.l(qf6.M0(2131748815, null), false);
                return;
            }
            long j = tL_chatInviteImporter.approved_by;
            if (j == 0) {
                uraVar.l(qf6.a0("RequestedToJoinAt", null, 2131745872, s), false);
                return;
            }
            TLRPC.User user2 = (TLRPC.User) longSparseArray.get(j);
            if (user2 != null) {
                uraVar.l(qf6.a0("AddedBy", null, 2131754354, mhc.k(user2, true), s), false);
            } else {
                uraVar.l("", false);
            }
        } else if (i2 == 2) {
            view.requestLayout();
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        r47 r47Var;
        d57 d57Var = this.c;
        boolean z = d57Var.a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        r47Var = new r47(viewGroup.getContext(), d57Var, z);
                    } else {
                        e eVar = d57Var.g;
                        jn2 jn2Var = new jn2(eVar.getParentActivity(), eVar.getResourceProvider(), (byte) 2);
                        if (d57Var.B) {
                            uub.h(wtb.d6, eVar.getResourceProvider(), jn2Var);
                        }
                        jn2Var.e(wtb.d6, wtb.a7, -1);
                        jn2Var.setViewType(15);
                        jn2Var.setMemberRequestButton(z);
                        jn2Var.setIsSingleCell(true);
                        jn2Var.setItemsCount(1);
                        jn2Var.setTag(-33024);
                        r47Var = jn2Var;
                    }
                } else {
                    r47Var = new View(viewGroup.getContext());
                }
            } else {
                i82 i82Var = new i82(viewGroup.getContext(), (byte) 12);
                i82Var.setTag(-33024);
                r47Var = i82Var;
            }
        } else {
            r47Var = new View(viewGroup.getContext());
        }
        return new pd9(r47Var);
    }
}

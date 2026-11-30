package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wha extends qa9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final ik6 e = new ik6();
    public final dia f;

    public wha(dia diaVar, Context context) {
        this.f = diaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        ik6 ik6Var = this.e;
        ik6Var.b();
        dia diaVar = this.f;
        long j = wec.h(diaVar.a).n;
        if (diaVar.U1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            ik6Var.k(dialog.id, dialog);
        }
        if (!ef7.s1(diaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) ef7.s1(diaVar.a).E.get(0);
            arrayList.add(dialog2);
            ik6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = ef7.s1(diaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !ig3.B(j2)) {
                    if (ig3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        ik6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat M0 = ef7.s1(diaVar.a).M0(Long.valueOf(-dialog3.id));
                        if (M0 != null && !gd2.r0(M0) && ((!M0.gigagroup || gd2.N(M0)) && (!gd2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            ik6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        cv1 cv1Var = diaVar.a2;
        if (cv1Var != null) {
            int i2 = cv1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((TLRPC.Dialog) b00.g(1, arrayList));
                    }
                }
            } else {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            }
        }
        f();
    }

    @Override
    public final int b() {
        int size = this.d.size();
        if (size != 0) {
            return size + 1;
        }
        return size;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.ub9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wha.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        dia diaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (diaVar.c2 && diaVar.j2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new gb9(-1, hl.M(f)));
        } else {
            uha uhaVar = new uha(this, context, diaVar.J0);
            uhaVar.setLayoutParams(new gb9(-1, hl.M(100.0f)));
            view = uhaVar;
        }
        return new ub9(view);
    }
}

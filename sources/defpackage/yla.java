package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yla extends xe9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final vn6 e = new vn6();
    public final gma f;

    public yla(gma gmaVar, Context context) {
        this.f = gmaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        vn6 vn6Var = this.e;
        vn6Var.b();
        gma gmaVar = this.f;
        long j = djc.h(gmaVar.a).n;
        if (gmaVar.Q1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            vn6Var.k(dialog.id, dialog);
        }
        if (!li7.s1(gmaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) li7.s1(gmaVar.a).E.get(0);
            arrayList.add(dialog2);
            vn6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = li7.s1(gmaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !fi3.B(j2)) {
                    if (fi3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        vn6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat M0 = li7.s1(gmaVar.a).M0(Long.valueOf(-dialog3.id));
                        if (M0 != null && !ve2.r0(M0) && ((!M0.gigagroup || ve2.N(M0)) && (!ve2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            vn6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        hw1 hw1Var = gmaVar.W1;
        if (hw1Var != null) {
            int i2 = hw1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((TLRPC.Dialog) j10.g(1, arrayList));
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
    public final void t(defpackage.zf9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yla.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        gma gmaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (gmaVar.Y1 && gmaVar.f2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new lf9(-1, am.M(f)));
        } else {
            wla wlaVar = new wla(this, context, gmaVar.H0);
            wlaVar.setLayoutParams(new lf9(-1, am.M(100.0f)));
            view = wlaVar;
        }
        return new zf9(view);
    }
}

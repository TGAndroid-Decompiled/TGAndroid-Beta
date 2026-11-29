package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wga extends t99 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final zj6 e = new zj6();
    public final dha f;

    public wga(dha dhaVar, Context context) {
        this.f = dhaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        zj6 zj6Var = this.e;
        zj6Var.b();
        dha dhaVar = this.f;
        long j = aec.h(dhaVar.a).n;
        if (dhaVar.U1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            zj6Var.k(dialog.id, dialog);
        }
        if (!ye7.t1(dhaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) ye7.t1(dhaVar.a).E.get(0);
            arrayList.add(dialog2);
            zj6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = ye7.t1(dhaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !fh3.B(j2)) {
                    if (fh3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        zj6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat N0 = ye7.t1(dhaVar.a).N0(Long.valueOf(-dialog3.id));
                        if (N0 != null && !de2.r0(N0) && ((!N0.gigagroup || de2.N(N0)) && (!de2.T(N0) || N0.creator || (((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.post_messages) || N0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            zj6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        zv1 zv1Var = dhaVar.a2;
        if (zv1Var != null) {
            int i2 = zv1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((TLRPC.Dialog) b10.g(1, arrayList));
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
    public final void t(defpackage.xa9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wga.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        dha dhaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (dhaVar.c2 && dhaVar.j2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new ja9(-1, hm.L(f)));
        } else {
            uga ugaVar = new uga(this, context, dhaVar.J0);
            ugaVar.setLayoutParams(new ja9(-1, hm.L(100.0f)));
            view = ugaVar;
        }
        return new xa9(view);
    }
}

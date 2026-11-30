package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class z56 implements View.OnClickListener {
    public final byte a;
    public final s66 b;

    public z56(s66 s66Var, byte b) {
        this.a = b;
        this.b = s66Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        s66 s66Var = this.b;
        switch (b) {
            case 0:
                hl.g(s66Var.c1());
                s66Var.dismiss();
                return;
            case 1:
                g66 g66Var = s66Var.z2;
                if (g66Var.r) {
                    g66Var.h.performClick();
                    return;
                } else {
                    g66Var.w.performClick();
                    return;
                }
            case 2:
                g66 g66Var2 = s66Var.z2;
                if (g66Var2.r) {
                    g66Var2.h.performClick();
                    return;
                } else {
                    g66Var2.w.performClick();
                    return;
                }
            default:
                s66 s66Var2 = this.b;
                int i = s66Var2.c2;
                HashSet hashSet = s66Var2.t2;
                if (s66Var2.e2) {
                    e eVar = s66Var2.F2;
                    if (eVar != 0) {
                        ?? obj = new Object();
                        obj.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), obj);
                    } else {
                        return;
                    }
                } else if (i == 19 || i == 32 || s66Var2.k1()) {
                    yg1 yg1Var = s66Var2.X1;
                    if (yg1Var.a) {
                        s66Var2.z2.w.callOnClick();
                        yg1 yg1Var2 = s66Var2.X1;
                        if (yg1Var2.d && yg1Var2.l) {
                            b66 b66Var = new b66(s66Var2, (byte) 1);
                            if (yg1Var2.e) {
                                j = 300;
                            } else {
                                j = 0;
                            }
                            hl.e3(b66Var, j);
                            return;
                        }
                        return;
                    } else if (yg1Var.d && on0.k() && !s66Var2.X1.m) {
                        ym0.i(s66Var2.V1, s66Var2);
                        return;
                    } else {
                        s66Var2.dismiss();
                        return;
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i == 2) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                s66Var2.d2.add((TLRPC.Chat) it.next());
                            }
                            s66Var2.p1(arrayList);
                            return;
                        } else if (i == 5) {
                            TLRPC.User X1 = ef7.s1(s66Var2.a).X1(Long.valueOf(wec.h(s66Var2.a).e()));
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((TLRPC.Chat) it2.next());
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s66Var2.J0, s66Var2.getContext());
                            String G = xd6.G(arrayList2.size(), "LeaveCommunities", new Object[0]);
                            id idVar = alertDialog$Builder.a;
                            idVar.S = G;
                            if (arrayList2.size() == 1) {
                                idVar.U = hl.T2(xd6.a0("ChannelLeaveAlertWithName", null, 2131752353, ((TLRPC.Chat) arrayList2.get(0)).title));
                            } else {
                                idVar.U = hl.T2(xd6.a0("ChatsLeaveAlert", null, 2131752133, new Object[0]));
                            }
                            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                            alertDialog$Builder.j(xd6.M0(2131743008, null), new pu2(s66Var2, arrayList2, X1, false, (byte) 15));
                            idVar.show();
                            TextView textView = (TextView) idVar.c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, s66Var2.J0);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (hashSet.isEmpty()) {
                    s66Var2.dismiss();
                    return;
                } else {
                    s66Var2.q1(null);
                    return;
                }
        }
    }
}

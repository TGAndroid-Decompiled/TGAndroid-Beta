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
public final class w46 implements View.OnClickListener {
    public final byte a;
    public final o56 b;

    public w46(o56 o56Var, byte b) {
        this.a = b;
        this.b = o56Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        o56 o56Var = this.b;
        switch (b) {
            case 0:
                gl.g(o56Var.c1());
                o56Var.dismiss();
                return;
            case 1:
                c56 c56Var = o56Var.z2;
                if (c56Var.r) {
                    c56Var.h.performClick();
                    return;
                } else {
                    c56Var.w.performClick();
                    return;
                }
            case 2:
                c56 c56Var2 = o56Var.z2;
                if (c56Var2.r) {
                    c56Var2.h.performClick();
                    return;
                } else {
                    c56Var2.w.performClick();
                    return;
                }
            default:
                o56 o56Var2 = this.b;
                int i = o56Var2.c2;
                HashSet hashSet = o56Var2.t2;
                if (o56Var2.e2) {
                    e eVar = o56Var2.F2;
                    if (eVar != 0) {
                        ?? obj = new Object();
                        obj.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), obj);
                    } else {
                        return;
                    }
                } else if (i == 19 || i == 32 || o56Var2.k1()) {
                    yg1 yg1Var = o56Var2.X1;
                    if (yg1Var.a) {
                        o56Var2.z2.w.callOnClick();
                        yg1 yg1Var2 = o56Var2.X1;
                        if (yg1Var2.d && yg1Var2.l) {
                            y46 y46Var = new y46(o56Var2, (byte) 1);
                            if (yg1Var2.e) {
                                j = 300;
                            } else {
                                j = 0;
                            }
                            gl.e3(y46Var, j);
                            return;
                        }
                        return;
                    } else if (yg1Var.d && on0.k() && !o56Var2.X1.m) {
                        ym0.i(o56Var2.V1, o56Var2);
                        return;
                    } else {
                        o56Var2.dismiss();
                        return;
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i == 2) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                o56Var2.d2.add((TLRPC.Chat) it.next());
                            }
                            o56Var2.p1(arrayList);
                            return;
                        } else if (i == 5) {
                            TLRPC.User X1 = ce7.s1(o56Var2.a).X1(Long.valueOf(pdc.h(o56Var2.a).e()));
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((TLRPC.Chat) it2.next());
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o56Var2.J0, o56Var2.getContext());
                            String G = sc6.G(arrayList2.size(), "LeaveCommunities", new Object[0]);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = G;
                            if (arrayList2.size() == 1) {
                                hdVar.U = gl.T2(sc6.a0("ChannelLeaveAlertWithName", null, 2131752353, ((TLRPC.Chat) arrayList2.get(0)).title));
                            } else {
                                hdVar.U = gl.T2(sc6.a0("ChatsLeaveAlert", null, 2131752133, new Object[0]));
                            }
                            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                            alertDialog$Builder.j(sc6.M0(2131743008, null), new ou2(o56Var2, arrayList2, X1, false, (byte) 15));
                            hdVar.show();
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                nrb.X(textView, pqb.q7, o56Var2.J0);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (hashSet.isEmpty()) {
                    o56Var2.dismiss();
                    return;
                } else {
                    o56Var2.q1(null);
                    return;
                }
        }
    }
}

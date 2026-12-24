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
public final class zg6 implements View.OnClickListener {
    public final byte a;
    public final rh6 b;

    public zg6(rh6 rh6Var, byte b) {
        this.a = b;
        this.b = rh6Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        rh6 rh6Var = this.b;
        switch (b) {
            case 0:
                cn.g(rh6Var.X0());
                rh6Var.dismiss();
                return;
            case 1:
                fh6 fh6Var = rh6Var.y2;
                if (fh6Var.w) {
                    fh6Var.r.performClick();
                    return;
                } else {
                    fh6Var.y.performClick();
                    return;
                }
            case 2:
                fh6 fh6Var2 = rh6Var.y2;
                if (fh6Var2.w) {
                    fh6Var2.r.performClick();
                    return;
                } else {
                    fh6Var2.y.performClick();
                    return;
                }
            default:
                rh6 rh6Var2 = this.b;
                int i = rh6Var2.b2;
                HashSet hashSet = rh6Var2.s2;
                if (rh6Var2.d2) {
                    e eVar = rh6Var2.E2;
                    if (eVar != 0) {
                        ?? obj = new Object();
                        obj.a = true;
                        eVar.showAsSheet(new PremiumPreviewFragment(0, "invite_privacy"), obj);
                    } else {
                        return;
                    }
                } else if (i == 19 || i == 32 || rh6Var2.f1()) {
                    ak1 ak1Var = rh6Var2.W1;
                    if (ak1Var.a) {
                        rh6Var2.y2.y.callOnClick();
                        ak1 ak1Var2 = rh6Var2.W1;
                        if (ak1Var2.d && ak1Var2.l) {
                            bh6 bh6Var = new bh6(rh6Var2, (byte) 1);
                            if (ak1Var2.e) {
                                j = 300;
                            } else {
                                j = 0;
                            }
                            cn.h3(bh6Var, j);
                            return;
                        }
                        return;
                    } else if (ak1Var.d && nq0.k() && !rh6Var2.W1.m) {
                        xp0.i(rh6Var2.U1, rh6Var2);
                        return;
                    } else {
                        rh6Var2.dismiss();
                        return;
                    }
                }
                if (i != 11 && i != 34) {
                    if (!hashSet.isEmpty()) {
                        if (i == 2) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                rh6Var2.c2.add((TLRPC.Chat) it.next());
                            }
                            rh6Var2.k1(arrayList);
                            return;
                        } else if (i == 5) {
                            TLRPC.User a2 = pq7.v1(rh6Var2.a).a2(Long.valueOf(hwc.h(rh6Var2.a).e()));
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = hashSet.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add((TLRPC.Chat) it2.next());
                            }
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rh6Var2.K0, rh6Var2.getContext());
                            String G = xo6.G(arrayList2.size(), "LeaveCommunities", new Object[0]);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = G;
                            if (arrayList2.size() == 1) {
                                efVar.X = cn.W2(xo6.a0("ChannelLeaveAlertWithName", null, 2131752320, ((TLRPC.Chat) arrayList2.get(0)).title));
                            } else {
                                efVar.X = cn.W2(xo6.a0("ChatsLeaveAlert", null, 2131752099, new Object[0]));
                            }
                            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                            alertDialog$Builder.j(xo6.M0(2131742806, null), new ez2(rh6Var2, arrayList2, a2, false, (byte) 15));
                            efVar.show();
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, rh6Var2.K0);
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else if (hashSet.isEmpty()) {
                    rh6Var2.dismiss();
                    return;
                } else {
                    rh6Var2.l1(null);
                    return;
                }
        }
    }
}

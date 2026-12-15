package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xj5 extends cg9 {
    public final Context c;
    public final bk5 d;

    public xj5(bk5 bk5Var, Context context) {
        this.d = bk5Var;
        this.c = context;
    }

    @Override
    public final void A(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof eq6) {
            ((eq6) view).a();
        }
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        View view = eh9Var.a;
        if (!(view instanceof eq6) || !this.d.V1.contains(Long.valueOf(((eq6) view).getUserId()))) {
            int i = eh9Var.f;
            if (i == 0 || i == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.h2;
    }

    @Override
    public final int d(int i) {
        bk5 bk5Var = this.d;
        if (i < bk5Var.a2 || i >= bk5Var.b2) {
            if (i < bk5Var.d2 || i >= bk5Var.e2) {
                if (i == bk5Var.Y1) {
                    return 1;
                }
                if (i != bk5Var.f2 && i != bk5Var.c2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == bk5Var.Z1) {
                        return 4;
                    }
                    if (i == bk5Var.g2) {
                        return 5;
                    }
                    return 0;
                }
                return 2;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        bk5 bk5Var = this.d;
        ArrayList arrayList = bk5Var.N1;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    ub5 ub5Var = (ub5) view;
                    if (i == bk5Var.f2) {
                        ub5Var.setText(hi6.M0(2131752300, null));
                        return;
                    } else if (i == bk5Var.c2) {
                        if (bk5Var.X1) {
                            ub5Var.setText(hi6.M0(2131742282, null));
                            return;
                        } else {
                            ub5Var.setText(hi6.M0(2131749177, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            bq6 bq6Var = (bq6) view;
            if (i == bk5Var.Y1) {
                if ((!bk5Var.S1 || bk5Var.T1) && bk5Var.f2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                bq6Var.b(2131232213, 7, hi6.M0(2131742944, null), z);
                return;
            }
            return;
        }
        eq6 eq6Var = (eq6) view;
        eq6Var.setTag(Integer.valueOf(i));
        int i4 = bk5Var.a2;
        if (i >= i4 && i < bk5Var.b2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = bk5Var.d2;
            if (i >= i5 && i < bk5Var.e2) {
                tLObject = (TLObject) bk5Var.O1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < bk5Var.a2 || i >= (i2 = bk5Var.b2)) {
            i2 = bk5Var.e2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = ab7.C1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = lj7.s1(bk5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            eq6Var.setCustomImageVisible(bk5Var.V1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            eq6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        eq6 eq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            eq6Var = new View(context);
                        } else {
                            ?? qo4Var = new qo4(context, null);
                            qo4Var.setViewType(6);
                            qo4Var.setIsSingleCell(true);
                            qo4Var.e(cyb.Og, cyb.Ah, cyb.Sg);
                            eq6Var = qo4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new qg9(-1, bm.M(56.0f)));
                        eq6Var = view;
                    }
                } else {
                    ?? ub5Var = new ub5(context, null);
                    ezb.h(cyb.Sg, null, ub5Var);
                    ub5Var.setTextColor(cyb.zh);
                    eq6Var = ub5Var;
                }
            } else {
                ?? bq6Var = new bq6(context, null);
                int i2 = cyb.Yg;
                bq6Var.a(i2, i2);
                bq6Var.setDividerColor(cyb.Pg);
                eq6Var = bq6Var;
            }
        } else {
            eq6 eq6Var2 = new eq6(this.c, 6, 2, false, null);
            eq6Var2.setCustomRightImage(2131232202);
            eq6Var2.setNameColor(cyb.v0(null, cyb.Wg, false));
            int v0 = cyb.v0(null, cyb.Ug, false);
            int v02 = cyb.v0(null, cyb.Yg, false);
            eq6Var2.P = true;
            eq6Var2.I = v0;
            eq6Var2.J = v02;
            eq6Var2.setDividerColor(cyb.Pg);
            eq6Var = eq6Var2;
        }
        return new eh9(eq6Var);
    }
}

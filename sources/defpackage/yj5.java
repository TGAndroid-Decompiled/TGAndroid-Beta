package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yj5 extends dg9 {
    public final Context c;
    public final ck5 d;

    public yj5(ck5 ck5Var, Context context) {
        this.d = ck5Var;
        this.c = context;
    }

    @Override
    public final void A(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof fq6) {
            ((fq6) view).a();
        }
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        View view = fh9Var.a;
        if (!(view instanceof fq6) || !this.d.V1.contains(Long.valueOf(((fq6) view).getUserId()))) {
            int i = fh9Var.f;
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
        ck5 ck5Var = this.d;
        if (i < ck5Var.a2 || i >= ck5Var.b2) {
            if (i < ck5Var.d2 || i >= ck5Var.e2) {
                if (i == ck5Var.Y1) {
                    return 1;
                }
                if (i != ck5Var.f2 && i != ck5Var.c2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == ck5Var.Z1) {
                        return 4;
                    }
                    if (i == ck5Var.g2) {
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
    public final void t(fh9 fh9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        ck5 ck5Var = this.d;
        ArrayList arrayList = ck5Var.N1;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    vb5 vb5Var = (vb5) view;
                    if (i == ck5Var.f2) {
                        vb5Var.setText(ii6.M0(2131752300, null));
                        return;
                    } else if (i == ck5Var.c2) {
                        if (ck5Var.X1) {
                            vb5Var.setText(ii6.M0(2131742282, null));
                            return;
                        } else {
                            vb5Var.setText(ii6.M0(2131749177, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            cq6 cq6Var = (cq6) view;
            if (i == ck5Var.Y1) {
                if ((!ck5Var.S1 || ck5Var.T1) && ck5Var.f2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                cq6Var.b(2131232213, 7, ii6.M0(2131742944, null), z);
                return;
            }
            return;
        }
        fq6 fq6Var = (fq6) view;
        fq6Var.setTag(Integer.valueOf(i));
        int i4 = ck5Var.a2;
        if (i >= i4 && i < ck5Var.b2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = ck5Var.d2;
            if (i >= i5 && i < ck5Var.e2) {
                tLObject = (TLObject) ck5Var.O1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < ck5Var.a2 || i >= (i2 = ck5Var.b2)) {
            i2 = ck5Var.e2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = bb7.C1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = mj7.s1(ck5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            fq6Var.setCustomImageVisible(ck5Var.V1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            fq6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        fq6 fq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            fq6Var = new View(context);
                        } else {
                            ?? ro4Var = new ro4(context, null);
                            ro4Var.setViewType(6);
                            ro4Var.setIsSingleCell(true);
                            ro4Var.e(eyb.Og, eyb.Ah, eyb.Sg);
                            fq6Var = ro4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new rg9(-1, bm.M(56.0f)));
                        fq6Var = view;
                    }
                } else {
                    ?? vb5Var = new vb5(context, null);
                    gzb.h(eyb.Sg, null, vb5Var);
                    vb5Var.setTextColor(eyb.zh);
                    fq6Var = vb5Var;
                }
            } else {
                ?? cq6Var = new cq6(context, null);
                int i2 = eyb.Yg;
                cq6Var.a(i2, i2);
                cq6Var.setDividerColor(eyb.Pg);
                fq6Var = cq6Var;
            }
        } else {
            fq6 fq6Var2 = new fq6(this.c, 6, 2, false, null);
            fq6Var2.setCustomRightImage(2131232202);
            fq6Var2.setNameColor(eyb.v0(null, eyb.Wg, false));
            int v0 = eyb.v0(null, eyb.Ug, false);
            int v02 = eyb.v0(null, eyb.Yg, false);
            fq6Var2.P = true;
            fq6Var2.I = v0;
            fq6Var2.J = v02;
            fq6Var2.setDividerColor(eyb.Pg);
            fq6Var = fq6Var2;
        }
        return new fh9(fq6Var);
    }
}

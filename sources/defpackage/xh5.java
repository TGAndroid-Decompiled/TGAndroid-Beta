package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xh5 extends be9 {
    public final Context c;
    public final bi5 d;

    public xh5(bi5 bi5Var, Context context) {
        this.d = bi5Var;
        this.c = context;
    }

    @Override
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof co6) {
            ((co6) view).a();
        }
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        View view = ef9Var.a;
        if (!(view instanceof co6) || !this.d.V1.contains(Long.valueOf(((co6) view).getUserId()))) {
            int i = ef9Var.f;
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
        bi5 bi5Var = this.d;
        if (i < bi5Var.a2 || i >= bi5Var.b2) {
            if (i < bi5Var.d2 || i >= bi5Var.e2) {
                if (i == bi5Var.Y1) {
                    return 1;
                }
                if (i != bi5Var.f2 && i != bi5Var.c2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == bi5Var.Z1) {
                        return 4;
                    }
                    if (i == bi5Var.g2) {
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
    public final void t(ef9 ef9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        bi5 bi5Var = this.d;
        ArrayList arrayList = bi5Var.N1;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    w95 w95Var = (w95) view;
                    if (i == bi5Var.f2) {
                        w95Var.setText(fg6.M0(2131752299, null));
                        return;
                    } else if (i == bi5Var.c2) {
                        if (bi5Var.X1) {
                            w95Var.setText(fg6.M0(2131742325, null));
                            return;
                        } else {
                            w95Var.setText(fg6.M0(2131749203, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            zn6 zn6Var = (zn6) view;
            if (i == bi5Var.Y1) {
                if ((!bi5Var.S1 || bi5Var.T1) && bi5Var.f2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                zn6Var.b(2131232211, 7, fg6.M0(2131742984, null), z);
                return;
            }
            return;
        }
        co6 co6Var = (co6) view;
        co6Var.setTag(Integer.valueOf(i));
        int i4 = bi5Var.a2;
        if (i >= i4 && i < bi5Var.b2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = bi5Var.d2;
            if (i >= i5 && i < bi5Var.e2) {
                tLObject = (TLObject) bi5Var.O1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < bi5Var.a2 || i >= (i2 = bi5Var.b2)) {
            i2 = bi5Var.e2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = k97.C1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User X1 = qh7.s1(bi5Var.a).X1(Long.valueOf(j));
        if (X1 != null) {
            co6Var.setCustomImageVisible(bi5Var.V1.contains(Long.valueOf(X1.id)));
            if (i != i2 - 1) {
                z = true;
            }
            co6Var.c(X1, null, null, z);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        co6 co6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            co6Var = new View(context);
                        } else {
                            ?? wn4Var = new wn4(context, null);
                            wn4Var.setViewType(6);
                            wn4Var.setIsSingleCell(true);
                            wn4Var.e(svb.Ug, svb.Gh, svb.Yg);
                            co6Var = wn4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new qe9(-1, ul.M(56.0f)));
                        co6Var = view;
                    }
                } else {
                    ?? w95Var = new w95(context, null);
                    qwb.h(svb.Yg, null, w95Var);
                    w95Var.setTextColor(svb.Fh);
                    co6Var = w95Var;
                }
            } else {
                ?? zn6Var = new zn6(context, null);
                int i2 = svb.eh;
                zn6Var.a(i2, i2);
                zn6Var.setDividerColor(svb.Vg);
                co6Var = zn6Var;
            }
        } else {
            co6 co6Var2 = new co6(this.c, 6, 2, false, null);
            co6Var2.setCustomRightImage(2131232200);
            co6Var2.setNameColor(svb.x0(null, svb.ch, false));
            int x0 = svb.x0(null, svb.ah, false);
            int x02 = svb.x0(null, svb.eh, false);
            co6Var2.P = true;
            co6Var2.I = x0;
            co6Var2.J = x02;
            co6Var2.setDividerColor(svb.Vg);
            co6Var = co6Var2;
        }
        return new ef9(co6Var);
    }
}

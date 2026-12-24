package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zp5 extends to9 {
    public final Context c;
    public final dq5 d;

    public zp5(dq5 dq5Var, Context context) {
        this.d = dq5Var;
        this.c = context;
    }

    @Override
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof yw6) {
            ((yw6) view).a();
        }
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        View view = vp9Var.a;
        if (!(view instanceof yw6) || !this.d.Y1.contains(Long.valueOf(((yw6) view).getUserId()))) {
            int i = vp9Var.f;
            if (i == 0 || i == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.k2;
    }

    @Override
    public final int d(int i) {
        dq5 dq5Var = this.d;
        if (i < dq5Var.d2 || i >= dq5Var.e2) {
            if (i < dq5Var.g2 || i >= dq5Var.h2) {
                if (i == dq5Var.b2) {
                    return 1;
                }
                if (i != dq5Var.i2 && i != dq5Var.f2) {
                    if (i == 0) {
                        return 3;
                    }
                    if (i == dq5Var.c2) {
                        return 4;
                    }
                    if (i == dq5Var.j2) {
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
    public final void t(vp9 vp9Var, int i) {
        TLObject tLObject;
        int i2;
        long j;
        dq5 dq5Var = this.d;
        ArrayList arrayList = dq5Var.Q1;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        boolean z = false;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    vh5 vh5Var = (vh5) view;
                    if (i == dq5Var.i2) {
                        vh5Var.setText(xo6.M0(2131752265, null));
                        return;
                    } else if (i == dq5Var.f2) {
                        if (dq5Var.a2) {
                            vh5Var.setText(xo6.M0(2131742168, null));
                            return;
                        } else {
                            vh5Var.setText(xo6.M0(2131749095, null));
                            return;
                        }
                    } else {
                        return;
                    }
                }
                return;
            }
            vw6 vw6Var = (vw6) view;
            if (i == dq5Var.b2) {
                if ((!dq5Var.V1 || dq5Var.W1) && dq5Var.i2 == -1 && !arrayList.isEmpty()) {
                    z = true;
                }
                vw6Var.b(2131232218, 7, xo6.M0(2131742832, null), z);
                return;
            }
            return;
        }
        yw6 yw6Var = (yw6) view;
        yw6Var.setTag(Integer.valueOf(i));
        int i4 = dq5Var.d2;
        if (i >= i4 && i < dq5Var.e2) {
            tLObject = (TLObject) arrayList.get(i - i4);
        } else {
            int i5 = dq5Var.g2;
            if (i >= i5 && i < dq5Var.h2) {
                tLObject = (TLObject) dq5Var.R1.get(i - i5);
            } else {
                tLObject = null;
            }
        }
        if (i < dq5Var.d2 || i >= (i2 = dq5Var.e2)) {
            i2 = dq5Var.h2;
        }
        if (tLObject instanceof TLRPC.TL_contact) {
            j = ((TLRPC.TL_contact) tLObject).user_id;
        } else if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.ChannelParticipant) {
            j = fi7.F1(((TLRPC.ChannelParticipant) tLObject).peer);
        } else {
            j = ((TLRPC.ChatParticipant) tLObject).user_id;
        }
        TLRPC.User a2 = pq7.v1(dq5Var.a).a2(Long.valueOf(j));
        if (a2 != null) {
            yw6Var.setCustomImageVisible(dq5Var.Y1.contains(Long.valueOf(a2.id)));
            if (i != i2 - 1) {
                z = true;
            }
            yw6Var.c(a2, null, null, z);
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        yw6 yw6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            yw6Var = new View(context);
                        } else {
                            ?? pt4Var = new pt4(context, null);
                            pt4Var.setViewType(6);
                            pt4Var.setIsSingleCell(true);
                            pt4Var.e(l8c.Og, l8c.Ah, l8c.Sg);
                            yw6Var = pt4Var;
                        }
                    } else {
                        ?? view = new View(context);
                        view.setLayoutParams(new hp9(-1, cn.M(56.0f)));
                        yw6Var = view;
                    }
                } else {
                    ?? vh5Var = new vh5(context, null);
                    n9c.h(l8c.Sg, null, vh5Var);
                    vh5Var.setTextColor(l8c.zh);
                    yw6Var = vh5Var;
                }
            } else {
                ?? vw6Var = new vw6(context, null);
                int i2 = l8c.Yg;
                vw6Var.a(i2, i2);
                vw6Var.setDividerColor(l8c.Pg);
                yw6Var = vw6Var;
            }
        } else {
            yw6 yw6Var2 = new yw6(6, 2, null, this.c, false);
            yw6Var2.setCustomRightImage(2131232207);
            yw6Var2.setNameColor(l8c.v0(null, l8c.Wg, false));
            int v0 = l8c.v0(null, l8c.Ug, false);
            int v02 = l8c.v0(null, l8c.Yg, false);
            yw6Var2.S = true;
            yw6Var2.L = v0;
            yw6Var2.M = v02;
            yw6Var2.setDividerColor(l8c.Pg);
            yw6Var = yw6Var2;
        }
        return new vp9(yw6Var);
    }
}

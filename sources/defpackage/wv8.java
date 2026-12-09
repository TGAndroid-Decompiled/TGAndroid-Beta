package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class wv8 extends gf9 {
    public final Context c;
    public final xv8 d;

    public wv8(xv8 xv8Var, Context context) {
        this.d = xv8Var;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 0 && i != 2 && i != 4) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.d.e;
    }

    @Override
    public final int d(int i) {
        xv8 xv8Var = this.d;
        if (i == xv8Var.x) {
            return 4;
        }
        if (i == xv8Var.n) {
            return 3;
        }
        if (i == xv8Var.f) {
            return 2;
        }
        if (i != xv8Var.h && i != xv8Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        String M0;
        String M02;
        xv8 xv8Var = this.d;
        boolean z = xv8Var.E;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        zk5 zk5Var = (zk5) view;
                        if (i == xv8Var.n) {
                            if (z) {
                                zk5Var.setText(kh6.G(xv8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                zk5Var.setText(kh6.M0(2131746508, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                gp6 gp6Var = (gp6) view;
                gp6Var.a(nwb.v6, nwb.u6);
                if (z) {
                    gp6Var.b(2131232109, 5, kh6.M0(2131753677, null), false);
                    return;
                } else {
                    kh6.M0(2131746536, null);
                    throw null;
                }
            }
            wtb wtbVar = (wtb) view;
            if (i == xv8Var.h) {
                if (z) {
                    wtbVar.setFixedSize(0);
                    wtbVar.setText(kh6.M0(2131753662, null));
                    return;
                }
                wtbVar.setFixedSize(8);
                wtbVar.setText(null);
                return;
            } else if (i == xv8Var.w) {
                wtbVar.setFixedSize(12);
                wtbVar.setText("");
                return;
            } else {
                return;
            }
        }
        jp6 jp6Var = (jp6) view;
        if (z) {
            long keyAt = xv8Var.getMessagesController().z0.keyAt(i - xv8Var.r);
            jp6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User X1 = xv8Var.getMessagesController().X1(Long.valueOf(keyAt));
                if (X1 != null) {
                    if (X1.bot) {
                        M02 = kh6.M0(2131753142, null).substring(0, 1).toUpperCase() + kh6.M0(2131753142, null).substring(1);
                    } else {
                        String str = X1.phone;
                        if (str != null && str.length() != 0) {
                            M02 = kwb.k(new StringBuilder("+"), X1.phone, ze8.g());
                        } else {
                            M02 = kh6.M0(2131747498, null);
                        }
                    }
                    if (i != xv8Var.s - 1) {
                        z2 = true;
                    }
                    jp6Var.c(X1, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat M03 = xv8Var.getMessagesController().M0(Long.valueOf(-keyAt));
            if (M03 != null) {
                int i3 = M03.participants_count;
                if (i3 != 0) {
                    M0 = kh6.G(i3, "Members", new Object[0]);
                } else if (M03.has_geo) {
                    M0 = kh6.M0(2131748377, null);
                } else if (!we2.t0(M03)) {
                    M0 = kh6.M0(2131748376, null);
                } else {
                    M0 = kh6.M0(2131748373, null);
                }
                if (i != xv8Var.s - 1) {
                    z2 = true;
                }
                jp6Var.c(M03, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        zk5 zk5Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        zk5 zk5Var2 = new zk5(this.c, nwb.L6, 21, 11, false, null);
                        zk5Var2.setHeight(43);
                        zk5Var = zk5Var2;
                    } else {
                        gtb gtbVar = new gtb(viewGroup.getContext());
                        gtbVar.k(kh6.M0(2131747581, null), false);
                        gtbVar.g(-1, nwb.p7);
                        zk5Var = gtbVar;
                    }
                } else {
                    zk5Var = new gp6(context, null);
                }
            } else {
                zk5Var = new wtb(context);
            }
        } else {
            jp6 jp6Var = new jp6(this.c, 7, 6, true, null);
            jp6Var.setDelegate(new p68(this, (byte) 17));
            zk5Var = jp6Var;
        }
        return new ig9(zk5Var);
    }
}

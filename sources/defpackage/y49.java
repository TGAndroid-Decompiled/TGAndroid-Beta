package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class y49 extends to9 {
    public final Context c;
    public final z49 d;

    public y49(z49 z49Var, Context context) {
        this.d = z49Var;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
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
        z49 z49Var = this.d;
        if (i == z49Var.x) {
            return 4;
        }
        if (i == z49Var.n) {
            return 3;
        }
        if (i == z49Var.f) {
            return 2;
        }
        if (i != z49Var.h && i != z49Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        String M0;
        String M02;
        z49 z49Var = this.d;
        boolean z = z49Var.H;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        xr5 xr5Var = (xr5) view;
                        if (i == z49Var.n) {
                            if (z) {
                                xr5Var.setText(xo6.G(z49Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                xr5Var.setText(xo6.M0(2131746403, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                vw6 vw6Var = (vw6) view;
                vw6Var.a(l8c.p6, l8c.o6);
                if (z) {
                    vw6Var.b(2131232114, 5, xo6.M0(2131753646, null), false);
                    return;
                } else {
                    xo6.M0(2131746431, null);
                    throw null;
                }
            }
            s5c s5cVar = (s5c) view;
            if (i == z49Var.h) {
                if (z) {
                    s5cVar.setFixedSize(0);
                    s5cVar.setText(xo6.M0(2131753631, null));
                    return;
                }
                s5cVar.setFixedSize(8);
                s5cVar.setText(null);
                return;
            } else if (i == z49Var.w) {
                s5cVar.setFixedSize(12);
                s5cVar.setText("");
                return;
            } else {
                return;
            }
        }
        yw6 yw6Var = (yw6) view;
        if (z) {
            long keyAt = z49Var.getMessagesController().C0.keyAt(i - z49Var.r);
            yw6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User a2 = z49Var.getMessagesController().a2(Long.valueOf(keyAt));
                if (a2 != null) {
                    if (a2.bot) {
                        M02 = xo6.M0(2131753111, null).substring(0, 1).toUpperCase() + xo6.M0(2131753111, null).substring(1);
                    } else {
                        String str = a2.phone;
                        if (str != null && str.length() != 0) {
                            M02 = xyb.j(new StringBuilder("+"), a2.phone, ao8.g());
                        } else {
                            M02 = xo6.M0(2131747394, null);
                        }
                    }
                    if (i != z49Var.s - 1) {
                        z2 = true;
                    }
                    yw6Var.c(a2, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat N0 = z49Var.getMessagesController().N0(Long.valueOf(-keyAt));
            if (N0 != null) {
                int i3 = N0.participants_count;
                if (i3 != 0) {
                    M0 = xo6.G(i3, "Members", new Object[0]);
                } else if (N0.has_geo) {
                    M0 = xo6.M0(2131748278, null);
                } else if (!hh2.t0(N0)) {
                    M0 = xo6.M0(2131748277, null);
                } else {
                    M0 = xo6.M0(2131748274, null);
                }
                if (i != z49Var.s - 1) {
                    z2 = true;
                }
                yw6Var.c(N0, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        xr5 xr5Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        xr5 xr5Var2 = new xr5(this.c, l8c.F6, 21, 11, false, null);
                        xr5Var2.setHeight(43);
                        xr5Var = xr5Var2;
                    } else {
                        c5c c5cVar = new c5c(viewGroup.getContext());
                        c5cVar.k(xo6.M0(2131747477, null), false);
                        c5cVar.g(-1, l8c.j7);
                        xr5Var = c5cVar;
                    }
                } else {
                    xr5Var = new vw6(context, null);
                }
            } else {
                xr5Var = new s5c(context);
            }
        } else {
            yw6 yw6Var = new yw6(7, 6, null, this.c, true);
            yw6Var.setDelegate(new xc8(this, (byte) 21));
            xr5Var = yw6Var;
        }
        return new vp9(xr5Var);
    }
}

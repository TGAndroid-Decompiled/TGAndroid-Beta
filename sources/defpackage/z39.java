package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
public final class z39 extends tn9 {
    public final Context c;
    public final a49 d;

    public z39(a49 a49Var, Context context) {
        this.d = a49Var;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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
        a49 a49Var = this.d;
        if (i == a49Var.x) {
            return 4;
        }
        if (i == a49Var.n) {
            return 3;
        }
        if (i == a49Var.f) {
            return 2;
        }
        if (i != a49Var.h && i != a49Var.w) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        String M0;
        String M02;
        a49 a49Var = this.d;
        boolean z = a49Var.H;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        tr5 tr5Var = (tr5) view;
                        if (i == a49Var.n) {
                            if (z) {
                                tr5Var.setText(uo6.G(a49Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                                return;
                            } else {
                                tr5Var.setText(uo6.M0(2131746406, null));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                sw6 sw6Var = (sw6) view;
                sw6Var.a(d7c.p6, d7c.o6);
                if (z) {
                    sw6Var.b(2131232114, 5, uo6.M0(2131753646, null), false);
                    return;
                } else {
                    uo6.M0(2131746434, null);
                    throw null;
                }
            }
            m4c m4cVar = (m4c) view;
            if (i == a49Var.h) {
                if (z) {
                    m4cVar.setFixedSize(0);
                    m4cVar.setText(uo6.M0(2131753631, null));
                    return;
                }
                m4cVar.setFixedSize(8);
                m4cVar.setText(null);
                return;
            } else if (i == a49Var.w) {
                m4cVar.setFixedSize(12);
                m4cVar.setText("");
                return;
            } else {
                return;
            }
        }
        ww6 ww6Var = (ww6) view;
        if (z) {
            long keyAt = a49Var.getMessagesController().C0.keyAt(i - a49Var.r);
            ww6Var.setTag(Long.valueOf(keyAt));
            if (keyAt > 0) {
                TLRPC.User b2 = a49Var.getMessagesController().b2(Long.valueOf(keyAt));
                if (b2 != null) {
                    if (b2.bot) {
                        M02 = uo6.M0(2131753111, null).substring(0, 1).toUpperCase() + uo6.M0(2131753111, null).substring(1);
                    } else {
                        String str = b2.phone;
                        if (str != null && str.length() != 0) {
                            M02 = bxb.k(new StringBuilder("+"), b2.phone, an8.g());
                        } else {
                            M02 = uo6.M0(2131747397, null);
                        }
                    }
                    if (i != a49Var.s - 1) {
                        z2 = true;
                    }
                    ww6Var.c(b2, null, M02, z2);
                    return;
                }
                return;
            }
            TLRPC.Chat O0 = a49Var.getMessagesController().O0(Long.valueOf(-keyAt));
            if (O0 != null) {
                int i3 = O0.participants_count;
                if (i3 != 0) {
                    M0 = uo6.G(i3, "Members", new Object[0]);
                } else if (O0.has_geo) {
                    M0 = uo6.M0(2131748281, null);
                } else if (!fh2.t0(O0)) {
                    M0 = uo6.M0(2131748280, null);
                } else {
                    M0 = uo6.M0(2131748277, null);
                }
                if (i != a49Var.s - 1) {
                    z2 = true;
                }
                ww6Var.c(O0, null, M0, z2);
                return;
            }
            return;
        }
        throw null;
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        tr5 tr5Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        tr5 tr5Var2 = new tr5(this.c, d7c.F6, 21, 11, false, null);
                        tr5Var2.setHeight(43);
                        tr5Var = tr5Var2;
                    } else {
                        w3c w3cVar = new w3c(viewGroup.getContext());
                        w3cVar.k(uo6.M0(2131747480, null), false);
                        w3cVar.g(-1, d7c.j7);
                        tr5Var = w3cVar;
                    }
                } else {
                    tr5Var = new sw6(context, null);
                }
            } else {
                tr5Var = new m4c(context);
            }
        } else {
            ww6 ww6Var = new ww6(7, 6, null, this.c, true);
            ww6Var.setDelegate(new dc8(this, (byte) 20));
            tr5Var = ww6Var;
        }
        return new vo9(tr5Var);
    }
}

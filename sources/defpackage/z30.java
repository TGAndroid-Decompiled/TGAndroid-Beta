package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class z30 extends fg9 {
    public final byte c;
    public final Context d;

    public z30(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        switch (this.c) {
            case 0:
                if (hh9Var.b() != 1) {
                    return false;
                }
                return true;
            default:
                int b = hh9Var.b();
                if (b != 1 && b != 2 && b != 3 && b != 4 && b != 7) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return 3;
            default:
                return 6;
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                if (i == 1) {
                    return 1;
                }
                return 2;
            default:
                if (i != 0 && i != 6) {
                    if (i == 7) {
                        return 1;
                    }
                    if (i != 5 && i != 8) {
                        return 2;
                    }
                    return 3;
                }
                return 0;
        }
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        int i2;
        String M0;
        String M02;
        String M03;
        switch (this.c) {
            case 0:
                int i3 = hh9Var.f;
                View view = hh9Var.a;
                if (i3 == 0) {
                    ((yl5) view).setText(ki6.M0(2131753909, null));
                    return;
                } else if (i3 == 1) {
                    ywb ywbVar = (ywb) view;
                    String M04 = ki6.M0(2131753907, null);
                    if (((m40) wsd.a.a()) == m40.b) {
                        i2 = 2131753905;
                    } else {
                        i2 = 2131753906;
                    }
                    ywbVar.c(M04, ki6.M0(i2, null), false, false);
                    return;
                } else {
                    ((qvb) view).setText(ki6.M0(2131753908, null));
                    return;
                }
            default:
                int i4 = hh9Var.f;
                View view2 = hh9Var.a;
                if (i4 == 0) {
                    yl5 yl5Var = (yl5) view2;
                    if (i == 0) {
                        M03 = ki6.M0(2131745627, null);
                    } else {
                        M03 = ki6.M0(2131745631, null);
                    }
                    yl5Var.setText(M03);
                    return;
                } else if (i4 == 1) {
                    ((evb) view2).f(ki6.M0(2131745630, null), wsd.f.a(), false);
                    return;
                } else if (i4 == 2) {
                    ywb ywbVar2 = (ywb) view2;
                    if (i == 1) {
                        ywbVar2.c(ki6.M0(2131745625, null), ss9.k(new StringBuilder(), ((gy9) wsd.b.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M05 = ki6.M0(2131745635, null);
                        cy9 cy9Var = (cy9) wsd.c.a();
                        if (cy9Var == cy9.a) {
                            M02 = ki6.M0(2131745634, null);
                        } else if (cy9Var == cy9.b) {
                            M02 = ki6.M0(2131745632, null);
                        } else {
                            M02 = ki6.M0(2131745633, null);
                        }
                        ywbVar2.c(M05, M02, false, true);
                        return;
                    } else if (i == 3) {
                        ywbVar2.c(ki6.M0(2131745628, null), ss9.k(new StringBuilder(), ((dy9) wsd.d.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        ywbVar2.c(ki6.M0(2131745636, null), ly9.a0(wsd.e.a()), false, false);
                        return;
                    }
                } else {
                    qvb qvbVar = (qvb) view2;
                    if (i == 5) {
                        M0 = ki6.M0(2131745626, null);
                    } else {
                        M0 = ki6.M0(2131745629, null);
                    }
                    qvbVar.setText(M0);
                    return;
                }
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View qvbVar;
        View qvbVar2;
        switch (this.c) {
            case 0:
                Context context = this.d;
                if (i == 0) {
                    qvbVar = new yl5(context);
                } else if (i == 1) {
                    qvbVar = new ywb(context);
                } else {
                    qvbVar = new qvb(context);
                }
                qvbVar.setLayoutParams(new tg9(-1, -2));
                return new hh9(qvbVar);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    qvbVar2 = new yl5(context2);
                } else if (i == 1) {
                    qvbVar2 = new evb(context2);
                } else if (i == 2) {
                    ywb ywbVar = new ywb(context2);
                    ywbVar.setCanDisable(true);
                    qvbVar2 = ywbVar;
                } else {
                    qvbVar2 = new qvb(context2);
                }
                qvbVar2.setLayoutParams(new tg9(-1, -2));
                return new hh9(qvbVar2);
        }
    }
}

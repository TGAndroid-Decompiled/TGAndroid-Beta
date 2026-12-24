package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class z30 extends ai9 {
    public final byte c;
    public final Context d;

    public z30(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        switch (this.c) {
            case 0:
                if (cj9Var.b() != 1) {
                    return false;
                }
                return true;
            default:
                int b = cj9Var.b();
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
    public final void t(cj9 cj9Var, int i) {
        int i2;
        String M0;
        String M02;
        String M03;
        switch (this.c) {
            case 0:
                int i3 = cj9Var.f;
                View view = cj9Var.a;
                if (i3 == 0) {
                    ((jm5) view).setText(wi6.M0(2131753909, null));
                    return;
                } else if (i3 == 1) {
                    fzb fzbVar = (fzb) view;
                    String M04 = wi6.M0(2131753907, null);
                    if (((m40) ewd.a.a()) == m40.b) {
                        i2 = 2131753905;
                    } else {
                        i2 = 2131753906;
                    }
                    fzbVar.c(M04, wi6.M0(i2, null), false, false);
                    return;
                } else {
                    ((wxb) view).setText(wi6.M0(2131753908, null));
                    return;
                }
            default:
                int i4 = cj9Var.f;
                View view2 = cj9Var.a;
                if (i4 == 0) {
                    jm5 jm5Var = (jm5) view2;
                    if (i == 0) {
                        M03 = wi6.M0(2131745577, null);
                    } else {
                        M03 = wi6.M0(2131745581, null);
                    }
                    jm5Var.setText(M03);
                    return;
                } else if (i4 == 1) {
                    ((kxb) view2).f(wi6.M0(2131745580, null), ewd.f.a(), false);
                    return;
                } else if (i4 == 2) {
                    fzb fzbVar2 = (fzb) view2;
                    if (i == 1) {
                        fzbVar2.c(wi6.M0(2131745575, null), nu9.l(new StringBuilder(), ((a0a) ewd.b.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M05 = wi6.M0(2131745585, null);
                        wz9 wz9Var = (wz9) ewd.c.a();
                        if (wz9Var == wz9.a) {
                            M02 = wi6.M0(2131745584, null);
                        } else if (wz9Var == wz9.b) {
                            M02 = wi6.M0(2131745582, null);
                        } else {
                            M02 = wi6.M0(2131745583, null);
                        }
                        fzbVar2.c(M05, M02, false, true);
                        return;
                    } else if (i == 3) {
                        fzbVar2.c(wi6.M0(2131745578, null), nu9.l(new StringBuilder(), ((xz9) ewd.d.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        fzbVar2.c(wi6.M0(2131745586, null), f0a.Z(ewd.e.a()), false, false);
                        return;
                    }
                } else {
                    wxb wxbVar = (wxb) view2;
                    if (i == 5) {
                        M0 = wi6.M0(2131745576, null);
                    } else {
                        M0 = wi6.M0(2131745579, null);
                    }
                    wxbVar.setText(M0);
                    return;
                }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View wxbVar;
        View wxbVar2;
        switch (this.c) {
            case 0:
                Context context = this.d;
                if (i == 0) {
                    wxbVar = new jm5(context);
                } else if (i == 1) {
                    wxbVar = new fzb(context);
                } else {
                    wxbVar = new wxb(context);
                }
                wxbVar.setLayoutParams(new oi9(-1, -2));
                return new cj9(wxbVar);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    wxbVar2 = new jm5(context2);
                } else if (i == 1) {
                    wxbVar2 = new kxb(context2);
                } else if (i == 2) {
                    fzb fzbVar = new fzb(context2);
                    fzbVar.setCanDisable(true);
                    wxbVar2 = fzbVar;
                } else {
                    wxbVar2 = new wxb(context2);
                }
                wxbVar2.setLayoutParams(new oi9(-1, -2));
                return new cj9(wxbVar2);
        }
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class z30 extends dg9 {
    public final byte c;
    public final Context d;

    public z30(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        switch (this.c) {
            case 0:
                if (fh9Var.b() != 1) {
                    return false;
                }
                return true;
            default:
                int b = fh9Var.b();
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
    public final void t(fh9 fh9Var, int i) {
        int i2;
        String M0;
        String M02;
        String M03;
        switch (this.c) {
            case 0:
                int i3 = fh9Var.f;
                View view = fh9Var.a;
                if (i3 == 0) {
                    ((wl5) view).setText(ii6.M0(2131753909, null));
                    return;
                } else if (i3 == 1) {
                    wwb wwbVar = (wwb) view;
                    String M04 = ii6.M0(2131753907, null);
                    if (((m40) usd.a.a()) == m40.b) {
                        i2 = 2131753905;
                    } else {
                        i2 = 2131753906;
                    }
                    wwbVar.c(M04, ii6.M0(i2, null), false, false);
                    return;
                } else {
                    ((ovb) view).setText(ii6.M0(2131753908, null));
                    return;
                }
            default:
                int i4 = fh9Var.f;
                View view2 = fh9Var.a;
                if (i4 == 0) {
                    wl5 wl5Var = (wl5) view2;
                    if (i == 0) {
                        M03 = ii6.M0(2131745627, null);
                    } else {
                        M03 = ii6.M0(2131745631, null);
                    }
                    wl5Var.setText(M03);
                    return;
                } else if (i4 == 1) {
                    ((cvb) view2).f(ii6.M0(2131745630, null), usd.f.a(), false);
                    return;
                } else if (i4 == 2) {
                    wwb wwbVar2 = (wwb) view2;
                    if (i == 1) {
                        wwbVar2.c(ii6.M0(2131745625, null), qs9.k(new StringBuilder(), ((ey9) usd.b.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M05 = ii6.M0(2131745635, null);
                        ay9 ay9Var = (ay9) usd.c.a();
                        if (ay9Var == ay9.a) {
                            M02 = ii6.M0(2131745634, null);
                        } else if (ay9Var == ay9.b) {
                            M02 = ii6.M0(2131745632, null);
                        } else {
                            M02 = ii6.M0(2131745633, null);
                        }
                        wwbVar2.c(M05, M02, false, true);
                        return;
                    } else if (i == 3) {
                        wwbVar2.c(ii6.M0(2131745628, null), qs9.k(new StringBuilder(), ((by9) usd.d.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        wwbVar2.c(ii6.M0(2131745636, null), jy9.a0(usd.e.a()), false, false);
                        return;
                    }
                } else {
                    ovb ovbVar = (ovb) view2;
                    if (i == 5) {
                        M0 = ii6.M0(2131745626, null);
                    } else {
                        M0 = ii6.M0(2131745629, null);
                    }
                    ovbVar.setText(M0);
                    return;
                }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View ovbVar;
        View ovbVar2;
        switch (this.c) {
            case 0:
                Context context = this.d;
                if (i == 0) {
                    ovbVar = new wl5(context);
                } else if (i == 1) {
                    ovbVar = new wwb(context);
                } else {
                    ovbVar = new ovb(context);
                }
                ovbVar.setLayoutParams(new rg9(-1, -2));
                return new fh9(ovbVar);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    ovbVar2 = new wl5(context2);
                } else if (i == 1) {
                    ovbVar2 = new cvb(context2);
                } else if (i == 2) {
                    wwb wwbVar = new wwb(context2);
                    wwbVar.setCanDisable(true);
                    ovbVar2 = wwbVar;
                } else {
                    ovbVar2 = new ovb(context2);
                }
                ovbVar2.setLayoutParams(new rg9(-1, -2));
                return new fh9(ovbVar2);
        }
    }
}

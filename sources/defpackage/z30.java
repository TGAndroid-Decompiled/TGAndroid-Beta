package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class z30 extends zf9 {
    public final byte c;
    public final Context d;

    public z30(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        switch (this.c) {
            case 0:
                if (bh9Var.b() != 1) {
                    return false;
                }
                return true;
            default:
                int b = bh9Var.b();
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
    public final void t(bh9 bh9Var, int i) {
        int i2;
        String M0;
        String M02;
        String M03;
        switch (this.c) {
            case 0:
                int i3 = bh9Var.f;
                View view = bh9Var.a;
                if (i3 == 0) {
                    ((tl5) view).setText(fi6.M0(2131753909, null));
                    return;
                } else if (i3 == 1) {
                    nwb nwbVar = (nwb) view;
                    String M04 = fi6.M0(2131753907, null);
                    if (((m40) isd.a.a()) == m40.b) {
                        i2 = 2131753905;
                    } else {
                        i2 = 2131753906;
                    }
                    nwbVar.c(M04, fi6.M0(i2, null), false, false);
                    return;
                } else {
                    ((fvb) view).setText(fi6.M0(2131753908, null));
                    return;
                }
            default:
                int i4 = bh9Var.f;
                View view2 = bh9Var.a;
                if (i4 == 0) {
                    tl5 tl5Var = (tl5) view2;
                    if (i == 0) {
                        M03 = fi6.M0(2131745627, null);
                    } else {
                        M03 = fi6.M0(2131745631, null);
                    }
                    tl5Var.setText(M03);
                    return;
                } else if (i4 == 1) {
                    ((tub) view2).f(fi6.M0(2131745630, null), isd.f.a(), false);
                    return;
                } else if (i4 == 2) {
                    nwb nwbVar2 = (nwb) view2;
                    if (i == 1) {
                        nwbVar2.c(fi6.M0(2131745625, null), ms9.k(new StringBuilder(), ((ay9) isd.b.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M05 = fi6.M0(2131745635, null);
                        wx9 wx9Var = (wx9) isd.c.a();
                        if (wx9Var == wx9.a) {
                            M02 = fi6.M0(2131745634, null);
                        } else if (wx9Var == wx9.b) {
                            M02 = fi6.M0(2131745632, null);
                        } else {
                            M02 = fi6.M0(2131745633, null);
                        }
                        nwbVar2.c(M05, M02, false, true);
                        return;
                    } else if (i == 3) {
                        nwbVar2.c(fi6.M0(2131745628, null), ms9.k(new StringBuilder(), ((xx9) isd.d.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        nwbVar2.c(fi6.M0(2131745636, null), fy9.a0(isd.e.a()), false, false);
                        return;
                    }
                } else {
                    fvb fvbVar = (fvb) view2;
                    if (i == 5) {
                        M0 = fi6.M0(2131745626, null);
                    } else {
                        M0 = fi6.M0(2131745629, null);
                    }
                    fvbVar.setText(M0);
                    return;
                }
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View fvbVar;
        View fvbVar2;
        switch (this.c) {
            case 0:
                Context context = this.d;
                if (i == 0) {
                    fvbVar = new tl5(context);
                } else if (i == 1) {
                    fvbVar = new nwb(context);
                } else {
                    fvbVar = new fvb(context);
                }
                fvbVar.setLayoutParams(new ng9(-1, -2));
                return new bh9(fvbVar);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    fvbVar2 = new tl5(context2);
                } else if (i == 1) {
                    fvbVar2 = new tub(context2);
                } else if (i == 2) {
                    nwb nwbVar = new nwb(context2);
                    nwbVar.setCanDisable(true);
                    fvbVar2 = nwbVar;
                } else {
                    fvbVar2 = new fvb(context2);
                }
                fvbVar2.setLayoutParams(new ng9(-1, -2));
                return new bh9(fvbVar2);
        }
    }
}

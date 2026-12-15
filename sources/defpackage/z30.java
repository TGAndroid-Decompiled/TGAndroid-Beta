package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class z30 extends cg9 {
    public final byte c;
    public final Context d;

    public z30(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        switch (this.c) {
            case 0:
                if (eh9Var.b() != 1) {
                    return false;
                }
                return true;
            default:
                int b = eh9Var.b();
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
    public final void t(eh9 eh9Var, int i) {
        int i2;
        String M0;
        String M02;
        String M03;
        switch (this.c) {
            case 0:
                int i3 = eh9Var.f;
                View view = eh9Var.a;
                if (i3 == 0) {
                    ((vl5) view).setText(hi6.M0(2131753909, null));
                    return;
                } else if (i3 == 1) {
                    uwb uwbVar = (uwb) view;
                    String M04 = hi6.M0(2131753907, null);
                    if (((m40) ssd.a.a()) == m40.b) {
                        i2 = 2131753905;
                    } else {
                        i2 = 2131753906;
                    }
                    uwbVar.c(M04, hi6.M0(i2, null), false, false);
                    return;
                } else {
                    ((mvb) view).setText(hi6.M0(2131753908, null));
                    return;
                }
            default:
                int i4 = eh9Var.f;
                View view2 = eh9Var.a;
                if (i4 == 0) {
                    vl5 vl5Var = (vl5) view2;
                    if (i == 0) {
                        M03 = hi6.M0(2131745627, null);
                    } else {
                        M03 = hi6.M0(2131745631, null);
                    }
                    vl5Var.setText(M03);
                    return;
                } else if (i4 == 1) {
                    ((avb) view2).f(hi6.M0(2131745630, null), ssd.f.a(), false);
                    return;
                } else if (i4 == 2) {
                    uwb uwbVar2 = (uwb) view2;
                    if (i == 1) {
                        uwbVar2.c(hi6.M0(2131745625, null), ps9.k(new StringBuilder(), ((dy9) ssd.b.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M05 = hi6.M0(2131745635, null);
                        zx9 zx9Var = (zx9) ssd.c.a();
                        if (zx9Var == zx9.a) {
                            M02 = hi6.M0(2131745634, null);
                        } else if (zx9Var == zx9.b) {
                            M02 = hi6.M0(2131745632, null);
                        } else {
                            M02 = hi6.M0(2131745633, null);
                        }
                        uwbVar2.c(M05, M02, false, true);
                        return;
                    } else if (i == 3) {
                        uwbVar2.c(hi6.M0(2131745628, null), ps9.k(new StringBuilder(), ((ay9) ssd.d.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        uwbVar2.c(hi6.M0(2131745636, null), iy9.a0(ssd.e.a()), false, false);
                        return;
                    }
                } else {
                    mvb mvbVar = (mvb) view2;
                    if (i == 5) {
                        M0 = hi6.M0(2131745626, null);
                    } else {
                        M0 = hi6.M0(2131745629, null);
                    }
                    mvbVar.setText(M0);
                    return;
                }
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View mvbVar;
        View mvbVar2;
        switch (this.c) {
            case 0:
                Context context = this.d;
                if (i == 0) {
                    mvbVar = new vl5(context);
                } else if (i == 1) {
                    mvbVar = new uwb(context);
                } else {
                    mvbVar = new mvb(context);
                }
                mvbVar.setLayoutParams(new qg9(-1, -2));
                return new eh9(mvbVar);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    mvbVar2 = new vl5(context2);
                } else if (i == 1) {
                    mvbVar2 = new avb(context2);
                } else if (i == 2) {
                    uwb uwbVar = new uwb(context2);
                    uwbVar.setCanDisable(true);
                    mvbVar2 = uwbVar;
                } else {
                    mvbVar2 = new mvb(context2);
                }
                mvbVar2.setLayoutParams(new qg9(-1, -2));
                return new eh9(mvbVar2);
        }
    }
}

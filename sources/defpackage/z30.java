package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class z30 extends xe9 {
    public final byte c;
    public final Context d;

    public z30(Context context, byte b) {
        this.c = b;
        this.d = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        switch (this.c) {
            case 0:
                if (zf9Var.b() != 1) {
                    return false;
                }
                return true;
            default:
                int b = zf9Var.b();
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
    public final void t(zf9 zf9Var, int i) {
        int i2;
        String M0;
        String M02;
        String M03;
        switch (this.c) {
            case 0:
                int i3 = zf9Var.f;
                View view = zf9Var.a;
                if (i3 == 0) {
                    ((yk5) view).setText(jh6.M0(2131753909, null));
                    return;
                } else if (i3 == 1) {
                    avb avbVar = (avb) view;
                    String M04 = jh6.M0(2131753907, null);
                    if (((m40) qqd.a.a()) == m40.b) {
                        i2 = 2131753905;
                    } else {
                        i2 = 2131753906;
                    }
                    avbVar.c(M04, jh6.M0(i2, null), false, false);
                    return;
                } else {
                    ((rtb) view).setText(jh6.M0(2131753908, null));
                    return;
                }
            default:
                int i4 = zf9Var.f;
                View view2 = zf9Var.a;
                if (i4 == 0) {
                    yk5 yk5Var = (yk5) view2;
                    if (i == 0) {
                        M03 = jh6.M0(2131745643, null);
                    } else {
                        M03 = jh6.M0(2131745647, null);
                    }
                    yk5Var.setText(M03);
                    return;
                } else if (i4 == 1) {
                    ((ftb) view2).f(jh6.M0(2131745646, null), qqd.f.a(), false);
                    return;
                } else if (i4 == 2) {
                    avb avbVar2 = (avb) view2;
                    if (i == 1) {
                        avbVar2.c(jh6.M0(2131745641, null), gp9.l(new StringBuilder(), ((uw9) qqd.b.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M05 = jh6.M0(2131745651, null);
                        qw9 qw9Var = (qw9) qqd.c.a();
                        if (qw9Var == qw9.a) {
                            M02 = jh6.M0(2131745650, null);
                        } else if (qw9Var == qw9.b) {
                            M02 = jh6.M0(2131745648, null);
                        } else {
                            M02 = jh6.M0(2131745649, null);
                        }
                        avbVar2.c(M05, M02, false, true);
                        return;
                    } else if (i == 3) {
                        avbVar2.c(jh6.M0(2131745644, null), gp9.l(new StringBuilder(), ((rw9) qqd.d.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        avbVar2.c(jh6.M0(2131745652, null), zw9.a0(qqd.e.a()), false, false);
                        return;
                    }
                } else {
                    rtb rtbVar = (rtb) view2;
                    if (i == 5) {
                        M0 = jh6.M0(2131745642, null);
                    } else {
                        M0 = jh6.M0(2131745645, null);
                    }
                    rtbVar.setText(M0);
                    return;
                }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View rtbVar;
        View rtbVar2;
        switch (this.c) {
            case 0:
                Context context = this.d;
                if (i == 0) {
                    rtbVar = new yk5(context);
                } else if (i == 1) {
                    rtbVar = new avb(context);
                } else {
                    rtbVar = new rtb(context);
                }
                rtbVar.setLayoutParams(new lf9(-1, -2));
                return new zf9(rtbVar);
            default:
                Context context2 = this.d;
                if (i == 0) {
                    rtbVar2 = new yk5(context2);
                } else if (i == 1) {
                    rtbVar2 = new ftb(context2);
                } else if (i == 2) {
                    avb avbVar = new avb(context2);
                    avbVar.setCanDisable(true);
                    rtbVar2 = avbVar;
                } else {
                    rtbVar2 = new rtb(context2);
                }
                rtbVar2.setLayoutParams(new lf9(-1, -2));
                return new zf9(rtbVar2);
        }
    }
}

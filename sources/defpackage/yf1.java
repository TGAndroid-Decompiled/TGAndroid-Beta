package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yf1 extends ai9 {
    public final fg1 c;

    public yf1(fg1 fg1Var) {
        this.c = fg1Var;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int i;
        fg1 fg1Var = this.c;
        bi9 bi9Var = fg1Var.b;
        ArrayList arrayList = fg1Var.w;
        if (bi9Var != null) {
            ArrayList arrayList2 = bi9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                bi9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                fg1Var.b.L2.add(Long.valueOf(bm.y2(3, arrayList.size() + 3)));
            }
        }
        if (arrayList.size() > 0) {
            i = arrayList.size() + 2;
        } else {
            i = 0;
        }
        return i + 3;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 0;
        }
        if (i == b() - 1) {
            return 2;
        }
        return 4;
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        int i2;
        int i3;
        boolean z;
        fg1 fg1Var = this.c;
        long j = fg1Var.y;
        int i4 = cj9Var.f;
        View view = cj9Var.a;
        if (i4 != 0) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        return;
                    }
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) fg1Var.w.get(i - 4);
                    bg1 bg1Var = (bg1) view;
                    if (tL_username.editable) {
                        fg1Var.F = bg1Var;
                    } else if (fg1Var.F == bg1Var) {
                        fg1Var.F = null;
                    }
                    if (i < b() - 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bg1Var.a(tL_username, z, false, fg1Var.y);
                    return;
                }
                fg1Var.n = true;
                zf1 zf1Var = (zf1) view;
                fg1Var.E = zf1Var;
                zf1Var.a.setText(fg1Var.r);
                fg1Var.n = false;
                return;
            }
            wxb wxbVar = (wxb) view;
            if (j != 0) {
                i3 = 2131752912;
            } else {
                i3 = 2131743118;
            }
            wxbVar.setText(wi6.M0(i3, null));
            return;
        }
        jm5 jm5Var = (jm5) view;
        if (i == 0) {
            if (j != 0) {
                i2 = 2131752960;
            } else {
                i2 = 2131745082;
            }
        } else {
            i2 = 2131743119;
        }
        jm5Var.setText(wi6.M0(i2, null));
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        fg1 fg1Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new cj9(new xf1(this, fg1Var.getParentActivity(), fg1Var.getResourceProvider()));
                    }
                    return new cj9(new zf1(fg1Var, fg1Var.getParentActivity()));
                }
                return new cj9(new wxb(fg1Var.getParentActivity()));
            }
            eg1 eg1Var = new eg1(fg1Var, fg1Var.getParentActivity());
            eg1Var.setTag(-33024);
            return new cj9(eg1Var);
        }
        return new cj9(new jm5(fg1Var.getParentActivity()));
    }
}

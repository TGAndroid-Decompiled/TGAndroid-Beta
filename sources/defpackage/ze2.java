package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class ze2 extends gh9 {
    public final byte c;
    public final Context d;
    public final Object e;

    public ze2(byte b, Context context, Object obj) {
        this.c = b;
        this.e = obj;
        this.d = context;
    }

    @Override
    public final int b() {
        int i;
        switch (this.c) {
            case 0:
                af2 af2Var = (af2) this.e;
                if (!af2Var.d.isEmpty()) {
                    i = af2Var.n.size() + 1;
                } else {
                    i = 0;
                }
                return i + 2;
            default:
                return 14;
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == 0) {
                    return 3;
                }
                if (i == 1) {
                    return 0;
                }
                if (i == 2) {
                    return 1;
                }
                return 2;
            default:
                return super.d(i);
        }
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        float f;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                View view = ci9Var.a;
                af2 af2Var = (af2) obj;
                int d = d(i);
                if (d != 0) {
                    if (d != 1) {
                        if (d == 2) {
                            lsb lsbVar = (lsb) af2Var.n.get(i - 3);
                            ((zc0) view).a(lsbVar, af2Var.d.contains(lsbVar.reaction), af2.h0(af2Var));
                            return;
                        }
                        return;
                    }
                    ((bm5) view).setText(fj6.M0(2131747354, null));
                    return;
                }
                fje fjeVar = (fje) view;
                ane.X(fjeVar.getTextView(), yle.v6, null);
                int i2 = af2Var.s;
                if (i2 == 1) {
                    fjeVar.setText(fj6.M0(2131751070, null));
                    return;
                } else if (i2 == 0) {
                    fjeVar.setText(fj6.M0(2131751082, null));
                    return;
                } else if (i2 == 2) {
                    fjeVar.setText(fj6.M0(2131751352, null));
                    return;
                } else {
                    return;
                }
            default:
                r58 r58Var = (r58) ci9Var.a;
                s58 s58Var = (s58) obj;
                r58Var.getLayoutParams().height = ((s58Var.getHeight() - s58Var.getPaddingTop()) - s58Var.getPaddingBottom()) / 2;
                fh8 fh8Var = s58Var.l3;
                if (fh8Var != null) {
                    r58Var.a = fh8Var.b(i);
                    r58Var.invalidate();
                    if (s58Var.k3 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    r58Var.b = f;
                    r58Var.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                af2 af2Var = (af2) obj;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            return new ci9(new zc0(context, false, false));
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        nm.F2(af2Var.r);
                        frameLayout.addView(af2Var.r);
                        frameLayout.setLayoutParams(new oh9(-1, -2));
                        return new ci9(frameLayout);
                    }
                    return new ci9(new bm5(context, 23));
                }
                return new ci9(new fje(context));
            default:
                return new ci9(new r58((s58) obj, context));
        }
    }
}

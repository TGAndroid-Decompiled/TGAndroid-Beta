package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public final class ye2 extends of9 {
    public final byte c;
    public final Context d;
    public final Object e;

    public ye2(byte b, Context context, Object obj) {
        this.c = b;
        this.e = obj;
        this.d = context;
    }

    @Override
    public final int b() {
        int i;
        switch (this.c) {
            case 0:
                ze2 ze2Var = (ze2) this.e;
                if (!ze2Var.d.isEmpty()) {
                    i = ze2Var.n.size() + 1;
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
    public final void t(kg9 kg9Var, int i) {
        float f;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                View view = kg9Var.a;
                ze2 ze2Var = (ze2) obj;
                int d = d(i);
                if (d != 0) {
                    if (d != 1) {
                        if (d == 2) {
                            dqb dqbVar = (dqb) ze2Var.n.get(i - 3);
                            ((zc0) view).a(dqbVar, ze2Var.d.contains(dqbVar.reaction), ze2.h0(ze2Var));
                            return;
                        }
                        return;
                    }
                    ((zl5) view).setText(ki6.M0(2131747387, null));
                    return;
                }
                jge jgeVar = (jge) view;
                cke.X(jgeVar.getTextView(), aje.v6, null);
                int i2 = ze2Var.s;
                if (i2 == 1) {
                    jgeVar.setText(ki6.M0(2131751070, null));
                    return;
                } else if (i2 == 0) {
                    jgeVar.setText(ki6.M0(2131751082, null));
                    return;
                } else if (i2 == 2) {
                    jgeVar.setText(ki6.M0(2131751352, null));
                    return;
                } else {
                    return;
                }
            default:
                y38 y38Var = (y38) kg9Var.a;
                z38 z38Var = (z38) obj;
                y38Var.getLayoutParams().height = ((z38Var.getHeight() - z38Var.getPaddingTop()) - z38Var.getPaddingBottom()) / 2;
                nf8 nf8Var = z38Var.l3;
                if (nf8Var != null) {
                    y38Var.a = nf8Var.b(i);
                    y38Var.invalidate();
                    if (z38Var.k3 == i) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    y38Var.b = f;
                    y38Var.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                ze2 ze2Var = (ze2) obj;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            return new kg9(new zc0(context, false, false));
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        nm.F2(ze2Var.r);
                        frameLayout.addView(ze2Var.r);
                        frameLayout.setLayoutParams(new wf9(-1, -2));
                        return new kg9(frameLayout);
                    }
                    return new kg9(new zl5(context, 23));
                }
                return new kg9(new jge(context));
            default:
                return new kg9(new y38((z38) obj, context));
        }
    }
}

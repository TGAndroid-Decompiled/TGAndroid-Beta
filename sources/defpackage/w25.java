package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class w25 extends wn9 {
    public final c35 c;

    public w25(c35 c35Var) {
        this.c = c35Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        t17 t17Var;
        int i2 = i - 2;
        c35 c35Var = this.c;
        ArrayList arrayList = c35Var.f0;
        if (c35Var.g0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (c35Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return qo6.e0(((urb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = c35Var.j0;
        if (list != null && i2 >= 0 && i2 < list.size() && (t17Var = (t17) c35Var.j0.get(i2)) != null) {
            long j = t17Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return qo6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(oo9 oo9Var, float f, int[] iArr) {
        int i;
        int e = e();
        c35 c35Var = this.c;
        p52 p52Var = c35Var.e;
        float f2 = p52Var.J;
        int width = (int) (((int) (((oo9Var.getWidth() - oo9Var.getPaddingLeft()) - oo9Var.getPaddingRight()) / f2)) * c35Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (an.Y1(f, 0, Math.max(0, i - ((an.q.y - oo9Var.getPaddingTop()) - oo9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, p52Var.J * round) + 2;
        iArr[1] = oo9Var.getPaddingTop() + ((int) ((Y1 - round) * width));
    }

    @Override
    public final float H(oo9 oo9Var) {
        c35 c35Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, oo9Var.computeVerticalScrollOffset() - c35Var.getPadding()) - oo9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((oo9Var.getWidth() - oo9Var.getPaddingLeft()) - oo9Var.getPaddingRight()) / f)) * c35Var.S))) - (an.q.y - oo9Var.getPaddingTop()));
    }

    @Override
    public final int b() {
        return e() + 3;
    }

    @Override
    public final int d(int i) {
        if (i != 0 && i != b() - 1) {
            if (i == 1) {
                return 1;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final int e() {
        int size;
        c35 c35Var = this.c;
        List list = c35Var.j0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (c35Var.g0) {
            return size + 1;
        }
        if (c35Var.h0) {
            return c35Var.f0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        c35 c35Var = this.c;
        ArrayList arrayList = c35Var.n0;
        ArrayList arrayList2 = c35Var.f0;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            z25 z25Var = (z25) view;
            if (i == 0) {
                i3 = c35Var.getPadding();
            }
            z25Var.a = i3;
        } else if (i2 == 2) {
            y25 y25Var = (y25) view;
            boolean z4 = true;
            if (i == 2) {
                z = true;
            } else {
                z = false;
            }
            if (i == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            y25Var.b0 = z;
            y25Var.c0 = z2;
            y25Var.Q = new v25(this, y25Var, (byte) 0);
            y25Var.R = new v25(this, y25Var, (byte) 1);
            int i4 = i - 2;
            if (c35Var.g0) {
                if (i4 == 0) {
                    y25Var.f(-1, false, false);
                    y25Var.e(arrayList2.size(), (urb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (c35Var.h0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    y25Var.f(-1, false, false);
                    y25Var.e(0, (urb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = c35Var.j0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                t17 t17Var = (t17) c35Var.j0.get(i4);
                if (arrayList.isEmpty() && !c35Var.U) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(t17Var);
                if (y25Var.W != t17Var) {
                    z4 = false;
                }
                y25Var.f(indexOf, z3, z4);
                y25Var.W = t17Var;
                if (t17Var != null && t17Var.b && !t17Var.d()) {
                    str = an.h0(t17Var.E, false, false);
                } else {
                    str = null;
                }
                y25Var.g(str);
                y25Var.J = null;
                if (t17Var == null) {
                    y25Var.S = null;
                } else if (t17Var.b) {
                    y25Var.S = qo6.M0(2131753886, null) + ", " + qo6.z(t17Var.E);
                } else {
                    y25Var.S = qo6.M0(2131753901, null);
                }
                y25Var.b(t17Var);
                y25Var.invalidate();
                if (c35Var.Q) {
                    y25Var.M.setOnClickListener(new b0(this, t17Var, y25Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View y25Var;
        float f;
        float f2;
        c35 c35Var = this.c;
        if (i == 0) {
            y25Var = new z25(c35Var, c35Var.getContext());
        } else if (i == 1) {
            Context context = c35Var.getContext();
            boolean z = c35Var.P;
            b6 b6Var = new b6(context, (byte) 16);
            if (z) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            b6Var.setPadding(an.M(f), an.M(16.0f), an.M(8.0f), an.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(an.o());
            textView.setText(c35Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, tzg.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            c35Var.o0 = b6Var;
            y25Var = b6Var;
        } else {
            y25Var = new y25(c35Var.getContext(), c35Var.b, c35Var.S, c35Var.Q);
        }
        return new pp9(y25Var);
    }

    @Override
    public final void y(pp9 pp9Var) {
        boolean z;
        c35 c35Var = this.c;
        ArrayList arrayList = c35Var.n0;
        if (pp9Var.f == 2) {
            y25 y25Var = (y25) pp9Var.a;
            Object obj = y25Var.W;
            if (obj instanceof t17) {
                t17 t17Var = (t17) obj;
                if (arrayList.isEmpty() && !c35Var.U) {
                    z = false;
                } else {
                    z = true;
                }
                y25Var.f(arrayList.indexOf(t17Var), z, false);
                return;
            }
            y25Var.f(-1, false, false);
        }
    }
}

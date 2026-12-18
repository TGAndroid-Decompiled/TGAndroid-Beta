package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class y15 extends jm9 {
    public final e25 c;

    public y15(e25 e25Var) {
        this.c = e25Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        p07 p07Var;
        int i2 = i - 2;
        e25 e25Var = this.c;
        ArrayList arrayList = e25Var.f0;
        if (e25Var.g0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (e25Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return on6.e0(((aqb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = e25Var.j0;
        if (list != null && i2 >= 0 && i2 < list.size() && (p07Var = (p07) e25Var.j0.get(i2)) != null) {
            long j = p07Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return on6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        int i;
        int e = e();
        e25 e25Var = this.c;
        z42 z42Var = e25Var.e;
        float f2 = z42Var.J;
        int width = (int) (((int) (((bn9Var.getWidth() - bn9Var.getPaddingLeft()) - bn9Var.getPaddingRight()) / f2)) * e25Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float X1 = (cm.X1(f, 0, Math.max(0, i - ((cm.q.y - bn9Var.getPaddingTop()) - bn9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(X1);
        iArr[0] = Math.max(0, z42Var.J * round) + 2;
        iArr[1] = bn9Var.getPaddingTop() + ((int) ((X1 - round) * width));
    }

    @Override
    public final float H(bn9 bn9Var) {
        e25 e25Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, bn9Var.computeVerticalScrollOffset() - e25Var.getPadding()) - bn9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((bn9Var.getWidth() - bn9Var.getPaddingLeft()) - bn9Var.getPaddingRight()) / f)) * e25Var.S))) - (cm.q.y - bn9Var.getPaddingTop()));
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
        e25 e25Var = this.c;
        List list = e25Var.j0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (e25Var.g0) {
            return size + 1;
        }
        if (e25Var.h0) {
            return e25Var.f0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        e25 e25Var = this.c;
        ArrayList arrayList = e25Var.n0;
        ArrayList arrayList2 = e25Var.f0;
        int i2 = co9Var.f;
        View view = co9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            b25 b25Var = (b25) view;
            if (i == 0) {
                i3 = e25Var.getPadding();
            }
            b25Var.a = i3;
        } else if (i2 == 2) {
            a25 a25Var = (a25) view;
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
            a25Var.b0 = z;
            a25Var.c0 = z2;
            a25Var.Q = new x15(this, a25Var, (byte) 0);
            a25Var.R = new x15(this, a25Var, (byte) 1);
            int i4 = i - 2;
            if (e25Var.g0) {
                if (i4 == 0) {
                    a25Var.f(-1, false, false);
                    a25Var.e(arrayList2.size(), (aqb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (e25Var.h0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    a25Var.f(-1, false, false);
                    a25Var.e(0, (aqb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = e25Var.j0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                p07 p07Var = (p07) e25Var.j0.get(i4);
                if (arrayList.isEmpty() && !e25Var.U) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(p07Var);
                if (a25Var.W != p07Var) {
                    z4 = false;
                }
                a25Var.f(indexOf, z3, z4);
                a25Var.W = p07Var;
                if (p07Var != null && p07Var.b && !p07Var.d()) {
                    str = cm.h0(p07Var.E, false, false);
                } else {
                    str = null;
                }
                a25Var.g(str);
                a25Var.J = null;
                if (p07Var == null) {
                    a25Var.S = null;
                } else if (p07Var.b) {
                    a25Var.S = on6.M0(2131753918, null) + ", " + on6.z(p07Var.E);
                } else {
                    a25Var.S = on6.M0(2131753933, null);
                }
                a25Var.b(p07Var);
                a25Var.invalidate();
                if (e25Var.Q) {
                    a25Var.M.setOnClickListener(new b0(this, p07Var, a25Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View a25Var;
        float f;
        float f2;
        e25 e25Var = this.c;
        if (i == 0) {
            a25Var = new b25(e25Var, e25Var.getContext());
        } else if (i == 1) {
            Context context = e25Var.getContext();
            boolean z = e25Var.P;
            b6 b6Var = new b6(context, (byte) 15);
            if (z) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            b6Var.setPadding(cm.M(f), cm.M(16.0f), cm.M(8.0f), cm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(cm.o());
            textView.setText(e25Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, zdf.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            e25Var.o0 = b6Var;
            a25Var = b6Var;
        } else {
            a25Var = new a25(e25Var.getContext(), e25Var.b, e25Var.S, e25Var.Q);
        }
        return new co9(a25Var);
    }

    @Override
    public final void y(co9 co9Var) {
        boolean z;
        e25 e25Var = this.c;
        ArrayList arrayList = e25Var.n0;
        if (co9Var.f == 2) {
            a25 a25Var = (a25) co9Var.a;
            Object obj = a25Var.W;
            if (obj instanceof p07) {
                p07 p07Var = (p07) obj;
                if (arrayList.isEmpty() && !e25Var.U) {
                    z = false;
                } else {
                    z = true;
                }
                a25Var.f(arrayList.indexOf(p07Var), z, false);
                return;
            }
            a25Var.f(-1, false, false);
        }
    }
}

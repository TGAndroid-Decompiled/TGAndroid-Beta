package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class wu4 extends z99 {
    public final cv4 c;

    public wu4(cv4 cv4Var) {
        this.c = cv4Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        if (ub9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        uq6 uq6Var;
        int i2 = i - 2;
        cv4 cv4Var = this.c;
        ArrayList arrayList = cv4Var.c0;
        if (cv4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (cv4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return xd6.e0(((zbb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = cv4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (uq6Var = (uq6) cv4Var.g0.get(i2)) != null) {
            long j = uq6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return xd6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        int i;
        int e = e();
        cv4 cv4Var = this.c;
        ar0 ar0Var = cv4Var.e;
        float f2 = ar0Var.J;
        int width = (int) (((int) (((ra9Var.getWidth() - ra9Var.getPaddingLeft()) - ra9Var.getPaddingRight()) / f2)) * cv4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float V1 = (hl.V1(f, 0, Math.max(0, i - ((hl.q.y - ra9Var.getPaddingTop()) - ra9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(V1);
        iArr[0] = Math.max(0, ar0Var.J * round) + 2;
        iArr[1] = ra9Var.getPaddingTop() + ((int) ((V1 - round) * width));
    }

    @Override
    public final float H(ra9 ra9Var) {
        cv4 cv4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, ra9Var.computeVerticalScrollOffset() - cv4Var.getPadding()) - ra9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((ra9Var.getWidth() - ra9Var.getPaddingLeft()) - ra9Var.getPaddingRight()) / f)) * cv4Var.P))) - (hl.q.y - ra9Var.getPaddingTop()));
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
        cv4 cv4Var = this.c;
        List list = cv4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (cv4Var.d0) {
            return size + 1;
        }
        if (cv4Var.e0) {
            return cv4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        cv4 cv4Var = this.c;
        ArrayList arrayList = cv4Var.k0;
        ArrayList arrayList2 = cv4Var.c0;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            zu4 zu4Var = (zu4) view;
            if (i == 0) {
                i3 = cv4Var.getPadding();
            }
            zu4Var.a = i3;
        } else if (i2 == 2) {
            yu4 yu4Var = (yu4) view;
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
            yu4Var.V = z;
            yu4Var.W = z2;
            yu4Var.N = new vu4(this, yu4Var, (byte) 0);
            yu4Var.O = new vu4(this, yu4Var, (byte) 1);
            int i4 = i - 2;
            if (cv4Var.d0) {
                if (i4 == 0) {
                    yu4Var.f(-1, false, false);
                    yu4Var.e(arrayList2.size(), (zbb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (cv4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    yu4Var.f(-1, false, false);
                    yu4Var.e(0, (zbb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = cv4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                uq6 uq6Var = (uq6) cv4Var.g0.get(i4);
                if (arrayList.isEmpty() && !cv4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(uq6Var);
                if (yu4Var.T != uq6Var) {
                    z4 = false;
                }
                yu4Var.f(indexOf, z3, z4);
                yu4Var.T = uq6Var;
                if (uq6Var != null && uq6Var.b && !uq6Var.d()) {
                    str = hl.h0(uq6Var.E, false, false);
                } else {
                    str = null;
                }
                yu4Var.g(str);
                yu4Var.G = null;
                if (uq6Var == null) {
                    yu4Var.P = null;
                } else if (uq6Var.b) {
                    yu4Var.P = xd6.M0(2131753918, null) + ", " + xd6.z(uq6Var.E);
                } else {
                    yu4Var.P = xd6.M0(2131753933, null);
                }
                yu4Var.b(uq6Var);
                yu4Var.invalidate();
                if (cv4Var.N) {
                    yu4Var.J.setOnClickListener(new c0(this, uq6Var, yu4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View yu4Var;
        float f;
        float f2;
        cv4 cv4Var = this.c;
        if (i == 0) {
            yu4Var = new zu4(cv4Var, cv4Var.getContext());
        } else if (i == 1) {
            Context context = cv4Var.getContext();
            boolean z = cv4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            if (z) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            b6Var.setPadding(hl.M(f), hl.M(16.0f), hl.M(8.0f), hl.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(hl.o());
            textView.setText(cv4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, rwe.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            cv4Var.l0 = b6Var;
            yu4Var = b6Var;
        } else {
            yu4Var = new yu4(cv4Var.getContext(), cv4Var.b, cv4Var.P, cv4Var.N);
        }
        return new ub9(yu4Var);
    }

    @Override
    public final void y(ub9 ub9Var) {
        boolean z;
        cv4 cv4Var = this.c;
        ArrayList arrayList = cv4Var.k0;
        if (ub9Var.f == 2) {
            yu4 yu4Var = (yu4) ub9Var.a;
            Object obj = yu4Var.T;
            if (obj instanceof uq6) {
                uq6 uq6Var = (uq6) obj;
                if (arrayList.isEmpty() && !cv4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                yu4Var.f(arrayList.indexOf(uq6Var), z, false);
                return;
            }
            yu4Var.f(-1, false, false);
        }
    }
}

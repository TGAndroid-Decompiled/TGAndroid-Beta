package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class xx4 extends of9 {
    public final dy4 c;

    public xx4(dy4 dy4Var) {
        this.c = dy4Var;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        wu6 wu6Var;
        int i2 = i - 2;
        dy4 dy4Var = this.c;
        ArrayList arrayList = dy4Var.c0;
        if (dy4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (dy4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return ki6.e0(((iib) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = dy4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (wu6Var = (wu6) dy4Var.g0.get(i2)) != null) {
            long j = wu6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return ki6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(gg9 gg9Var, float f, int[] iArr) {
        int i;
        int e = e();
        dy4 dy4Var = this.c;
        js0 js0Var = dy4Var.e;
        float f2 = js0Var.J;
        int width = (int) (((int) (((gg9Var.getWidth() - gg9Var.getPaddingLeft()) - gg9Var.getPaddingRight()) / f2)) * dy4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float X1 = (bm.X1(f, 0, Math.max(0, i - ((bm.q.y - gg9Var.getPaddingTop()) - gg9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(X1);
        iArr[0] = Math.max(0, js0Var.J * round) + 2;
        iArr[1] = gg9Var.getPaddingTop() + ((int) ((X1 - round) * width));
    }

    @Override
    public final float H(gg9 gg9Var) {
        dy4 dy4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, gg9Var.computeVerticalScrollOffset() - dy4Var.getPadding()) - gg9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((gg9Var.getWidth() - gg9Var.getPaddingLeft()) - gg9Var.getPaddingRight()) / f)) * dy4Var.P))) - (bm.q.y - gg9Var.getPaddingTop()));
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
        dy4 dy4Var = this.c;
        List list = dy4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (dy4Var.d0) {
            return size + 1;
        }
        if (dy4Var.e0) {
            return dy4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        dy4 dy4Var = this.c;
        ArrayList arrayList = dy4Var.k0;
        ArrayList arrayList2 = dy4Var.c0;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            ay4 ay4Var = (ay4) view;
            if (i == 0) {
                i3 = dy4Var.getPadding();
            }
            ay4Var.a = i3;
        } else if (i2 == 2) {
            zx4 zx4Var = (zx4) view;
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
            zx4Var.V = z;
            zx4Var.W = z2;
            zx4Var.N = new vx4(this, zx4Var, (byte) 0);
            zx4Var.O = new vx4(this, zx4Var, (byte) 1);
            int i4 = i - 2;
            if (dy4Var.d0) {
                if (i4 == 0) {
                    zx4Var.f(-1, false, false);
                    zx4Var.e(arrayList2.size(), (iib) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (dy4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    zx4Var.f(-1, false, false);
                    zx4Var.e(0, (iib) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = dy4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                wu6 wu6Var = (wu6) dy4Var.g0.get(i4);
                if (arrayList.isEmpty() && !dy4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(wu6Var);
                if (zx4Var.T != wu6Var) {
                    z4 = false;
                }
                zx4Var.f(indexOf, z3, z4);
                zx4Var.T = wu6Var;
                if (wu6Var != null && wu6Var.b && !wu6Var.d()) {
                    str = bm.h0(wu6Var.E, false, false);
                } else {
                    str = null;
                }
                zx4Var.g(str);
                zx4Var.G = null;
                if (wu6Var == null) {
                    zx4Var.P = null;
                } else if (wu6Var.b) {
                    zx4Var.P = ki6.M0(2131753918, null) + ", " + ki6.z(wu6Var.E);
                } else {
                    zx4Var.P = ki6.M0(2131753933, null);
                }
                zx4Var.b(wu6Var);
                zx4Var.invalidate();
                if (dy4Var.N) {
                    zx4Var.J.setOnClickListener(new wx4(this, wu6Var, zx4Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View zx4Var;
        float f;
        float f2;
        dy4 dy4Var = this.c;
        if (i == 0) {
            zx4Var = new ay4(dy4Var, dy4Var.getContext());
        } else if (i == 1) {
            Context context = dy4Var.getContext();
            boolean z = dy4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            if (z) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            b6Var.setPadding(bm.M(f), bm.M(16.0f), bm.M(8.0f), bm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(bm.o());
            textView.setText(dy4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, l3f.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            dy4Var.l0 = b6Var;
            zx4Var = b6Var;
        } else {
            zx4Var = new zx4(dy4Var.getContext(), dy4Var.b, dy4Var.P, dy4Var.N);
        }
        return new hh9(zx4Var);
    }

    @Override
    public final void y(hh9 hh9Var) {
        boolean z;
        dy4 dy4Var = this.c;
        ArrayList arrayList = dy4Var.k0;
        if (hh9Var.f == 2) {
            zx4 zx4Var = (zx4) hh9Var.a;
            Object obj = zx4Var.T;
            if (obj instanceof wu6) {
                wu6 wu6Var = (wu6) obj;
                if (arrayList.isEmpty() && !dy4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                zx4Var.f(arrayList.indexOf(wu6Var), z, false);
                return;
            }
            zx4Var.f(-1, false, false);
        }
    }
}

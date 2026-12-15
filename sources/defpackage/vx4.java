package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class vx4 extends mf9 {
    public final by4 c;

    public vx4(by4 by4Var) {
        this.c = by4Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        if (fh9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        uu6 uu6Var;
        int i2 = i - 2;
        by4 by4Var = this.c;
        ArrayList arrayList = by4Var.c0;
        if (by4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (by4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return ii6.e0(((gib) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = by4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (uu6Var = (uu6) by4Var.g0.get(i2)) != null) {
            long j = uu6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return ii6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(eg9 eg9Var, float f, int[] iArr) {
        int i;
        int e = e();
        by4 by4Var = this.c;
        js0 js0Var = by4Var.e;
        float f2 = js0Var.J;
        int width = (int) (((int) (((eg9Var.getWidth() - eg9Var.getPaddingLeft()) - eg9Var.getPaddingRight()) / f2)) * by4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float X1 = (bm.X1(f, 0, Math.max(0, i - ((bm.q.y - eg9Var.getPaddingTop()) - eg9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(X1);
        iArr[0] = Math.max(0, js0Var.J * round) + 2;
        iArr[1] = eg9Var.getPaddingTop() + ((int) ((X1 - round) * width));
    }

    @Override
    public final float H(eg9 eg9Var) {
        by4 by4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, eg9Var.computeVerticalScrollOffset() - by4Var.getPadding()) - eg9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((eg9Var.getWidth() - eg9Var.getPaddingLeft()) - eg9Var.getPaddingRight()) / f)) * by4Var.P))) - (bm.q.y - eg9Var.getPaddingTop()));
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
        by4 by4Var = this.c;
        List list = by4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (by4Var.d0) {
            return size + 1;
        }
        if (by4Var.e0) {
            return by4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        by4 by4Var = this.c;
        ArrayList arrayList = by4Var.k0;
        ArrayList arrayList2 = by4Var.c0;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            yx4 yx4Var = (yx4) view;
            if (i == 0) {
                i3 = by4Var.getPadding();
            }
            yx4Var.a = i3;
        } else if (i2 == 2) {
            xx4 xx4Var = (xx4) view;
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
            xx4Var.V = z;
            xx4Var.W = z2;
            xx4Var.N = new tx4(this, xx4Var, (byte) 0);
            xx4Var.O = new tx4(this, xx4Var, (byte) 1);
            int i4 = i - 2;
            if (by4Var.d0) {
                if (i4 == 0) {
                    xx4Var.f(-1, false, false);
                    xx4Var.e(arrayList2.size(), (gib) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (by4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    xx4Var.f(-1, false, false);
                    xx4Var.e(0, (gib) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = by4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                uu6 uu6Var = (uu6) by4Var.g0.get(i4);
                if (arrayList.isEmpty() && !by4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(uu6Var);
                if (xx4Var.T != uu6Var) {
                    z4 = false;
                }
                xx4Var.f(indexOf, z3, z4);
                xx4Var.T = uu6Var;
                if (uu6Var != null && uu6Var.b && !uu6Var.d()) {
                    str = bm.h0(uu6Var.E, false, false);
                } else {
                    str = null;
                }
                xx4Var.g(str);
                xx4Var.G = null;
                if (uu6Var == null) {
                    xx4Var.P = null;
                } else if (uu6Var.b) {
                    xx4Var.P = ii6.M0(2131753918, null) + ", " + ii6.z(uu6Var.E);
                } else {
                    xx4Var.P = ii6.M0(2131753933, null);
                }
                xx4Var.b(uu6Var);
                xx4Var.invalidate();
                if (by4Var.N) {
                    xx4Var.J.setOnClickListener(new ux4(this, uu6Var, xx4Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View xx4Var;
        float f;
        float f2;
        by4 by4Var = this.c;
        if (i == 0) {
            xx4Var = new yx4(by4Var, by4Var.getContext());
        } else if (i == 1) {
            Context context = by4Var.getContext();
            boolean z = by4Var.M;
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
            textView.setText(by4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, j3f.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            by4Var.l0 = b6Var;
            xx4Var = b6Var;
        } else {
            xx4Var = new xx4(by4Var.getContext(), by4Var.b, by4Var.P, by4Var.N);
        }
        return new fh9(xx4Var);
    }

    @Override
    public final void y(fh9 fh9Var) {
        boolean z;
        by4 by4Var = this.c;
        ArrayList arrayList = by4Var.k0;
        if (fh9Var.f == 2) {
            xx4 xx4Var = (xx4) fh9Var.a;
            Object obj = xx4Var.T;
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                if (arrayList.isEmpty() && !by4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                xx4Var.f(arrayList.indexOf(uu6Var), z, false);
                return;
            }
            xx4Var.f(-1, false, false);
        }
    }
}

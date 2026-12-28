package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class wy4 extends se9 {
    public final cz4 c;

    public wy4(cz4 cz4Var) {
        this.c = cz4Var;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        uu6 uu6Var;
        int i2 = i - 2;
        cz4 cz4Var = this.c;
        ArrayList arrayList = cz4Var.f0;
        if (cz4Var.g0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (cz4Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return ki6.e0(((kgb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = cz4Var.j0;
        if (list != null && i2 >= 0 && i2 < list.size() && (uu6Var = (uu6) cz4Var.j0.get(i2)) != null) {
            long j = uu6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return ki6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        int i;
        int e = e();
        cz4 cz4Var = this.c;
        r32 r32Var = cz4Var.e;
        float f2 = r32Var.J;
        int width = (int) (((int) (((kf9Var.getWidth() - kf9Var.getPaddingLeft()) - kf9Var.getPaddingRight()) / f2)) * cz4Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (nm.Y1(f, 0, Math.max(0, i - ((nm.q.y - kf9Var.getPaddingTop()) - kf9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, r32Var.J * round) + 2;
        iArr[1] = kf9Var.getPaddingTop() + ((int) ((Y1 - round) * width));
    }

    @Override
    public final float H(kf9 kf9Var) {
        cz4 cz4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, kf9Var.computeVerticalScrollOffset() - cz4Var.getPadding()) - kf9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((kf9Var.getWidth() - kf9Var.getPaddingLeft()) - kf9Var.getPaddingRight()) / f)) * cz4Var.S))) - (nm.q.y - kf9Var.getPaddingTop()));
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
        cz4 cz4Var = this.c;
        List list = cz4Var.j0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (cz4Var.g0) {
            return size + 1;
        }
        if (cz4Var.h0) {
            return cz4Var.f0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        cz4 cz4Var = this.c;
        ArrayList arrayList = cz4Var.n0;
        ArrayList arrayList2 = cz4Var.f0;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            zy4 zy4Var = (zy4) view;
            if (i == 0) {
                i3 = cz4Var.getPadding();
            }
            zy4Var.a = i3;
        } else if (i2 == 2) {
            yy4 yy4Var = (yy4) view;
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
            yy4Var.b0 = z;
            yy4Var.c0 = z2;
            yy4Var.Q = new vy4(this, yy4Var, (byte) 0);
            yy4Var.R = new vy4(this, yy4Var, (byte) 1);
            int i4 = i - 2;
            if (cz4Var.g0) {
                if (i4 == 0) {
                    yy4Var.f(-1, false, false);
                    yy4Var.e(arrayList2.size(), (kgb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (cz4Var.h0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    yy4Var.f(-1, false, false);
                    yy4Var.e(0, (kgb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = cz4Var.j0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                uu6 uu6Var = (uu6) cz4Var.j0.get(i4);
                if (arrayList.isEmpty() && !cz4Var.U) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(uu6Var);
                if (yy4Var.W != uu6Var) {
                    z4 = false;
                }
                yy4Var.f(indexOf, z3, z4);
                yy4Var.W = uu6Var;
                if (uu6Var != null && uu6Var.b && !uu6Var.d()) {
                    str = nm.h0(uu6Var.E, false, false);
                } else {
                    str = null;
                }
                yy4Var.g(str);
                yy4Var.J = null;
                if (uu6Var == null) {
                    yy4Var.S = null;
                } else if (uu6Var.b) {
                    yy4Var.S = ki6.M0(2131753886, null) + ", " + ki6.z(uu6Var.E);
                } else {
                    yy4Var.S = ki6.M0(2131753901, null);
                }
                yy4Var.b(uu6Var);
                yy4Var.invalidate();
                if (cz4Var.Q) {
                    yy4Var.M.setOnClickListener(new b0(this, uu6Var, yy4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View yy4Var;
        float f;
        float f2;
        cz4 cz4Var = this.c;
        if (i == 0) {
            yy4Var = new zy4(cz4Var, cz4Var.getContext());
        } else if (i == 1) {
            Context context = cz4Var.getContext();
            boolean z = cz4Var.P;
            a6 a6Var = new a6(context, (byte) 17);
            if (z) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            a6Var.setPadding(nm.M(f), nm.M(16.0f), nm.M(8.0f), nm.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(nm.o());
            textView.setText(cz4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            a6Var.addView(textView, nqh.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            cz4Var.o0 = a6Var;
            yy4Var = a6Var;
        } else {
            yy4Var = new yy4(cz4Var.getContext(), cz4Var.b, cz4Var.S, cz4Var.Q);
        }
        return new kg9(yy4Var);
    }

    @Override
    public final void y(kg9 kg9Var) {
        boolean z;
        cz4 cz4Var = this.c;
        ArrayList arrayList = cz4Var.n0;
        if (kg9Var.f == 2) {
            yy4 yy4Var = (yy4) kg9Var.a;
            Object obj = yy4Var.W;
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                if (arrayList.isEmpty() && !cz4Var.U) {
                    z = false;
                } else {
                    z = true;
                }
                yy4Var.f(arrayList.indexOf(uu6Var), z, false);
                return;
            }
            yy4Var.f(-1, false, false);
        }
    }
}

package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class xy4 extends kg9 {
    public final dz4 c;

    public xy4(dz4 dz4Var) {
        this.c = dz4Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        if (ci9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        bw6 bw6Var;
        int i2 = i - 2;
        dz4 dz4Var = this.c;
        ArrayList arrayList = dz4Var.f0;
        if (dz4Var.g0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (dz4Var.h0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return fj6.e0(((fib) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = dz4Var.j0;
        if (list != null && i2 >= 0 && i2 < list.size() && (bw6Var = (bw6) dz4Var.j0.get(i2)) != null) {
            long j = bw6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return fj6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        int i;
        int e = e();
        dz4 dz4Var = this.c;
        s32 s32Var = dz4Var.e;
        float f2 = s32Var.J;
        int width = (int) (((int) (((ch9Var.getWidth() - ch9Var.getPaddingLeft()) - ch9Var.getPaddingRight()) / f2)) * dz4Var.S);
        int ceil = (int) Math.ceil(e / f2);
        float Y1 = (nm.Y1(f, 0, Math.max(0, i - ((nm.q.y - ch9Var.getPaddingTop()) - ch9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(Y1);
        iArr[0] = Math.max(0, s32Var.J * round) + 2;
        iArr[1] = ch9Var.getPaddingTop() + ((int) ((Y1 - round) * width));
    }

    @Override
    public final float H(ch9 ch9Var) {
        dz4 dz4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, ch9Var.computeVerticalScrollOffset() - dz4Var.getPadding()) - ch9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((ch9Var.getWidth() - ch9Var.getPaddingLeft()) - ch9Var.getPaddingRight()) / f)) * dz4Var.S))) - (nm.q.y - ch9Var.getPaddingTop()));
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
        dz4 dz4Var = this.c;
        List list = dz4Var.j0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (dz4Var.g0) {
            return size + 1;
        }
        if (dz4Var.h0) {
            return dz4Var.f0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        dz4 dz4Var = this.c;
        ArrayList arrayList = dz4Var.n0;
        ArrayList arrayList2 = dz4Var.f0;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            az4 az4Var = (az4) view;
            if (i == 0) {
                i3 = dz4Var.getPadding();
            }
            az4Var.a = i3;
        } else if (i2 == 2) {
            zy4 zy4Var = (zy4) view;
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
            zy4Var.b0 = z;
            zy4Var.c0 = z2;
            zy4Var.Q = new wy4(this, zy4Var, (byte) 0);
            zy4Var.R = new wy4(this, zy4Var, (byte) 1);
            int i4 = i - 2;
            if (dz4Var.g0) {
                if (i4 == 0) {
                    zy4Var.f(-1, false, false);
                    zy4Var.e(arrayList2.size(), (fib) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (dz4Var.h0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    zy4Var.f(-1, false, false);
                    zy4Var.e(0, (fib) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = dz4Var.j0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                bw6 bw6Var = (bw6) dz4Var.j0.get(i4);
                if (arrayList.isEmpty() && !dz4Var.U) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(bw6Var);
                if (zy4Var.W != bw6Var) {
                    z4 = false;
                }
                zy4Var.f(indexOf, z3, z4);
                zy4Var.W = bw6Var;
                if (bw6Var != null && bw6Var.b && !bw6Var.d()) {
                    str = nm.h0(bw6Var.E, false, false);
                } else {
                    str = null;
                }
                zy4Var.g(str);
                zy4Var.J = null;
                if (bw6Var == null) {
                    zy4Var.S = null;
                } else if (bw6Var.b) {
                    zy4Var.S = fj6.M0(2131753886, null) + ", " + fj6.z(bw6Var.E);
                } else {
                    zy4Var.S = fj6.M0(2131753901, null);
                }
                zy4Var.b(bw6Var);
                zy4Var.invalidate();
                if (dz4Var.Q) {
                    zy4Var.M.setOnClickListener(new b0(this, bw6Var, zy4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View zy4Var;
        float f;
        float f2;
        dz4 dz4Var = this.c;
        if (i == 0) {
            zy4Var = new az4(dz4Var, dz4Var.getContext());
        } else if (i == 1) {
            Context context = dz4Var.getContext();
            boolean z = dz4Var.P;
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
            textView.setText(dz4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            a6Var.addView(textView, euh.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            dz4Var.o0 = a6Var;
            zy4Var = a6Var;
        } else {
            zy4Var = new zy4(dz4Var.getContext(), dz4Var.b, dz4Var.S, dz4Var.Q);
        }
        return new ci9(zy4Var);
    }

    @Override
    public final void y(ci9 ci9Var) {
        boolean z;
        dz4 dz4Var = this.c;
        ArrayList arrayList = dz4Var.n0;
        if (ci9Var.f == 2) {
            zy4 zy4Var = (zy4) ci9Var.a;
            Object obj = zy4Var.W;
            if (obj instanceof bw6) {
                bw6 bw6Var = (bw6) obj;
                if (arrayList.isEmpty() && !dz4Var.U) {
                    z = false;
                } else {
                    z = true;
                }
                zy4Var.f(arrayList.indexOf(bw6Var), z, false);
                return;
            }
            zy4Var.f(-1, false, false);
        }
    }
}

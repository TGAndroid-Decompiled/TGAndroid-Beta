package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
public final class ww4 extends bd9 {
    public final cx4 c;

    public ww4(cx4 cx4Var) {
        this.c = cx4Var;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (ue9Var.f == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final String F(int i) {
        ws6 ws6Var;
        int i2 = i - 2;
        cx4 cx4Var = this.c;
        ArrayList arrayList = cx4Var.c0;
        if (cx4Var.d0) {
            if (i2 != 0) {
                i2 = i - 3;
            } else {
                return null;
            }
        } else if (cx4Var.e0) {
            if (i2 >= 0 && i2 < arrayList.size()) {
                return ag6.e0(((lfb) arrayList.get(i2)).d / 1000, true);
            }
            i2 -= arrayList.size();
        }
        List list = cx4Var.g0;
        if (list != null && i2 >= 0 && i2 < list.size() && (ws6Var = (ws6) cx4Var.g0.get(i2)) != null) {
            long j = ws6Var.D;
            if (Build.VERSION.SDK_INT <= 28) {
                j /= 1000;
            }
            return ag6.e0(j, true);
        }
        return null;
    }

    @Override
    public final void G(td9 td9Var, float f, int[] iArr) {
        int i;
        int e = e();
        cx4 cx4Var = this.c;
        yr0 yr0Var = cx4Var.e;
        float f2 = yr0Var.J;
        int width = (int) (((int) (((td9Var.getWidth() - td9Var.getPaddingLeft()) - td9Var.getPaddingRight()) / f2)) * cx4Var.P);
        int ceil = (int) Math.ceil(e / f2);
        float W1 = (pl.W1(f, 0, Math.max(0, i - ((pl.q.y - td9Var.getPaddingTop()) - td9Var.getPaddingBottom()))) / (ceil * width)) * ceil;
        int round = Math.round(W1);
        iArr[0] = Math.max(0, yr0Var.J * round) + 2;
        iArr[1] = td9Var.getPaddingTop() + ((int) ((W1 - round) * width));
    }

    @Override
    public final float H(td9 td9Var) {
        cx4 cx4Var;
        int e = e();
        float f = this.c.e.J;
        return (Math.max(0, td9Var.computeVerticalScrollOffset() - cx4Var.getPadding()) - td9Var.getPaddingTop()) / ((((int) Math.ceil(e / f)) * ((int) (((int) (((td9Var.getWidth() - td9Var.getPaddingLeft()) - td9Var.getPaddingRight()) / f)) * cx4Var.P))) - (pl.q.y - td9Var.getPaddingTop()));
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
        cx4 cx4Var = this.c;
        List list = cx4Var.g0;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        if (cx4Var.d0) {
            return size + 1;
        }
        if (cx4Var.e0) {
            return cx4Var.c0.size() + size;
        }
        return size;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        cx4 cx4Var = this.c;
        ArrayList arrayList = cx4Var.k0;
        ArrayList arrayList2 = cx4Var.c0;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        int i3 = -1;
        if (i2 == 0) {
            zw4 zw4Var = (zw4) view;
            if (i == 0) {
                i3 = cx4Var.getPadding();
            }
            zw4Var.a = i3;
        } else if (i2 == 2) {
            yw4 yw4Var = (yw4) view;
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
            yw4Var.V = z;
            yw4Var.W = z2;
            yw4Var.N = new vw4(this, yw4Var, (byte) 0);
            yw4Var.O = new vw4(this, yw4Var, (byte) 1);
            int i4 = i - 2;
            if (cx4Var.d0) {
                if (i4 == 0) {
                    yw4Var.f(-1, false, false);
                    yw4Var.e(arrayList2.size(), (lfb) arrayList2.get(0));
                    return;
                }
                i4 = i - 3;
            } else if (cx4Var.e0) {
                if (i4 >= 0 && i4 < arrayList2.size()) {
                    yw4Var.f(-1, false, false);
                    yw4Var.e(0, (lfb) arrayList2.get(i4));
                    return;
                }
                i4 -= arrayList2.size();
            }
            List list = cx4Var.g0;
            if (list != null && i4 >= 0 && i4 < list.size()) {
                ws6 ws6Var = (ws6) cx4Var.g0.get(i4);
                if (arrayList.isEmpty() && !cx4Var.R) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                int indexOf = arrayList.indexOf(ws6Var);
                if (yw4Var.T != ws6Var) {
                    z4 = false;
                }
                yw4Var.f(indexOf, z3, z4);
                yw4Var.T = ws6Var;
                if (ws6Var != null && ws6Var.b && !ws6Var.d()) {
                    str = pl.h0(ws6Var.E, false, false);
                } else {
                    str = null;
                }
                yw4Var.g(str);
                yw4Var.G = null;
                if (ws6Var == null) {
                    yw4Var.P = null;
                } else if (ws6Var.b) {
                    yw4Var.P = ag6.M0(2131753918, null) + ", " + ag6.z(ws6Var.E);
                } else {
                    yw4Var.P = ag6.M0(2131753933, null);
                }
                yw4Var.b(ws6Var);
                yw4Var.invalidate();
                if (cx4Var.N) {
                    yw4Var.J.setOnClickListener(new c0(this, ws6Var, yw4Var, (byte) 29));
                }
            }
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View yw4Var;
        float f;
        float f2;
        cx4 cx4Var = this.c;
        if (i == 0) {
            yw4Var = new zw4(cx4Var, cx4Var.getContext());
        } else if (i == 1) {
            Context context = cx4Var.getContext();
            boolean z = cx4Var.M;
            b6 b6Var = new b6(context, (byte) 15);
            if (z) {
                f = 14.0f;
            } else {
                f = 16.0f;
            }
            b6Var.setPadding(pl.M(f), pl.M(16.0f), pl.M(8.0f), pl.M(10.0f));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 16.0f);
            textView.setTextColor(-1);
            textView.setTypeface(pl.o());
            textView.setText(cx4Var.getTitle());
            if (z) {
                f2 = 32.0f;
            } else {
                f2 = 0.0f;
            }
            b6Var.addView(textView, j0f.d(-1, -1.0f, 119, 0.0f, 0.0f, f2, 0.0f));
            cx4Var.l0 = b6Var;
            yw4Var = b6Var;
        } else {
            yw4Var = new yw4(cx4Var.getContext(), cx4Var.b, cx4Var.P, cx4Var.N);
        }
        return new ue9(yw4Var);
    }

    @Override
    public final void y(ue9 ue9Var) {
        boolean z;
        cx4 cx4Var = this.c;
        ArrayList arrayList = cx4Var.k0;
        if (ue9Var.f == 2) {
            yw4 yw4Var = (yw4) ue9Var.a;
            Object obj = yw4Var.T;
            if (obj instanceof ws6) {
                ws6 ws6Var = (ws6) obj;
                if (arrayList.isEmpty() && !cx4Var.R) {
                    z = false;
                } else {
                    z = true;
                }
                yw4Var.f(arrayList.indexOf(ws6Var), z, false);
                return;
            }
            yw4Var.f(-1, false, false);
        }
    }
}

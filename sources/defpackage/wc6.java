package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class wc6 extends e {
    public fje H;
    public bm5 I;
    public rc6 J;
    public fje K;
    public FrameLayout L;
    public nke M;
    public m8a N;
    public rc6 O;
    public fje P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final int[] T;
    public final ArrayList U;
    public final int[] V;
    public vc6 W;
    public ze X;
    public boolean Y;
    public int Z;
    public final boolean a;
    public final long b;
    public xwa c;
    public xwa d;
    public o2c e;
    public tc6 f;
    public fje h;
    public tie n;
    public uc6 r;
    public TextView s;
    public fje w;
    public TextView x;
    public bm5 y;

    public wc6(int i, long j) {
        super(null);
        this.Q = -3;
        this.S = new ArrayList();
        this.T = new int[]{3600, 86400, 604800};
        this.U = new ArrayList();
        this.V = new int[]{1, 10, 100};
        this.a = i;
        this.b = j;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.zi));
        hashSet.add(Integer.valueOf(yle.xi));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.F6));
    }

    @Override
    public final android.view.View createView(android.content.Context r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc6.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void finishFragment() {
        this.N.getLayoutParams().height = this.N.getHeight();
        super.finishFragment();
    }

    @Override
    public final m8a getScrollViewForSimpleGlass() {
        return this.N;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void i0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(fj6.s(j, false));
        int currentTime = i - getConnectionsManager().getCurrentTime();
        ArrayList arrayList = this.S;
        arrayList.clear();
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        while (true) {
            iArr = this.T;
            if (i2 >= iArr.length) {
                break;
            }
            if (!z && currentTime < iArr[i2]) {
                arrayList.add(Integer.valueOf(currentTime));
                i3 = i2;
                z = true;
            }
            i2 = zt6.g(iArr[i2], i2, 1, arrayList);
        }
        if (!z) {
            arrayList.add(Integer.valueOf(currentTime));
            i3 = iArr.length;
        }
        int size = arrayList.size();
        int i4 = size + 1;
        String[] strArr = new String[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 == size) {
                strArr[i5] = fj6.M0(2131747738, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = fj6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = fj6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = fj6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = fj6.M0(2131748137, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = fj6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = fj6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i) {
        int[] iArr;
        int i2;
        ArrayList arrayList = this.U;
        arrayList.clear();
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        while (true) {
            iArr = this.V;
            if (i3 >= iArr.length) {
                break;
            }
            if (!z && i <= (i2 = iArr[i3])) {
                if (i != i2) {
                    arrayList.add(Integer.valueOf(i));
                }
                i4 = i3;
                z = true;
            }
            i3 = zt6.g(iArr[i3], i3, 1, arrayList);
        }
        if (!z) {
            arrayList.add(Integer.valueOf(i));
            i4 = iArr.length;
        }
        int size = arrayList.size();
        int i5 = size + 1;
        String[] strArr = new String[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 == size) {
                strArr[i6] = fj6.M0(2131747738, null);
            } else {
                strArr[i6] = ((Integer) arrayList.get(i6)).toString();
            }
        }
        this.c.b(i4, null, strArr);
    }

    public final void k0() {
        ArrayList arrayList = this.U;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.V;
            if (i < iArr.length) {
                i = zt6.g(iArr[i], i, 1, arrayList);
            } else {
                this.c.b(3, null, "1", "10", "100", fj6.M0(2131747738, null));
                return;
            }
        }
    }

    public final void l0(o2c o2cVar) {
        int i;
        this.e = o2cVar;
        if (this.fragmentView != null && o2cVar != null) {
            int i2 = o2cVar.expire_date;
            if (i2 > 0) {
                i0(i2);
                this.Z = ((Integer) this.S.get(this.d.getSelectedIndex())).intValue();
            } else {
                this.Z = 0;
            }
            int i3 = o2cVar.usage_limit;
            if (i3 > 0) {
                j0(i3);
                this.J.setText(Integer.toString(o2cVar.usage_limit));
            }
            tc6 tc6Var = this.f;
            if (tc6Var != null) {
                ane.h(yle.X5, null, tc6Var);
                this.f.setChecked(o2cVar.request_needed);
            }
            boolean z = true;
            m0(!o2cVar.request_needed);
            if (!TextUtils.isEmpty(o2cVar.title)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(o2cVar.title);
                oz3.l(spannableStringBuilder, this.O.getPaint().getFontMetricsInt(), false);
                this.O.setText(spannableStringBuilder);
            }
            tie tieVar = this.n;
            if (tieVar != null) {
                if (o2cVar.subscription_pricing == null) {
                    z = false;
                }
                tieVar.setChecked(z);
            }
            if (o2cVar.subscription_pricing != null) {
                tc6 tc6Var2 = this.f;
                if (tc6Var2 != null) {
                    tc6Var2.setChecked(false);
                    this.f.setCheckBoxIcon(2131232544);
                }
                fje fjeVar = this.h;
                if (fjeVar != null) {
                    fjeVar.setText(fj6.M0(2131754154, null));
                }
            }
            uc6 uc6Var = this.r;
            if (uc6Var != null) {
                if (o2cVar.subscription_pricing != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                uc6Var.setVisibility(i);
                this.r.setText(Long.toString(o2cVar.subscription_pricing.amount));
                this.r.d.setClickable(false);
                this.r.d.setFocusable(false);
                this.r.d.setFocusableInTouchMode(false);
                this.r.d.setLongClickable(false);
            }
        }
    }

    public final void m0(boolean z) {
        int i;
        int i2;
        int i3;
        bm5 bm5Var = this.I;
        int i4 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        bm5Var.setVisibility(i);
        xwa xwaVar = this.c;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        xwaVar.setVisibility(i2);
        rc6 rc6Var = this.J;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        rc6Var.setVisibility(i3);
        fje fjeVar = this.K;
        if (z) {
            i4 = 0;
        }
        fjeVar.setVisibility(i4);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

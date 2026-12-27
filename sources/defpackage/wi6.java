package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class wi6 extends e {
    public xod H;
    public or5 I;
    public ri6 J;
    public xod K;
    public FrameLayout L;
    public fqd M;
    public lga N;
    public ri6 O;
    public xod P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final int[] T;
    public final ArrayList U;
    public final int[] V;
    public vi6 W;
    public df X;
    public boolean Y;
    public int Z;
    public final boolean a;
    public final long b;
    public e6b c;
    public e6b d;
    public TLRPC.TL_chatInviteExported e;
    public ti6 f;
    public xod h;
    public lod n;
    public ui6 r;
    public TextView s;
    public xod w;
    public TextView x;
    public or5 y;

    public wi6(int i, long j) {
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
        hashSet.add(Integer.valueOf(ord.zi));
        hashSet.add(Integer.valueOf(ord.xi));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.F6));
    }

    @Override
    public final android.view.View createView(android.content.Context r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi6.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void finishFragment() {
        this.N.getLayoutParams().height = this.N.getHeight();
        super.finishFragment();
    }

    @Override
    public final lga getScrollViewForSimpleGlass() {
        return this.N;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void i0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(qo6.s(j, false));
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
            i2 = qz6.f(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = qo6.M0(2131747771, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = qo6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = qo6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = qo6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = qo6.M0(2131748170, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = qo6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = qo6.D0().B0().format(1000 * j);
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
            i3 = qz6.f(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = qo6.M0(2131747771, null);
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
                i = qz6.f(iArr[i], i, 1, arrayList);
            } else {
                this.c.b(3, null, "1", "10", "100", qo6.M0(2131747771, null));
                return;
            }
        }
    }

    public final void l0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        this.e = tL_chatInviteExported;
        if (this.fragmentView != null && tL_chatInviteExported != null) {
            int i2 = tL_chatInviteExported.expire_date;
            if (i2 > 0) {
                i0(i2);
                this.Z = ((Integer) this.S.get(this.d.getSelectedIndex())).intValue();
            } else {
                this.Z = 0;
            }
            int i3 = tL_chatInviteExported.usage_limit;
            if (i3 > 0) {
                j0(i3);
                this.J.setText(Integer.toString(tL_chatInviteExported.usage_limit));
            }
            ti6 ti6Var = this.f;
            if (ti6Var != null) {
                qsd.h(ord.X5, null, ti6Var);
                this.f.setChecked(tL_chatInviteExported.request_needed);
            }
            boolean z = true;
            m0(!tL_chatInviteExported.request_needed);
            if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
                p24.l(spannableStringBuilder, this.O.getPaint().getFontMetricsInt(), false);
                this.O.setText(spannableStringBuilder);
            }
            lod lodVar = this.n;
            if (lodVar != null) {
                if (tL_chatInviteExported.subscription_pricing == null) {
                    z = false;
                }
                lodVar.setChecked(z);
            }
            if (tL_chatInviteExported.subscription_pricing != null) {
                ti6 ti6Var2 = this.f;
                if (ti6Var2 != null) {
                    ti6Var2.setChecked(false);
                    this.f.setCheckBoxIcon(2131232544);
                }
                xod xodVar = this.h;
                if (xodVar != null) {
                    xodVar.setText(qo6.M0(2131754154, null));
                }
            }
            ui6 ui6Var = this.r;
            if (ui6Var != null) {
                if (tL_chatInviteExported.subscription_pricing != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                ui6Var.setVisibility(i);
                this.r.setText(Long.toString(tL_chatInviteExported.subscription_pricing.amount));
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
        or5 or5Var = this.I;
        int i4 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        or5Var.setVisibility(i);
        e6b e6bVar = this.c;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        e6bVar.setVisibility(i2);
        ri6 ri6Var = this.J;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        ri6Var.setVisibility(i3);
        xod xodVar = this.K;
        if (z) {
            i4 = 0;
        }
        xodVar.setVisibility(i4);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

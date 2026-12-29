package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
public final class z5a extends FrameLayout implements ax7 {
    public int H;
    public int I;
    public final Activity J;
    public final e K;
    public boolean L;
    public ul4 M;
    public final ol4 N;
    public String O;
    public String P;
    public s5a Q;
    public final hg9 R;
    public boolean S;
    public boolean T;
    public final scb a;
    public final le8 b;
    public final vc c;
    public final int d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public z5a(int i, e eVar) {
        super(eVar.getParentActivity());
        vc vcVar = new vc(this, (byte) 16);
        this.c = vcVar;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.N = new ol4(0, 0L);
        this.K = eVar;
        this.J = eVar.getParentActivity();
        this.d = i;
        le8 le8Var = new le8((byte) 2, getContext(), this);
        this.b = le8Var;
        new n16(new t30(this, (byte) 6)).h(le8Var);
        addView(le8Var);
        eVar.getParentActivity();
        le8Var.setLayoutManager(new lt((byte) 15));
        le8Var.setAdapter(vcVar);
        le8Var.setOnScrollListener(new xd7(this, (byte) 20));
        re3 re3Var = new re3();
        re3Var.C = false;
        re3Var.m = false;
        le8Var.setItemAnimator(re3Var);
        le8Var.setOnItemClickListener(new u5a(this, i, (byte) 0));
        le8Var.setOnItemLongClickListener(new o79(this, (byte) 29));
        this.R = new hg9(le8Var, true);
        lp4 lp4Var = new lp4(getContext(), null);
        addView(lp4Var);
        lp4Var.setUseHeaderOffset(true);
        lp4Var.setViewType(3);
        lp4Var.setVisibility(8);
        scb scbVar = new scb(getContext(), lp4Var, 1, null);
        this.a = scbVar;
        addView(scbVar);
        le8Var.setEmptyView(scbVar);
        pg4.I(i).A(arrayList);
    }

    public final void a() {
        le8 le8Var;
        dc7 message;
        boolean z;
        boolean z2;
        int i = this.d;
        if (!t9f.h(i).p() && (le8Var = this.b) != null) {
            for (int i2 = 0; i2 < le8Var.getChildCount(); i2++) {
                try {
                    View childAt = le8Var.getChildAt(i2);
                    if ((childAt instanceof w5a) && (message = ((w5a) childAt).a.getMessage()) != null) {
                        int l = pg4.I(i).l(message.W0());
                        if (l != 0) {
                            if (l == 2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c(false, z2);
                        } else {
                            int n = pg4.I(i).n(message.W0());
                            if (n != 0) {
                                if (n == 2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c(true, z);
                            } else {
                                continue;
                            }
                        }
                        return;
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.T = z;
        setPadding(0, i, 0, i2);
        le8 le8Var = this.b;
        if (z) {
            le8Var.y1(0, i, 0, i2);
        } else {
            le8Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) le8Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.T = false;
    }

    public final void c(boolean z, boolean z2) {
        double d;
        int i;
        int i2;
        if (this.K != null && this.b.K) {
            long currentTimeMillis = System.currentTimeMillis();
            if (z2 || currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= mk7.w1(this.d).r4.B2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!t9f.h(this.d).p() && !mk7.w1(this.d).R3()) {
                    int i3 = this.d;
                    if (z) {
                        d = mk7.w1(i3).r4.H3.i;
                    } else {
                        d = mk7.w1(i3).r4.I3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new s6f(nm.o()), 0, spannableString.length(), 33);
                    if (!this.K.hasStoryViewer()) {
                        v41 b0 = v41.b0(this.K);
                        if (z) {
                            i = 2131743217;
                        } else {
                            i = 2131751271;
                        }
                        String M0 = fj6.M0(i, null);
                        if (z) {
                            i2 = 2131743216;
                        } else {
                            i2 = 2131751270;
                        }
                        o41 I = b0.I(2131624222, M0, nm.L2(nm.S2(fj6.M0(i2, null), -1, 2, new t5a(this, (byte) 1), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        vc vcVar = this.c;
        vcVar.m(0, ((z5a) vcVar.d).r);
        if (!TextUtils.isEmpty(this.O)) {
            int i = this.d;
            if (!bu3.q(i).K.isEmpty() || !bu3.q(i).L.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                pg4.I(this.d).A(arrayList);
                pg4.I(this.d).S(arrayList2);
                String lowerCase = this.O.toLowerCase();
                boolean equals = lowerCase.equals(this.P);
                this.P = lowerCase;
                Utilities.g.a(this.Q);
                js3 js3Var = Utilities.g;
                s5a s5aVar = new s5a(this, arrayList, lowerCase, arrayList2);
                this.Q = s5aVar;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                js3Var.c(s5aVar, j);
                this.n.clear();
                this.h.clear();
                if (!equals) {
                    this.a.e(true, true);
                    e(this.h, this.n, z);
                    return;
                }
                return;
            }
        }
        if (this.r == 0) {
            this.R.b(0);
        }
        if (this.S) {
            this.h.clear();
            this.n.clear();
        }
        pg4.I(this.d).A(this.h);
        pg4.I(this.d).S(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((dc7) this.e.get(i2)).a6(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((dc7) this.f.get(i3)).a6(null, true);
        }
        this.P = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(fj6.M0(2131745337, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.k5) {
            if (getVisibility() == 0) {
                bu3.q(this.d).M.clear();
            }
            d(true);
        } else if (i == ex7.z3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        ci9 W;
        vc vcVar = this.c;
        if (z) {
            int i = this.s;
            int i2 = this.w;
            int i3 = this.x;
            int i4 = this.y;
            int i5 = this.H;
            int i6 = this.I;
            int i7 = this.r;
            ArrayList arrayList3 = new ArrayList(this.e);
            ArrayList arrayList4 = new ArrayList(this.f);
            f(arrayList, arrayList2);
            p88.a(new v5a(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(vcVar);
            int i8 = 0;
            while (true) {
                le8 le8Var = this.b;
                if (i8 < le8Var.getChildCount()) {
                    View childAt = le8Var.getChildAt(i8);
                    int U = RecyclerView.U(childAt);
                    if (U >= 0 && (W = le8Var.W(childAt)) != null && !W.r()) {
                        if (childAt instanceof kd5) {
                            vcVar.t(W, U);
                        } else if (childAt instanceof w5a) {
                            cpa cpaVar = ((w5a) childAt).a;
                            cpaVar.f(true);
                            int j1 = cpaVar.getMessage().j1();
                            long E0 = dc7.E0(cpaVar.getMessage().k);
                            ol4 ol4Var = this.N;
                            ol4Var.a = E0;
                            ol4Var.b = j1;
                            cpaVar.b(this.M.b(ol4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            vcVar.f();
        }
    }

    public final void f(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dc7 dc7Var = (dc7) obj;
            if (!dc7Var.u4() && !dc7.f5(dc7Var.k)) {
                arrayList3.add(dc7Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            dc7 dc7Var2 = (dc7) obj2;
            if (!dc7Var2.u4() && !dc7.f5(dc7Var2.k)) {
                arrayList4.add(dc7Var2);
            }
        }
        this.r = 0;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.L = false;
        if (!arrayList3.isEmpty()) {
            int i4 = this.r;
            int i5 = i4 + 1;
            this.r = i5;
            this.s = i4;
            this.w = i5;
            int size3 = arrayList3.size() + i5;
            this.r = size3;
            this.x = size3;
            while (true) {
                if (i >= arrayList3.size()) {
                    break;
                } else if (pg4.I(this.d).V(((dc7) arrayList3.get(i)).W0())) {
                    this.L = true;
                    break;
                } else {
                    i++;
                }
            }
        }
        if (!arrayList4.isEmpty()) {
            int i6 = this.r;
            int i7 = i6 + 1;
            this.r = i7;
            this.y = i6;
            this.H = i7;
            int size4 = arrayList4.size() + i7;
            this.r = size4;
            this.I = size4;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.d).b(this, ex7.k5);
        ex7.f(this.d).b(this, ex7.z3);
        if (getVisibility() == 0) {
            bu3.q(this.d).M.clear();
        }
        if (!this.S) {
            this.S = true;
            Utilities.g.b(new t5a(this, (byte) 0));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        ex7.f(i).n(this, ex7.k5);
        ex7.f(i).n(this, ex7.z3);
    }

    @Override
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(ul4 ul4Var) {
        this.M = ul4Var;
    }
}

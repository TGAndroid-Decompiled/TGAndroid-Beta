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
public final class yda extends FrameLayout implements a38 {
    public int H;
    public int I;
    public final Activity J;
    public final e K;
    public boolean L;
    public np4 M;
    public final gp4 N;
    public String O;
    public String P;
    public qda Q;
    public final tn9 R;
    public boolean S;
    public boolean T;
    public final hmb a;
    public final tda b;
    public final zc c;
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

    public yda(int i, e eVar) {
        super(eVar.getParentActivity());
        zc zcVar = new zc(this, (byte) 11);
        this.c = zcVar;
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
        this.N = new gp4(0, 0L);
        this.K = eVar;
        this.J = eVar.getParentActivity();
        this.d = i;
        tda tdaVar = new tda((byte) 0, getContext(), this);
        this.b = tdaVar;
        new e76(new i40(this, (byte) 6)).h(tdaVar);
        addView(tdaVar);
        eVar.getParentActivity();
        tdaVar.setLayoutManager(new yt((byte) 15));
        tdaVar.setAdapter(zcVar);
        tdaVar.setOnScrollListener(new bk7(this, (byte) 19));
        lh3 lh3Var = new lh3();
        lh3Var.C = false;
        lh3Var.m = false;
        tdaVar.setItemAnimator(lh3Var);
        tdaVar.setOnItemClickListener(new sda(this, i, (byte) 0));
        tdaVar.setOnItemLongClickListener(new ui9(this, (byte) 27));
        this.R = new tn9(tdaVar, true);
        it4 it4Var = new it4(getContext(), null);
        addView(it4Var);
        it4Var.setUseHeaderOffset(true);
        it4Var.setViewType(3);
        it4Var.setVisibility(8);
        hmb hmbVar = new hmb(getContext(), it4Var, 1, null);
        this.a = hmbVar;
        addView(hmbVar);
        tdaVar.setEmptyView(hmbVar);
        hk4.I(i).A(arrayList);
    }

    public final void a() {
        tda tdaVar;
        vh7 message;
        boolean z;
        boolean z2;
        int i = this.d;
        if (!mfe.h(i).p() && (tdaVar = this.b) != null) {
            for (int i2 = 0; i2 < tdaVar.getChildCount(); i2++) {
                try {
                    View childAt = tdaVar.getChildAt(i2);
                    if ((childAt instanceof vda) && (message = ((vda) childAt).a.getMessage()) != null) {
                        int l = hk4.I(i).l(message.W0());
                        if (l != 0) {
                            if (l == 2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c(false, z2);
                        } else {
                            int n = hk4.I(i).n(message.W0());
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
                    mk4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.T = z;
        setPadding(0, i, 0, i2);
        tda tdaVar = this.b;
        if (z) {
            tdaVar.y1(0, i, 0, i2);
        } else {
            tdaVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tdaVar.getLayoutParams();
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
            if (z2 || currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= kq7.w1(this.d).r4.A2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!mfe.h(this.d).p() && !kq7.w1(this.d).T3()) {
                    int i3 = this.d;
                    if (z) {
                        d = kq7.w1(i3).r4.G3.i;
                    } else {
                        d = kq7.w1(i3).r4.H3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new ice(an.o()), 0, spannableString.length(), 33);
                    if (!this.K.hasStoryViewer()) {
                        x51 b0 = x51.b0(this.K);
                        if (z) {
                            i = 2131743251;
                        } else {
                            i = 2131751271;
                        }
                        String M0 = qo6.M0(i, null);
                        if (z) {
                            i2 = 2131743250;
                        } else {
                            i2 = 2131751270;
                        }
                        q51 I = b0.I(2131624222, M0, an.L2(an.S2(qo6.M0(i2, null), -1, 2, new rda(this, (byte) 1), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        zc zcVar = this.c;
        zcVar.m(0, ((yda) zcVar.d).r);
        if (!TextUtils.isEmpty(this.O)) {
            int i = this.d;
            if (!cx3.q(i).K.isEmpty() || !cx3.q(i).L.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                hk4.I(this.d).A(arrayList);
                hk4.I(this.d).S(arrayList2);
                String lowerCase = this.O.toLowerCase();
                boolean equals = lowerCase.equals(this.P);
                this.P = lowerCase;
                Utilities.g.a(this.Q);
                jv3 jv3Var = Utilities.g;
                qda qdaVar = new qda(this, arrayList, lowerCase, arrayList2);
                this.Q = qdaVar;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                jv3Var.c(qdaVar, j);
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
        hk4.I(this.d).A(this.h);
        hk4.I(this.d).S(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((vh7) this.e.get(i2)).Y5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((vh7) this.f.get(i3)).Y5(null, true);
        }
        this.P = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(qo6.M0(2131745370, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.k5) {
            if (getVisibility() == 0) {
                cx3.q(this.d).M.clear();
            }
            d(true);
        } else if (i == e38.z3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        pp9 W;
        zc zcVar = this.c;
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
            re8.a(new uda(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(zcVar);
            int i8 = 0;
            while (true) {
                tda tdaVar = this.b;
                if (i8 < tdaVar.getChildCount()) {
                    View childAt = tdaVar.getChildAt(i8);
                    int U = RecyclerView.U(childAt);
                    if (U >= 0 && (W = tdaVar.W(childAt)) != null && !W.r()) {
                        if (childAt instanceof mh5) {
                            zcVar.t(W, U);
                        } else if (childAt instanceof vda) {
                            rxa rxaVar = ((vda) childAt).a;
                            rxaVar.f(true);
                            int i1 = rxaVar.getMessage().i1();
                            long E0 = vh7.E0(rxaVar.getMessage().k);
                            gp4 gp4Var = this.N;
                            gp4Var.a = E0;
                            gp4Var.b = i1;
                            rxaVar.b(this.M.b(gp4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            zcVar.f();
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
            vh7 vh7Var = (vh7) obj;
            if (!vh7Var.s4() && !vh7.d5(vh7Var.k)) {
                arrayList3.add(vh7Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            vh7 vh7Var2 = (vh7) obj2;
            if (!vh7Var2.s4() && !vh7.d5(vh7Var2.k)) {
                arrayList4.add(vh7Var2);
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
                } else if (hk4.I(this.d).V(((vh7) arrayList3.get(i)).W0())) {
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
        e38.f(this.d).b(this, e38.k5);
        e38.f(this.d).b(this, e38.z3);
        if (getVisibility() == 0) {
            cx3.q(this.d).M.clear();
        }
        if (!this.S) {
            this.S = true;
            Utilities.g.b(new rda(this, (byte) 0));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        e38.f(i).n(this, e38.k5);
        e38.f(i).n(this, e38.z3);
    }

    @Override
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(np4 np4Var) {
        this.M = np4Var;
    }
}

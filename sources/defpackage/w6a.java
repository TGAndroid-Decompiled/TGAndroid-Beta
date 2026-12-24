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
public final class w6a extends FrameLayout implements tw7 {
    public int E;
    public int F;
    public final Activity G;
    public final e H;
    public boolean I;
    public uk4 J;
    public final nk4 K;
    public String L;
    public String M;
    public o6a N;
    public final fh9 O;
    public boolean P;
    public boolean Q;
    public final teb a;
    public final r6a b;
    public final sy0 c;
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

    public w6a(int i, e eVar) {
        super(eVar.getParentActivity());
        sy0 sy0Var = new sy0(this, (byte) 8);
        this.c = sy0Var;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.K = new nk4(0, 0L);
        this.H = eVar;
        this.G = eVar.getParentActivity();
        this.d = i;
        r6a r6aVar = new r6a((byte) 0, getContext(), this);
        this.b = r6aVar;
        new m16(new z20(this, (byte) 6)).h(r6aVar);
        addView(r6aVar);
        eVar.getParentActivity();
        r6aVar.setLayoutManager(new ys((byte) 15));
        r6aVar.setAdapter(sy0Var);
        r6aVar.setOnScrollListener(new eq7(this, (byte) 18));
        qe3 qe3Var = new qe3();
        qe3Var.C = false;
        qe3Var.m = false;
        r6aVar.setItemAnimator(qe3Var);
        r6aVar.setOnItemClickListener(new q6a(this, i, (byte) 0));
        r6aVar.setOnItemLongClickListener(new gh9(this, (byte) 24));
        this.O = new fh9(r6aVar, true);
        po4 po4Var = new po4(getContext(), null);
        addView(po4Var);
        po4Var.setUseHeaderOffset(true);
        po4Var.setViewType(3);
        po4Var.setVisibility(8);
        teb tebVar = new teb(getContext(), po4Var, 1, null);
        this.a = tebVar;
        addView(tebVar);
        r6aVar.setEmptyView(tebVar);
        uf4.I(i).A(arrayList);
    }

    public final void a() {
        r6a r6aVar;
        fc7 message;
        boolean z;
        boolean z2;
        int i = this.d;
        if (!znc.h(i).p() && (r6aVar = this.b) != null) {
            for (int i2 = 0; i2 < r6aVar.getChildCount(); i2++) {
                try {
                    View childAt = r6aVar.getChildAt(i2);
                    if ((childAt instanceof t6a) && (message = ((t6a) childAt).a.getMessage()) != null) {
                        int l = uf4.I(i).l(message.W0());
                        if (l != 0) {
                            if (l == 2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c(false, z2);
                        } else {
                            int n = uf4.I(i).n(message.W0());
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
                    zf4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.Q = z;
        setPadding(0, i, 0, i2);
        r6a r6aVar = this.b;
        if (z) {
            r6aVar.y1(0, i, 0, i2);
        } else {
            r6aVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) r6aVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.Q = false;
    }

    public final void c(boolean z, boolean z2) {
        double d;
        int i;
        int i2;
        if (this.H != null && this.b.H) {
            long currentTimeMillis = System.currentTimeMillis();
            if (z2 || currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= pk7.u1(this.d).n4.y2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!znc.h(this.d).p() && !pk7.u1(this.d).P3()) {
                    int i3 = this.d;
                    if (z) {
                        d = pk7.u1(i3).n4.E3.i;
                    } else {
                        d = pk7.u1(i3).n4.F3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new vkc(bm.o()), 0, spannableString.length(), 33);
                    if (!this.H.hasStoryViewer()) {
                        j41 b0 = j41.b0(this.H);
                        if (z) {
                            i = 2131743279;
                        } else {
                            i = 2131751304;
                        }
                        String M0 = wi6.M0(i, null);
                        if (z) {
                            i2 = 2131743278;
                        } else {
                            i2 = 2131751303;
                        }
                        b41 I = b0.I(2131624209, M0, bm.K2(bm.R2(wi6.M0(i2, null), -1, 2, new p6a(this, (byte) 1), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        sy0 sy0Var = this.c;
        sy0Var.m(0, ((w6a) sy0Var.d).r);
        if (!TextUtils.isEmpty(this.L)) {
            int i = this.d;
            if (!ot3.q(i).H.isEmpty() || !ot3.q(i).I.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                uf4.I(this.d).A(arrayList);
                uf4.I(this.d).S(arrayList2);
                String lowerCase = this.L.toLowerCase();
                boolean equals = lowerCase.equals(this.M);
                this.M = lowerCase;
                Utilities.g.a(this.N);
                wr3 wr3Var = Utilities.g;
                o6a o6aVar = new o6a(this, arrayList, lowerCase, arrayList2);
                this.N = o6aVar;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                wr3Var.c(o6aVar, j);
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
            this.O.b(0);
        }
        if (this.P) {
            this.h.clear();
            this.n.clear();
        }
        uf4.I(this.d).A(this.h);
        uf4.I(this.d).S(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((fc7) this.e.get(i2)).W5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((fc7) this.f.get(i3)).W5(null, true);
        }
        this.M = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(wi6.M0(2131745398, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.j5) {
            if (getVisibility() == 0) {
                ot3.q(this.d).J.clear();
            }
            d(true);
        } else if (i == xw7.z3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        cj9 W;
        sy0 sy0Var = this.c;
        if (z) {
            int i = this.s;
            int i2 = this.w;
            int i3 = this.x;
            int i4 = this.y;
            int i5 = this.E;
            int i6 = this.F;
            int i7 = this.r;
            ArrayList arrayList3 = new ArrayList(this.e);
            ArrayList arrayList4 = new ArrayList(this.f);
            f(arrayList, arrayList2);
            kw7.a(new s6a(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(sy0Var);
            int i8 = 0;
            while (true) {
                r6a r6aVar = this.b;
                if (i8 < r6aVar.getChildCount()) {
                    View childAt = r6aVar.getChildAt(i8);
                    int U = RecyclerView.U(childAt);
                    if (U >= 0 && (W = r6aVar.W(childAt)) != null && !W.r()) {
                        if (childAt instanceof ec5) {
                            sy0Var.t(W, U);
                        } else if (childAt instanceof t6a) {
                            jqa jqaVar = ((t6a) childAt).a;
                            jqaVar.f(true);
                            int i1 = jqaVar.getMessage().i1();
                            long E0 = fc7.E0(jqaVar.getMessage().k);
                            nk4 nk4Var = this.K;
                            nk4Var.a = E0;
                            nk4Var.b = i1;
                            jqaVar.b(this.J.b(nk4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            sy0Var.f();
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
            fc7 fc7Var = (fc7) obj;
            if (!fc7Var.q4() && !fc7.b5(fc7Var.k)) {
                arrayList3.add(fc7Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            fc7 fc7Var2 = (fc7) obj2;
            if (!fc7Var2.q4() && !fc7.b5(fc7Var2.k)) {
                arrayList4.add(fc7Var2);
            }
        }
        this.r = 0;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.I = false;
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
                } else if (uf4.I(this.d).V(((fc7) arrayList3.get(i)).W0())) {
                    this.I = true;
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
            this.E = i7;
            int size4 = arrayList4.size() + i7;
            this.r = size4;
            this.F = size4;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.d).b(this, xw7.j5);
        xw7.f(this.d).b(this, xw7.z3);
        if (getVisibility() == 0) {
            ot3.q(this.d).J.clear();
        }
        if (!this.P) {
            this.P = true;
            Utilities.g.b(new p6a(this, (byte) 0));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        xw7.f(i).n(this, xw7.j5);
        xw7.f(i).n(this, xw7.z3);
    }

    @Override
    public final void requestLayout() {
        if (this.Q) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(uk4 uk4Var) {
        this.J = uk4Var;
    }
}

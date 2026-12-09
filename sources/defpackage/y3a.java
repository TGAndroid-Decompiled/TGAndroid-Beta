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
public final class y3a extends FrameLayout implements zu7 {
    public int E;
    public int F;
    public final Activity G;
    public final e H;
    public boolean I;
    public jk4 J;
    public final ck4 K;
    public String L;
    public String M;
    public r3a N;
    public final le9 O;
    public boolean P;
    public boolean Q;
    public final kbb a;
    public final t3a b;
    public final wy0 c;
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

    public y3a(int i, e eVar) {
        super(eVar.getParentActivity());
        wy0 wy0Var = new wy0(this, (byte) 9);
        this.c = wy0Var;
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
        this.K = new ck4(0, 0L);
        this.H = eVar;
        this.G = eVar.getParentActivity();
        this.d = i;
        t3a t3aVar = new t3a((byte) 0, getContext(), this);
        this.b = t3aVar;
        new c06(new a30(this, (byte) 6)).h(t3aVar);
        addView(t3aVar);
        eVar.getParentActivity();
        t3aVar.setLayoutManager(new xs((byte) 15));
        t3aVar.setAdapter(wy0Var);
        t3aVar.setOnScrollListener(new no7(this, (byte) 18));
        je3 je3Var = new je3();
        je3Var.C = false;
        je3Var.m = false;
        t3aVar.setItemAnimator(je3Var);
        t3aVar.setOnItemClickListener(new s3a(this, i, (byte) 0));
        t3aVar.setOnItemLongClickListener(new qj9(this, (byte) 22));
        this.O = new le9(t3aVar, true);
        bo4 bo4Var = new bo4(getContext(), null);
        addView(bo4Var);
        bo4Var.setUseHeaderOffset(true);
        bo4Var.setViewType(3);
        bo4Var.setVisibility(8);
        kbb kbbVar = new kbb(getContext(), bo4Var, 1, null);
        this.a = kbbVar;
        addView(kbbVar);
        t3aVar.setEmptyView(kbbVar);
        hf4.H(i).z(arrayList);
    }

    public final void a() {
        t3a t3aVar;
        pa7 message;
        int i = this.d;
        if (!njc.h(i).p() && (t3aVar = this.b) != null) {
            for (int i2 = 0; i2 < t3aVar.getChildCount(); i2++) {
                try {
                    View childAt = t3aVar.getChildAt(i2);
                    if ((childAt instanceof v3a) && (message = ((v3a) childAt).a.getMessage()) != null) {
                        if (hf4.H(i).l(message.T0())) {
                            c(false);
                        } else if (hf4.H(i).l(message.T0())) {
                            c(true);
                        } else {
                            continue;
                        }
                        return;
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.Q = z;
        setPadding(0, i, 0, i2);
        t3a t3aVar = this.b;
        if (z) {
            t3aVar.x1(0, i, 0, i2);
        } else {
            t3aVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t3aVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.Q = false;
    }

    public final void c(boolean z) {
        double d;
        int i;
        int i2;
        if (this.H != null && this.b.H) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= xi7.s1(this.d).n4.u2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!njc.h(this.d).p() && !xi7.s1(this.d).N3()) {
                    int i3 = this.d;
                    if (z) {
                        d = xi7.s1(i3).n4.A3.i;
                    } else {
                        d = xi7.s1(i3).n4.B3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new pgc(bm.o()), 0, spannableString.length(), 33);
                    if (!this.H.hasStoryViewer()) {
                        m41 b0 = m41.b0(this.H);
                        if (z) {
                            i = 2131743390;
                        } else {
                            i = 2131751306;
                        }
                        String M0 = kh6.M0(i, null);
                        if (z) {
                            i2 = 2131743389;
                        } else {
                            i2 = 2131751305;
                        }
                        e41 I = b0.I(2131624208, M0, bm.J2(bm.Q2(kh6.M0(i2, null), -1, 2, new lb8((byte) 10, this, z), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        wy0 wy0Var = this.c;
        wy0Var.m(0, ((y3a) wy0Var.d).r);
        if (!TextUtils.isEmpty(this.L)) {
            int i = this.d;
            if (!ws3.q(i).H.isEmpty() || !ws3.q(i).I.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                hf4.H(this.d).z(arrayList);
                hf4.H(this.d).R(arrayList2);
                String lowerCase = this.L.toLowerCase();
                boolean equals = lowerCase.equals(this.M);
                this.M = lowerCase;
                Utilities.g.a(this.N);
                dr3 dr3Var = Utilities.g;
                r3a r3aVar = new r3a(this, arrayList, lowerCase, arrayList2);
                this.N = r3aVar;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                dr3Var.c(r3aVar, j);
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
        hf4.H(this.d).z(this.h);
        hf4.H(this.d).R(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((pa7) this.e.get(i2)).L5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((pa7) this.f.get(i3)).L5(null, true);
        }
        this.M = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(kh6.M0(2131745472, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.g5) {
            if (getVisibility() == 0) {
                ws3.q(this.d).J.clear();
            }
            d(true);
        } else if (i == dv7.w3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        ig9 U;
        wy0 wy0Var = this.c;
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
            x58.a(new u3a(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(wy0Var);
            int i8 = 0;
            while (true) {
                t3a t3aVar = this.b;
                if (i8 < t3aVar.getChildCount()) {
                    View childAt = t3aVar.getChildAt(i8);
                    int S = RecyclerView.S(childAt);
                    if (S >= 0 && (U = t3aVar.U(childAt)) != null && !U.r()) {
                        if (childAt instanceof bb5) {
                            wy0Var.t(U, S);
                        } else if (childAt instanceof v3a) {
                            dna dnaVar = ((v3a) childAt).a;
                            dnaVar.f(true);
                            int f1 = dnaVar.getMessage().f1();
                            long B0 = pa7.B0(dnaVar.getMessage().k);
                            ck4 ck4Var = this.K;
                            ck4Var.a = B0;
                            ck4Var.b = f1;
                            dnaVar.b(this.J.e(ck4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            wy0Var.f();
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
            pa7 pa7Var = (pa7) obj;
            if (!pa7Var.h4() && !pa7.R4(pa7Var.k)) {
                arrayList3.add(pa7Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            pa7 pa7Var2 = (pa7) obj2;
            if (!pa7Var2.h4() && !pa7.R4(pa7Var2.k)) {
                arrayList4.add(pa7Var2);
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
                } else if (hf4.H(this.d).U(((pa7) arrayList3.get(i)).T0())) {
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
        dv7.f(this.d).b(this, dv7.g5);
        dv7.f(this.d).b(this, dv7.w3);
        if (getVisibility() == 0) {
            ws3.q(this.d).J.clear();
        }
        if (!this.P) {
            this.P = true;
            Utilities.g.b(new ku9(this, (byte) 11));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        dv7.f(i).n(this, dv7.g5);
        dv7.f(i).n(this, dv7.w3);
    }

    @Override
    public final void requestLayout() {
        if (this.Q) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(jk4 jk4Var) {
        this.J = jk4Var;
    }
}

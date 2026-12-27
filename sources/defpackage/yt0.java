package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class yt0 extends FrameLayout {
    public static final int K = 0;
    public boolean H;
    public final vt0 I;
    public final tya J;
    public zob a;
    public int b;
    public final st0 c;
    public final zde d;
    public final lh3 e;
    public final p42 f;
    public final xh5 h;
    public final tt0 n;
    public final ut0 r;
    public final hmb s;
    public final w8 w;
    public final z71 x;
    public boolean y;

    public yt0(tya tyaVar, Context context) {
        super(context);
        this.J = tyaVar;
        this.b = Utilities.j(pxa.q1, 6, 2);
        this.f = new p42();
        this.y = false;
        this.H = false;
        zde zdeVar = new zde();
        this.d = zdeVar;
        zdeVar.O = new rt0(this, (byte) 0);
        zdeVar.x1(this.b);
        lh3 lh3Var = new lh3();
        this.e = lh3Var;
        lh3Var.n(280L);
        lh3Var.o(d93.h);
        lh3Var.m = false;
        st0 st0Var = new st0(this, context);
        this.c = st0Var;
        st0Var.setScrollingTouchSlop(1);
        st0Var.setPinnedSectionOffsetY(-an.M(2.0f));
        st0Var.setPadding(0, an.M(2.0f), 0, 0);
        st0Var.setItemAnimator(null);
        st0Var.setClipToPadding(false);
        st0Var.setSectionsType(2);
        st0Var.setLayoutManager(zdeVar);
        addView(st0Var, tzg.c(-1.0f, -1));
        st0Var.i(new kt(this, (byte) 1));
        st0Var.setOnItemClickListener(new t(this, (byte) 8));
        st0Var.setOnItemLongClickListener(new tg0(this, (byte) 13));
        tt0 tt0Var = new tt0(this, context);
        this.n = tt0Var;
        st0Var.setAdapter(tt0Var);
        ut0 ut0Var = new ut0(this, context);
        this.r = ut0Var;
        ut0Var.x = false;
        hmb hmbVar = new hmb(context, ut0Var, 1, null);
        this.s = hmbVar;
        hmbVar.setVisibility(8);
        hmbVar.setAnimateLayoutChange(true);
        addView(hmbVar, tzg.c(-1.0f, -1));
        hmbVar.setOnTouchListener(new s8((byte) 17));
        hmbVar.e(true, false);
        hmbVar.b.setVisibility(8);
        hmbVar.d.setText(qo6.M0(2131746262, null));
        hmbVar.e.setText(qo6.G(kq7.w1(tyaVar.b).r4.J2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = qo6.M0(2131746266, null);
        z71 z71Var = hmbVar.f;
        z71Var.i(M0, false, true);
        z71Var.setVisibility(0);
        z71Var.setOnClickListener(new qt0(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.w = w8Var;
        int i = ord.s6;
        krd krdVar = tyaVar.c;
        qsd.X(w8Var, i, krdVar);
        w8Var.setText(qo6.M0(2131746267, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(an.o());
        LinearLayout.LayoutParams t = tzg.t(165, -2, 17, 0, 17, 0, 12);
        csd csdVar = hmbVar.a;
        csdVar.addView(w8Var, t);
        z71 z71Var2 = new z71(krdVar, context, false);
        this.x = z71Var2;
        z71Var2.setMinWidth(an.M(200.0f));
        csdVar.addView(z71Var2, tzg.r(-2, 44, 17));
        hmbVar.addView(ut0Var, 0, tzg.c(-1.0f, -1));
        st0Var.setEmptyView(hmbVar);
        st0Var.a2 = true;
        st0Var.b2 = false;
        new e76(new i40(this, (byte) 1)).h(st0Var);
        sl2 sl2Var = new sl2(this);
        xh5 xh5Var = new xh5(st0Var, sl2Var, cu0.K);
        this.h = xh5Var;
        bi5 bi5Var = new bi5(st0Var, xh5Var, sl2Var);
        st0Var.s3 = xh5Var;
        st0Var.t3 = bi5Var;
        st0Var.k(xh5Var.d);
        vt0 vt0Var = new vt0(context, krdVar);
        this.I = vt0Var;
        addView(vt0Var, tzg.e(-1, -2, 48));
    }

    public final void a(v1b v1bVar) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        xh5 xh5Var = this.h;
        if (xh5Var != null && xh5Var.g()) {
            v1bVar.d0 = false;
            v1bVar.c0 = false;
            v1bVar.e0 = false;
            return;
        }
        this.c.getClass();
        int U = RecyclerView.U(v1bVar);
        int i = this.d.J;
        if (U >= 0 && U < i) {
            z = true;
        } else {
            z = false;
        }
        v1bVar.e0 = z;
        int i2 = U % i;
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        v1bVar.c0 = z2;
        if (i2 == i - 1) {
            z3 = true;
        }
        v1bVar.d0 = z3;
    }

    public final void b() {
        st0 st0Var = this.c;
        int childCount = st0Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = st0Var.getChildAt(i);
            if (childAt instanceof v1b) {
                a((v1b) childAt);
                childAt.invalidate();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yt0.c():void");
    }

    public final void d(int i) {
        if (i > 0) {
            int M = an.M(2.0f);
            int i2 = this.d.J;
            int M2 = an.M(2.0f);
            p42 p42Var = this.f;
            p42Var.b(i, M, i2, M2);
            int i3 = p42Var.d;
            int i4 = p42Var.e;
            st0 st0Var = this.c;
            if (st0Var.getPaddingLeft() == i3 && st0Var.getPaddingRight() == i4) {
                return;
            }
            st0Var.setPadding(i3, st0Var.getPaddingTop(), i4, st0Var.getPaddingBottom());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        st0 st0Var = this.c;
        st0Var.setPadding(st0Var.getPaddingLeft(), st0Var.i3, st0Var.getPaddingRight(), this.I.getMeasuredHeight() + an.M(42.0f));
    }

    public void setList(zob zobVar) {
        if (this.a != zobVar) {
            this.h.c();
            this.y = false;
            this.H = false;
            this.b = this.J.H;
        }
        this.a = zobVar;
        tt0 tt0Var = this.n;
        tt0Var.e = zobVar;
        tt0Var.M();
        tt0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, an.M(280.0f)))) / 2.0f;
        this.s.setTranslationY(f);
        this.r.setTranslationY(-f);
    }
}

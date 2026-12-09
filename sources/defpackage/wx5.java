package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wx5 extends e implements zu7, View.OnClickListener, ab4, pad {
    public final HashMap E;
    public final ArrayList F;
    public mi5 G;
    public int H;
    public int I;
    public int J;
    public final bb4 a;
    public it4 b;
    public eua c;
    public ux5 d;
    public ScrollView e;
    public vx5 f;
    public hf9 h;
    public ra6 n;
    public kbb r;
    public tx5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public wx5() {
        super(null);
        this.a = new bb4(3, this, t63.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static xta Z(wx5 wx5Var) {
        return wx5Var.simpleActionBar;
    }

    public static xta a0(wx5 wx5Var) {
        return wx5Var.simpleActionBar;
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.Qi));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.Pi));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
    }

    public final void b0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = bm.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        nh0.i(this.h, this.H, this.I, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.H, 0, this.I);
    }

    public final void c0() {
        this.y = false;
        tx5 tx5Var = this.s;
        if (tx5Var.h) {
            tx5Var.h = false;
            tx5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(kh6.M0(2131747893, null));
        this.r.e.setText("");
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        int i2 = 0;
        this.y = false;
        this.F.clear();
        this.E.clear();
        this.G = null;
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(kh6.M0(2131748889, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rx5(this, (byte) 0));
        eua a = this.simpleActionBar.E().a(1, 2131232512);
        this.c = a;
        a.setContentDescription(kh6.M0(2131745500, null));
        eua euaVar = this.c;
        euaVar.N();
        euaVar.E0 = new z20(this, (byte) 13);
        this.c.setSearchFieldHint(kh6.M0(2131745500, null));
        kd kdVar = new kd((byte) 29, context, this);
        this.fragmentView = kdVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        vx5 vx5Var = new vx5(this, context);
        this.f = vx5Var;
        this.e.addView(vx5Var, k1f.c(-2.0f, -1));
        this.d = new ux5(this, context);
        bo4 bo4Var = new bo4(context, null);
        bo4Var.setViewType(6);
        bo4Var.x = false;
        kbb kbbVar = new kbb(context, bo4Var, 0, null);
        this.r = kbbVar;
        kbbVar.addView(bo4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(kh6.M0(2131747893, null));
        this.r.e.setText("");
        this.r.e(sx2.r(this.currentAccount).y(), true);
        this.n = new ra6(1, false);
        this.s = new tx5(this, context);
        hf9 hf9Var = new hf9(context, null);
        this.h = hf9Var;
        hf9Var.y1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        hf9 hf9Var2 = this.h;
        if (!kh6.a0) {
            i = 2;
        }
        hf9Var2.setVerticalScrollbarPosition(i);
        kdVar.addView(this.h, k1f.c(-1.0f, -1));
        kdVar.addView(this.r);
        this.h.setOnItemClickListener(new lk4(this, (byte) 7));
        this.h.setOnScrollListener(new qq2(this, (byte) 23));
        oe0 oe0Var = new oe0(false);
        oe0Var.l = (short) 180;
        oe0Var.invalidateSelf();
        it4 it4Var = new it4(this.resourceProvider, context, false);
        this.b = it4Var;
        it4Var.c.setImageDrawable(oe0Var);
        this.b.e(false, false);
        this.b.setContentDescription(kh6.M0(2131747920, null));
        this.b.setOnClickListener(new tf5(this, (byte) 12));
        tx5 tx5Var = this.s;
        if (tx5Var != null && !this.y) {
            int b = tx5Var.b();
            kbb kbbVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            kbbVar2.setVisibility(i2);
        }
        kdVar.addView(this.d, k1f.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        kdVar.addView(this.b, it4.b());
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0() {
        ArrayList arrayList = new ArrayList(sx2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new l23((byte) 27));
        kbb kbbVar = this.r;
        if (kbbVar != null) {
            kbbVar.e(false, true);
        }
        tx5 tx5Var = this.s;
        if (tx5Var != null) {
            tx5Var.f();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kbb kbbVar;
        if (i == dv7.O) {
            d0();
        } else if (i == dv7.N && (kbbVar = this.r) != null) {
            kbbVar.e(false, true);
        }
    }

    public final void e0(int i, View view) {
        bz5 bz5Var;
        px2 contact;
        boolean z = false;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = sx2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
            } catch (Exception e) {
                mf4.g(e, true);
            }
        } else if ((view instanceof bz5) && (contact = (bz5Var = (bz5) view).getContact()) != null) {
            mi5 mi5Var = (mi5) this.E.get(contact.b);
            if (mi5Var != null) {
                this.f.a(mi5Var);
            } else {
                mi5 mi5Var2 = new mi5(getParentActivity(), null, contact, true, this.resourceProvider);
                vx5 vx5Var = this.f;
                ArrayList arrayList = vx5Var.c;
                wx5 wx5Var = vx5Var.f;
                wx5Var.F.add(mi5Var2);
                wx5Var.E.put(mi5Var2.getKey(), mi5Var2);
                AnimatorSet animatorSet = vx5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    vx5Var.a.cancel();
                }
                vx5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                vx5Var.a = animatorSet2;
                animatorSet2.addListener(new cx4(vx5Var, (byte) 12));
                vx5Var.a.setInterpolator(t63.h);
                vx5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(mi5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(mi5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(mi5Var2, View.ALPHA, 0.0f, 1.0f));
                vx5Var.addView(mi5Var2);
                wx5Var.e.post(new k75(vx5Var, (byte) 26));
                mi5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (mi5Var == null) {
                z = true;
            }
            mi2 mi2Var = bz5Var.e;
            if (mi2Var != null) {
                mi2Var.a(z, true);
            }
        }
    }

    public final void f0() {
        ArrayList arrayList = this.F;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                px2 contact = ((mi5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", sx2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            mf4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.l7));
        arrayList.add(new nxb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.m7));
        arrayList.add(new nxb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.n7));
        arrayList.add(new nxb(this.h, 4, new Class[]{bz5.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, nwb.Pi));
        arrayList.add(new nxb(this.h, 4, new Class[]{bz5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.i7));
        arrayList.add(new nxb(this.h, 4, new Class[]{bz5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.k7));
        arrayList.add(new nxb(this.h, 262148, new Class[]{bz5.class}, new String[]{"statusTextView"}, (Drawable[]) null, (mxb) null, nwb.n6));
        arrayList.add(new nxb(this.f, 0, new Class[]{mi5.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Ri));
        arrayList.add(new nxb(this.f, 0, new Class[]{mi5.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Si));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onClick(View view) {
        bz5 bz5Var;
        px2 contact;
        mi5 mi5Var = (mi5) view;
        if (mi5Var.E) {
            this.G = null;
            this.f.a(mi5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof bz5) && (contact = (bz5Var = (bz5) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    mi2 mi2Var = bz5Var.e;
                    if (mi2Var != null) {
                        mi2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        mi5 mi5Var2 = this.G;
        if (mi5Var2 != null) {
            mi5Var2.a();
        }
        this.G = mi5Var;
        mi5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.O);
        dv7.f(this.currentAccount).b(this, dv7.N);
        d0();
        if (!njc.h(this.currentAccount).I) {
            sx2.r(this.currentAccount).l();
            njc.h(this.currentAccount).I = true;
            njc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, dv7.O);
        dv7.f(this.currentAccount).n(this, dv7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        b0();
        ux5 ux5Var = this.d;
        if (ux5Var != null) {
            ux5Var.setTranslationY(bm.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        it4 it4Var = this.b;
        if (it4Var != null) {
            it4Var.setTranslationY(-Math.max(this.I, this.J));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            hf9 hf9Var = this.h;
            if (hf9Var != null) {
                hf9Var.E1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof mi5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void p(sbd sbdVar) {
        int i = sbdVar.a.f(8).d;
        this.J = i;
        it4 it4Var = this.b;
        if (it4Var != null) {
            it4Var.setTranslationY(-Math.max(this.I, i));
        }
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            b0();
            int paddingTop2 = this.h.getPaddingTop();
            if (paddingTop2 != paddingTop) {
                this.h.scrollBy(0, paddingTop - paddingTop2);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void x() {
    }

    @Override
    public final void D(float f, int i) {
    }
}

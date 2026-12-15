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
public final class vy5 extends e implements qv7, View.OnClickListener, qb4, ocd {
    public final HashMap E;
    public final ArrayList F;
    public lj5 G;
    public int H;
    public int I;
    public int J;
    public final rb4 a;
    public wt4 b;
    public lva c;
    public ty5 d;
    public ScrollView e;
    public uy5 f;
    public gg9 h;
    public qb6 n;
    public zcb r;
    public sy5 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public vy5() {
        super(null);
        this.a = new rb4(3, this, f73.h, 350L, 0.0f);
        this.E = new HashMap();
        this.F = new ArrayList();
    }

    public static eva a0(vy5 vy5Var) {
        return vy5Var.simpleActionBar;
    }

    public static eva b0(vy5 vy5Var) {
        return vy5Var.simpleActionBar;
    }

    @Override
    public final View S() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.Ki));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.s6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.Ji));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
    }

    public final void c0() {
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
        oh0.i(this.h, this.H, this.I, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.H, 0, this.I);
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
        this.simpleActionBar.setTitle(ki6.M0(2131748872, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qy5(this, (byte) 0));
        lva a = this.simpleActionBar.D().a(1, 2131232512);
        this.c = a;
        a.setContentDescription(ki6.M0(2131745476, null));
        lva lvaVar = this.c;
        lvaVar.N();
        lvaVar.E0 = new y20(this, (byte) 13);
        this.c.setSearchFieldHint(ki6.M0(2131745476, null));
        kd kdVar = new kd((byte) 28, context, this);
        this.fragmentView = kdVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        uy5 uy5Var = new uy5(this, context);
        this.f = uy5Var;
        this.e.addView(uy5Var, l3f.c(-2.0f, -1));
        this.d = new ty5(this, context);
        ro4 ro4Var = new ro4(context, null);
        ro4Var.setViewType(6);
        ro4Var.x = false;
        zcb zcbVar = new zcb(context, ro4Var, 0, null);
        this.r = zcbVar;
        zcbVar.addView(ro4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(ki6.M0(2131747869, null));
        this.r.e.setText("");
        this.r.e(by2.r(this.currentAccount).y(), true);
        this.n = new qb6(1, false);
        this.s = new sy5(this, context);
        gg9 gg9Var = new gg9(context, null);
        this.h = gg9Var;
        gg9Var.y1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        gg9 gg9Var2 = this.h;
        if (!ki6.a0) {
            i = 2;
        }
        gg9Var2.setVerticalScrollbarPosition(i);
        kdVar.addView(this.h, l3f.c(-1.0f, -1));
        kdVar.addView(this.r);
        this.h.setOnItemClickListener(new al4(this, (byte) 7));
        this.h.setOnScrollListener(new br2(this, (byte) 23));
        pe0 pe0Var = new pe0(false);
        pe0Var.l = (short) 180;
        pe0Var.invalidateSelf();
        wt4 wt4Var = new wt4(this.resourceProvider, context, false);
        this.b = wt4Var;
        wt4Var.c.setImageDrawable(pe0Var);
        this.b.e(false, false);
        this.b.setContentDescription(ki6.M0(2131747896, null));
        this.b.setOnClickListener(new tg5(this, (byte) 13));
        sy5 sy5Var = this.s;
        if (sy5Var != null && !this.y) {
            int b = sy5Var.b();
            zcb zcbVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            zcbVar2.setVisibility(i2);
        }
        kdVar.addView(this.d, l3f.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        kdVar.addView(this.b, wt4.b());
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity != null) {
            launchActivity.g1.d.add(this);
        }
        return this.fragmentView;
    }

    public final void d0() {
        this.y = false;
        sy5 sy5Var = this.s;
        if (sy5Var.h) {
            sy5Var.h = false;
            sy5Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(ki6.M0(2131747869, null));
        this.r.e.setText("");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zcb zcbVar;
        if (i == uv7.O) {
            e0();
        } else if (i == uv7.N && (zcbVar = this.r) != null) {
            zcbVar.e(false, true);
        }
    }

    public final void e0() {
        ArrayList arrayList = new ArrayList(by2.r(this.currentAccount).b0);
        this.w = arrayList;
        Collections.sort(arrayList, new v23((byte) 27));
        zcb zcbVar = this.r;
        if (zcbVar != null) {
            zcbVar.e(false, true);
        }
        sy5 sy5Var = this.s;
        if (sy5Var != null) {
            sy5Var.f();
        }
    }

    public final void f0(int i, View view) {
        a06 a06Var;
        yx2 contact;
        boolean z = false;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = by2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
            } catch (Exception e) {
                cg4.g(e, true);
            }
        } else if ((view instanceof a06) && (contact = (a06Var = (a06) view).getContact()) != null) {
            lj5 lj5Var = (lj5) this.E.get(contact.b);
            if (lj5Var != null) {
                this.f.a(lj5Var);
            } else {
                lj5 lj5Var2 = new lj5(getParentActivity(), null, contact, true, this.resourceProvider);
                uy5 uy5Var = this.f;
                ArrayList arrayList = uy5Var.c;
                vy5 vy5Var = uy5Var.f;
                vy5Var.F.add(lj5Var2);
                vy5Var.E.put(lj5Var2.getKey(), lj5Var2);
                AnimatorSet animatorSet = uy5Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    uy5Var.a.cancel();
                }
                uy5Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                uy5Var.a = animatorSet2;
                animatorSet2.addListener(new sx4(uy5Var, (byte) 13));
                uy5Var.a.setInterpolator(f73.h);
                uy5Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(lj5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(lj5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(lj5Var2, View.ALPHA, 0.0f, 1.0f));
                uy5Var.addView(lj5Var2);
                vy5Var.e.post(new ra5(uy5Var, (byte) 26));
                lj5Var2.setOnClickListener(this);
            }
            this.b.e(!this.F.isEmpty(), true);
            if (lj5Var == null) {
                z = true;
            }
            yi2 yi2Var = a06Var.e;
            if (yi2Var != null) {
                yi2Var.a(z, true);
            }
        }
    }

    public final void g0() {
        ArrayList arrayList = this.F;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                yx2 contact = ((lj5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", by2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            cg4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.f7));
        arrayList.add(new kzb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.g7));
        arrayList.add(new kzb(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.h7));
        arrayList.add(new kzb(this.h, 4, new Class[]{a06.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, gyb.Ji));
        arrayList.add(new kzb(this.h, 4, new Class[]{a06.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.c7));
        arrayList.add(new kzb(this.h, 4, new Class[]{a06.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, gyb.e7));
        arrayList.add(new kzb(this.h, 262148, new Class[]{a06.class}, new String[]{"statusTextView"}, (Drawable[]) null, (jzb) null, gyb.h6));
        arrayList.add(new kzb(this.f, 0, new Class[]{lj5.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Li));
        arrayList.add(new kzb(this.f, 0, new Class[]{lj5.class}, (Paint) null, (Drawable[]) null, (jzb) null, gyb.Mi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onClick(View view) {
        a06 a06Var;
        yx2 contact;
        lj5 lj5Var = (lj5) view;
        if (lj5Var.E) {
            this.G = null;
            this.f.a(lj5Var);
            this.b.e(!this.F.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof a06) && (contact = (a06Var = (a06) childAt).getContact()) != null) {
                    boolean containsKey = this.E.containsKey(contact.b);
                    yi2 yi2Var = a06Var.e;
                    if (yi2Var != null) {
                        yi2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        lj5 lj5Var2 = this.G;
        if (lj5Var2 != null) {
            lj5Var2.a();
        }
        this.G = lj5Var;
        lj5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        uv7.f(this.currentAccount).b(this, uv7.O);
        uv7.f(this.currentAccount).b(this, uv7.N);
        e0();
        if (!ilc.h(this.currentAccount).I) {
            by2.r(this.currentAccount).l();
            ilc.h(this.currentAccount).I = true;
            ilc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        uv7.f(this.currentAccount).n(this, uv7.O);
        uv7.f(this.currentAccount).n(this, uv7.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.H = i2;
        this.I = i4;
        c0();
        ty5 ty5Var = this.d;
        if (ty5Var != null) {
            ty5Var.setTranslationY(bm.M(4.0f) + a.getCurrentActionBarHeight() + this.H);
        }
        wt4 wt4Var = this.b;
        if (wt4Var != null) {
            wt4Var.setTranslationY(-Math.max(this.I, this.J));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            gg9 gg9Var = this.h;
            if (gg9Var != null) {
                gg9Var.E1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof lj5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void p(rdd rddVar) {
        int i = rddVar.a.f(8).d;
        this.J = i;
        wt4 wt4Var = this.b;
        if (wt4Var != null) {
            wt4Var.setTranslationY(-Math.max(this.I, i));
        }
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            c0();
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
    public final void E(float f, int i) {
    }
}

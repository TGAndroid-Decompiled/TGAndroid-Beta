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
public final class y36 extends e implements r18, View.OnClickListener, df4, zmd {
    public final HashMap H;
    public final ArrayList I;
    public eo5 J;
    public int K;
    public int L;
    public int M;
    public final ef4 a;
    public sx4 b;
    public g3b c;
    public w36 d;
    public ScrollView e;
    public x36 f;
    public bn9 h;
    public ug6 n;
    public rkb r;
    public v36 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public y36() {
        super(null);
        this.a = new ef4(3, this, i83.h, 350L, 0.0f);
        this.H = new HashMap();
        this.I = new ArrayList();
    }

    public static z2b g0(y36 y36Var) {
        return y36Var.simpleActionBar;
    }

    public static z2b h0(y36 y36Var) {
        return y36Var.simpleActionBar;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            i0();
            int paddingTop2 = this.h.getPaddingTop();
            if (paddingTop2 != paddingTop) {
                this.h.scrollBy(0, paddingTop - paddingTop2);
            }
        }
    }

    @Override
    public final View X() {
        return this.fragmentView;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.Ki));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.Ji));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        int i2 = 0;
        this.y = false;
        this.I.clear();
        this.H.clear();
        this.J = null;
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131748836, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 0));
        g3b a = this.simpleActionBar.C().a(1, 2131232516);
        this.c = a;
        a.setContentDescription(on6.M0(2131745440, null));
        g3b g3bVar = this.c;
        g3bVar.N();
        g3bVar.H0 = new i30(this, (byte) 13);
        this.c.setSearchFieldHint(on6.M0(2131745440, null));
        ld ldVar = new ld((byte) 29, context, this);
        this.fragmentView = ldVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        x36 x36Var = new x36(this, context);
        this.f = x36Var;
        this.e.addView(x36Var, zdf.c(-2.0f, -1));
        this.d = new w36(this, context);
        js4 js4Var = new js4(context, null);
        js4Var.setViewType(6);
        js4Var.x = false;
        rkb rkbVar = new rkb(context, js4Var, 0, null);
        this.r = rkbVar;
        rkbVar.addView(js4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(on6.M0(2131747833, null));
        this.r.e.setText("");
        this.r.e(gz2.r(this.currentAccount).y(), true);
        this.n = new ug6(1, false);
        this.s = new v36(this, context);
        bn9 bn9Var = new bn9(context, null);
        this.h = bn9Var;
        bn9Var.y1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        bn9 bn9Var2 = this.h;
        if (!on6.a0) {
            i = 2;
        }
        bn9Var2.setVerticalScrollbarPosition(i);
        ldVar.addView(this.h, zdf.c(-1.0f, -1));
        ldVar.addView(this.r);
        this.h.setOnItemClickListener(new qo4(this, (byte) 7));
        this.h.setOnScrollListener(new gs2(this, (byte) 23));
        af0 af0Var = new af0(false);
        af0Var.l = (short) 180;
        af0Var.invalidateSelf();
        sx4 sx4Var = new sx4(this.resourceProvider, context, false);
        this.b = sx4Var;
        sx4Var.c.setImageDrawable(af0Var);
        this.b.e(false, false);
        this.b.setContentDescription(on6.M0(2131747860, null));
        this.b.setOnClickListener(new ck5(this, (byte) 14));
        v36 v36Var = this.s;
        if (v36Var != null && !this.y) {
            int b = v36Var.b();
            rkb rkbVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            rkbVar2.setVisibility(i2);
        }
        ldVar.addView(this.d, zdf.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        ldVar.addView(this.b, sx4.b());
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rkb rkbVar;
        if (i == v18.O) {
            k0();
        } else if (i == v18.N && (rkbVar = this.r) != null) {
            rkbVar.e(false, true);
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.f7));
        arrayList.add(new o7c(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.g7));
        arrayList.add(new o7c(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.h7));
        arrayList.add(new o7c(this.h, 4, new Class[]{d56.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, j6c.Ji));
        arrayList.add(new o7c(this.h, 4, new Class[]{d56.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.c7));
        arrayList.add(new o7c(this.h, 4, new Class[]{d56.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.e7));
        arrayList.add(new o7c(this.h, 262148, new Class[]{d56.class}, new String[]{"statusTextView"}, (Drawable[]) null, (n7c) null, j6c.h6));
        arrayList.add(new o7c(this.f, 0, new Class[]{eo5.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Li));
        arrayList.add(new o7c(this.f, 0, new Class[]{eo5.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.Mi));
        return arrayList;
    }

    public final void i0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = cm.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        zh0.i(this.h, this.K, this.L, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.K, 0, this.L);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.y = false;
        v36 v36Var = this.s;
        if (v36Var.h) {
            v36Var.h = false;
            v36Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(on6.M0(2131747833, null));
        this.r.e.setText("");
    }

    public final void k0() {
        ArrayList arrayList = new ArrayList(gz2.r(this.currentAccount).e0);
        this.w = arrayList;
        Collections.sort(arrayList, new a43((byte) 27));
        rkb rkbVar = this.r;
        if (rkbVar != null) {
            rkbVar.e(false, true);
        }
        v36 v36Var = this.s;
        if (v36Var != null) {
            v36Var.f();
        }
    }

    public final void l0(int i, View view) {
        d56 d56Var;
        dz2 contact;
        boolean z = false;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = gz2.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        } else if ((view instanceof d56) && (contact = (d56Var = (d56) view).getContact()) != null) {
            eo5 eo5Var = (eo5) this.H.get(contact.b);
            if (eo5Var != null) {
                this.f.a(eo5Var);
            } else {
                eo5 eo5Var2 = new eo5(getParentActivity(), null, contact, true, this.resourceProvider);
                x36 x36Var = this.f;
                ArrayList arrayList = x36Var.c;
                y36 y36Var = x36Var.f;
                y36Var.I.add(eo5Var2);
                y36Var.H.put(eo5Var2.getKey(), eo5Var2);
                AnimatorSet animatorSet = x36Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    x36Var.a.cancel();
                }
                x36Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                x36Var.a = animatorSet2;
                animatorSet2.addListener(new g15(x36Var, (byte) 13));
                x36Var.a.setInterpolator(i83.h);
                x36Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(eo5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(eo5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(eo5Var2, View.ALPHA, 0.0f, 1.0f));
                x36Var.addView(eo5Var2);
                y36Var.e.post(new ff5(x36Var, (byte) 25));
                eo5Var2.setOnClickListener(this);
            }
            this.b.e(!this.I.isEmpty(), true);
            if (eo5Var == null) {
                z = true;
            }
            ck2 ck2Var = d56Var.e;
            if (ck2Var != null) {
                ck2Var.a(z, true);
            }
        }
    }

    public final void m0() {
        ArrayList arrayList = this.I;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                dz2 contact = ((eo5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", gz2.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            pj4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final void onClick(View view) {
        d56 d56Var;
        dz2 contact;
        eo5 eo5Var = (eo5) view;
        if (eo5Var.H) {
            this.J = null;
            this.f.a(eo5Var);
            this.b.e(!this.I.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof d56) && (contact = (d56Var = (d56) childAt).getContact()) != null) {
                    boolean containsKey = this.H.containsKey(contact.b);
                    ck2 ck2Var = d56Var.e;
                    if (ck2Var != null) {
                        ck2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        eo5 eo5Var2 = this.J;
        if (eo5Var2 != null) {
            eo5Var2.a();
        }
        this.J = eo5Var;
        eo5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.O);
        v18.f(this.currentAccount).b(this, v18.N);
        k0();
        if (!ztc.h(this.currentAccount).L) {
            gz2.r(this.currentAccount).l();
            ztc.h(this.currentAccount).L = true;
            ztc.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.O);
        v18.f(this.currentAccount).n(this, v18.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.K = i2;
        this.L = i4;
        i0();
        w36 w36Var = this.d;
        if (w36Var != null) {
            w36Var.setTranslationY(cm.M(4.0f) + a.getCurrentActionBarHeight() + this.K);
        }
        sx4 sx4Var = this.b;
        if (sx4Var != null) {
            sx4Var.setTranslationY(-Math.max(this.L, this.M));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            bn9 bn9Var = this.h;
            if (bn9Var != null) {
                bn9Var.E1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof eo5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void q(cod codVar) {
        int i = codVar.a.f(8).d;
        this.M = i;
        sx4 sx4Var = this.b;
        if (sx4Var != null) {
            sx4Var.setTranslationY(-Math.max(this.L, i));
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void V() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void z0(float f, int i) {
    }
}

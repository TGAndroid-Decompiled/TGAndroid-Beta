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
public final class y46 extends e implements a38, View.OnClickListener, ag4, t8f {
    public final HashMap H;
    public final ArrayList I;
    public cp5 J;
    public int K;
    public int L;
    public int M;
    public final bg4 a;
    public qy4 b;
    public u4b c;
    public w46 d;
    public ScrollView e;
    public x46 f;
    public oo9 h;
    public xh6 n;
    public hmb r;
    public v46 s;
    public ArrayList w;
    public int x;
    public boolean y;

    public y46() {
        super(null);
        this.a = new bg4(3, this, d93.h, 350L, 0.0f);
        this.H = new HashMap();
        this.I = new ArrayList();
    }

    public static n4b h0(y46 y46Var) {
        return y46Var.simpleActionBar;
    }

    public static n4b i0(y46 y46Var) {
        return y46Var.simpleActionBar;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 3) {
            int paddingTop = this.h.getPaddingTop();
            this.d.invalidate();
            j0();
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
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.Ki));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.Ji));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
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
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(qo6.M0(2131748793, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 0));
        u4b a = this.simpleActionBar.E().a(1, 2131232517);
        this.c = a;
        a.setContentDescription(qo6.M0(2131745398, null));
        u4b u4bVar = this.c;
        u4bVar.N();
        u4bVar.H0 = new h40(this, (byte) 13);
        this.c.setSearchFieldHint(qo6.M0(2131745398, null));
        me meVar = new me((byte) 29, context, this);
        this.fragmentView = meVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        x46 x46Var = new x46(this, context);
        this.f = x46Var;
        this.e.addView(x46Var, tzg.c(-2.0f, -1));
        this.d = new w46(this, context);
        it4 it4Var = new it4(context, null);
        it4Var.setViewType(6);
        it4Var.x = false;
        hmb hmbVar = new hmb(context, it4Var, 0, null);
        this.r = hmbVar;
        hmbVar.addView(it4Var, 0);
        this.r.setAnimateLayoutChange(true);
        this.r.d.setText(qo6.M0(2131747792, null));
        this.r.e.setText("");
        this.r.e(b03.r(this.currentAccount).y(), true);
        this.n = new xh6(1, false);
        this.s = new v46(this, context);
        oo9 oo9Var = new oo9(context, null);
        this.h = oo9Var;
        oo9Var.z1();
        this.h.setSectionsDrawBackground(true);
        this.h.setEmptyView(this.r);
        this.h.setAdapter(this.s);
        this.h.setLayoutManager(this.n);
        this.h.setVerticalScrollBarEnabled(false);
        oo9 oo9Var2 = this.h;
        if (!qo6.a0) {
            i = 2;
        }
        oo9Var2.setVerticalScrollbarPosition(i);
        meVar.addView(this.h, tzg.c(-1.0f, -1));
        meVar.addView(this.r);
        this.h.setOnItemClickListener(new uo4(this, (byte) 8));
        this.h.setOnScrollListener(new ts2(this, (byte) 24));
        yf0 yf0Var = new yf0(false);
        yf0Var.l = (short) 180;
        yf0Var.invalidateSelf();
        qy4 qy4Var = new qy4(this.resourceProvider, context, false);
        this.b = qy4Var;
        qy4Var.c.setImageDrawable(yf0Var);
        this.b.e(false, false);
        this.b.setContentDescription(qo6.M0(2131747819, null));
        this.b.setOnClickListener(new t75(this, (byte) 16));
        v46 v46Var = this.s;
        if (v46Var != null && !this.y) {
            int b = v46Var.b();
            hmb hmbVar2 = this.r;
            if (b != 2) {
                i2 = 4;
            }
            hmbVar2.setVisibility(i2);
        }
        meVar.addView(this.d, tzg.d(-1, -2.0f, 48, 6.0f, 0.0f, 6.0f, 0.0f));
        meVar.addView(this.b, qy4.b());
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity != null) {
            launchActivity.j1.d.add(this);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hmb hmbVar;
        if (i == e38.O) {
            l0();
        } else if (i == e38.N && (hmbVar = this.r) != null) {
            hmbVar.e(false, true);
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.h;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f7));
        arrayList.add(new ssd(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.g7));
        arrayList.add(new ssd(this.h, 33554432, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.h7));
        arrayList.add(new ssd(this.h, 4, new Class[]{d66.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, ord.Ji));
        arrayList.add(new ssd(this.h, 4, new Class[]{d66.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.c7));
        arrayList.add(new ssd(this.h, 4, new Class[]{d66.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, ord.e7));
        arrayList.add(new ssd(this.h, 262148, new Class[]{d66.class}, new String[]{"statusTextView"}, (Drawable[]) null, (rsd) null, ord.h6));
        arrayList.add(new ssd(this.f, 0, new Class[]{cp5.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Li));
        arrayList.add(new ssd(this.f, 0, new Class[]{cp5.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Mi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int i;
        if (this.h == null) {
            return;
        }
        float f = this.a.f;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (f > 0.0f) {
            i = an.M(4.0f) + ((int) f);
        } else {
            i = 0;
        }
        wi0.i(this.h, this.K, this.L, currentActionBarHeight + i, 0);
        this.r.setPadding(0, a.getCurrentActionBarHeight() + this.K, 0, this.L);
    }

    public final void k0() {
        this.y = false;
        v46 v46Var = this.s;
        if (v46Var.h) {
            v46Var.h = false;
            v46Var.f();
        }
        this.s.E(null);
        this.h.setFastScrollVisible(true);
        this.h.setVerticalScrollBarEnabled(false);
        this.r.e(false, true);
        this.r.setStickerType(0);
        this.r.d.setText(qo6.M0(2131747792, null));
        this.r.e.setText("");
    }

    public final void l0() {
        ArrayList arrayList = new ArrayList(b03.r(this.currentAccount).e0);
        this.w = arrayList;
        Collections.sort(arrayList, new v43((byte) 27));
        hmb hmbVar = this.r;
        if (hmbVar != null) {
            hmbVar.e(false, true);
        }
        v46 v46Var = this.s;
        if (v46Var != null) {
            v46Var.f();
        }
    }

    public final void m0(int i, View view) {
        d66 d66Var;
        yz2 contact;
        boolean z = false;
        if (i == 0 && !this.y) {
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                String s = b03.r(this.currentAccount).s(0);
                intent.putExtra("android.intent.extra.TEXT", s);
                getParentActivity().startActivityForResult(Intent.createChooser(intent, s), 500);
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } else if ((view instanceof d66) && (contact = (d66Var = (d66) view).getContact()) != null) {
            cp5 cp5Var = (cp5) this.H.get(contact.b);
            if (cp5Var != null) {
                this.f.a(cp5Var);
            } else {
                cp5 cp5Var2 = new cp5(getParentActivity(), null, contact, true, this.resourceProvider);
                x46 x46Var = this.f;
                ArrayList arrayList = x46Var.c;
                y46 y46Var = x46Var.f;
                y46Var.I.add(cp5Var2);
                y46Var.H.put(cp5Var2.getKey(), cp5Var2);
                AnimatorSet animatorSet = x46Var.a;
                if (animatorSet != null) {
                    animatorSet.setupEndValues();
                    x46Var.a.cancel();
                }
                x46Var.b = false;
                AnimatorSet animatorSet2 = new AnimatorSet();
                x46Var.a = animatorSet2;
                animatorSet2.addListener(new jo4(x46Var, (byte) 15));
                x46Var.a.setInterpolator(d93.h);
                x46Var.a.setDuration(320L);
                arrayList.clear();
                arrayList.add(ObjectAnimator.ofFloat(cp5Var2, View.SCALE_X, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(cp5Var2, View.SCALE_Y, 0.75f, 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(cp5Var2, View.ALPHA, 0.0f, 1.0f));
                x46Var.addView(cp5Var2);
                y46Var.e.post(new m46(x46Var, (byte) 1));
                cp5Var2.setOnClickListener(this);
            }
            this.b.e(!this.I.isEmpty(), true);
            if (cp5Var == null) {
                z = true;
            }
            wk2 wk2Var = d66Var.e;
            if (wk2Var != null) {
                wk2Var.a(z, true);
            }
        }
    }

    public final void n0() {
        ArrayList arrayList = this.I;
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                yz2 contact = ((cp5) arrayList.get(i2)).getContact();
                if (sb.length() != 0) {
                    sb.append(';');
                }
                sb.append((String) contact.e.get(0));
                if (i2 == 0 && arrayList.size() == 1) {
                    i = contact.l;
                }
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", b03.r(this.currentAccount).s(i));
            getParentActivity().startActivityForResult(intent, 500);
        } catch (Exception e) {
            mk4.g(e, true);
        }
        finishFragment();
    }

    @Override
    public final void onClick(View view) {
        d66 d66Var;
        yz2 contact;
        cp5 cp5Var = (cp5) view;
        if (cp5Var.H) {
            this.J = null;
            this.f.a(cp5Var);
            this.b.e(!this.I.isEmpty(), true);
            int childCount = this.h.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.h.getChildAt(i);
                if ((childAt instanceof d66) && (contact = (d66Var = (d66) childAt).getContact()) != null) {
                    boolean containsKey = this.H.containsKey(contact.b);
                    wk2 wk2Var = d66Var.e;
                    if (wk2Var != null) {
                        wk2Var.a(containsKey, true);
                    }
                }
            }
            return;
        }
        cp5 cp5Var2 = this.J;
        if (cp5Var2 != null) {
            cp5Var2.a();
        }
        this.J = cp5Var;
        cp5Var.b();
    }

    @Override
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.O);
        e38.f(this.currentAccount).b(this, e38.N);
        l0();
        if (!mfe.h(this.currentAccount).L) {
            b03.r(this.currentAccount).l();
            mfe.h(this.currentAccount).L = true;
            mfe.h(this.currentAccount).u(false);
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, e38.O);
        e38.f(this.currentAccount).n(this, e38.N);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.K = i2;
        this.L = i4;
        j0();
        w46 w46Var = this.d;
        if (w46Var != null) {
            w46Var.setTranslationY(an.M(4.0f) + a.getCurrentActionBarHeight() + this.K);
        }
        qy4 qy4Var = this.b;
        if (qy4Var != null) {
            qy4Var.setTranslationY(-Math.max(this.L, this.M));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            oo9 oo9Var = this.h;
            if (oo9Var != null) {
                oo9Var.F1();
            }
            if (this.f != null) {
                for (int i = 0; i < this.f.getChildCount(); i++) {
                    View childAt = this.f.getChildAt(i);
                    if (childAt instanceof cp5) {
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void q(w9f w9fVar) {
        int i = w9fVar.a.f(8).d;
        this.M = i;
        qy4 qy4Var = this.b;
        if (qy4Var != null) {
            qy4Var.setTranslationY(-Math.max(this.L, i));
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
    public final void e0(float f, int i) {
    }
}

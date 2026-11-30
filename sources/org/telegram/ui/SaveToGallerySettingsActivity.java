package org.telegram.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
public class SaveToGallerySettingsActivity extends org.telegram.ui.ActionBar.e {
    public int a;
    public int addExceptionRow;
    public long b;
    public rv9 c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public ov9 n;
    public l99 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public final void Z(lnb lnbVar, int i) {
        for (int i2 = 0; i2 < lnbVar.getChildCount(); i2++) {
            View childAt = lnbVar.getChildAt(i2);
            if ((childAt instanceof m49) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                jrb M = nrb.M(i);
                kqb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                nrb.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final sv9 a0() {
        rv9 rv9Var = this.c;
        if (rv9Var != null) {
            return rv9Var;
        }
        return c1f.a(this.a);
    }

    public final void b0() {
        if (this.d) {
            return;
        }
        if (this.c != null) {
            LongSparseArray l = getUserConfig().l(this.a);
            rv9 rv9Var = this.c;
            l.put(rv9Var.d, rv9Var);
            getUserConfig().z(this.a, l);
            return;
        }
        c1f.f(this.a);
    }

    public final void c0() {
        ArrayList arrayList;
        String str;
        this.maxVideoSizeRow = -1;
        this.addExceptionRow = -1;
        this.deleteAllExceptionsRow = -1;
        boolean z = this.isPaused;
        ArrayList arrayList2 = this.s;
        if (!z && this.n != null) {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        } else {
            arrayList = null;
        }
        arrayList2.clear();
        if (this.c != null) {
            arrayList2.add(new pv9(9));
            arrayList2.add(new pv9(3));
        }
        arrayList2.add(new pv9(5, sc6.M0(2131745649, null)));
        this.e = arrayList2.size();
        arrayList2.add(new pv9(6));
        this.f = arrayList2.size();
        arrayList2.add(new pv9(6));
        if (this.c != null) {
            str = sc6.M0(2131745644, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = sc6.M0(2131745642, null);
            } else if (i == 4) {
                str = sc6.M0(2131745645, null);
            } else if (i == 2) {
                str = sc6.M0(2131745643, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new pv9(7, str));
        if (a0().b) {
            arrayList2.add(new pv9(5, sc6.M0(2131748414, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new pv9(8));
            this.h = arrayList2.size();
            arrayList2.add(new pv9(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new pv9(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new pv9((rv9) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new pv9(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new pv9(4));
            }
            arrayList2.add(new pv9(10));
        }
        ov9 ov9Var = this.n;
        if (ov9Var != null) {
            if (arrayList != null) {
                ov9Var.E(arrayList, arrayList2);
            } else {
                ov9Var.f();
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 12));
        if (this.c != null) {
            boolean z = this.d;
            vna vnaVar = this.simpleActionBar;
            if (z) {
                vnaVar.setTitle(sc6.M0(2131747614, null));
            } else {
                vnaVar.setTitle(sc6.M0(2131745647, null));
            }
        } else {
            int i2 = this.a;
            vna vnaVar2 = this.simpleActionBar;
            if (i2 == 1) {
                vnaVar2.setTitle(sc6.M0(2131745639, null));
            } else if (i2 == 2) {
                vnaVar2.setTitle(sc6.M0(2131745646, null));
            } else {
                vnaVar2.setTitle(sc6.M0(2131745648, null));
            }
        }
        l99 l99Var = new l99(context, null);
        this.r = l99Var;
        l99Var.u1();
        this.r.setSectionsDrawBackground(true);
        ic3 ic3Var = new ic3();
        ic3Var.n(400L);
        ic3Var.o(t43.h);
        ic3Var.C = false;
        ic3Var.m = false;
        this.r.setItemAnimator(ic3Var);
        this.r.setLayoutManager(new a66());
        l99 l99Var2 = this.r;
        ov9 ov9Var = new ov9(this);
        this.n = ov9Var;
        l99Var2.setAdapter(ov9Var);
        this.r.setOnItemClickListener(new nv9(this));
        this.r.setOnItemLongClickListener(new nv9(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(gqb.f(pqb.Fi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745663;
            }
            textView.setText(sc6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(gl.o());
            nrb.X(textView, pqb.Ji, null);
            frameLayout2.addView(textView, que.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new up8(this, (byte) 11));
            frameLayout.addView(frameLayout2, que.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        c0();
        return this.fragmentView;
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.r;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.a = getArguments().getInt("type");
        this.w = getUserConfig().l(this.a);
        long j = getArguments().getLong("dialog_id");
        this.b = j;
        if (j != 0) {
            rv9 rv9Var = (rv9) pdc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = rv9Var;
            if (rv9Var == null) {
                this.d = true;
                this.c = new sv9();
                tv9 a = c1f.a(this.a);
                rv9 rv9Var2 = this.c;
                rv9Var2.a = a.a;
                rv9Var2.b = a.b;
                rv9Var2.c = a.c;
                rv9Var2.d = this.b;
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        c0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

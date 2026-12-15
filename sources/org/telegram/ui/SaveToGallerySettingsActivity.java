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
    public f2a c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public c2a n;
    public dg9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public static int a0(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        return saveToGallerySettingsActivity.currentAccount;
    }

    public static int b0(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        return saveToGallerySettingsActivity.currentAccount;
    }

    public final void c0(avb avbVar, int i) {
        for (int i2 = 0; i2 < avbVar.getChildCount(); i2++) {
            View childAt = avbVar.getChildAt(i2);
            if ((childAt instanceof gb9) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                azb M = ezb.M(i);
                yxb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                ezb.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            bva bvaVar = this.simpleActionBar;
            if (z) {
                bvaVar.setTitle(hi6.M0(2131747537, null));
            } else {
                bvaVar.setTitle(hi6.M0(2131745567, null));
            }
        } else {
            int i2 = this.a;
            bva bvaVar2 = this.simpleActionBar;
            if (i2 == 1) {
                bvaVar2.setTitle(hi6.M0(2131745559, null));
            } else if (i2 == 2) {
                bvaVar2.setTitle(hi6.M0(2131745566, null));
            } else {
                bvaVar2.setTitle(hi6.M0(2131745568, null));
            }
        }
        dg9 dg9Var = new dg9(context, null);
        this.r = dg9Var;
        dg9Var.y1();
        this.r.setSectionsDrawBackground(true);
        ve3 ve3Var = new ve3();
        ve3Var.n(400L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.r.setItemAnimator(ve3Var);
        this.r.setLayoutManager(new nb6());
        dg9 dg9Var2 = this.r;
        c2a c2aVar = new c2a(this);
        this.n = c2aVar;
        dg9Var2.setAdapter(c2aVar);
        this.r.setOnItemClickListener(new b2a(this));
        this.r.setOnItemLongClickListener(new b2a(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(uxb.f(cyb.xi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745583;
            }
            textView.setText(hi6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(bm.o());
            ezb.X(textView, cyb.Bi, null);
            frameLayout2.addView(textView, h3f.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new pu8(this, (byte) 14));
            frameLayout.addView(frameLayout2, h3f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        f0();
        return this.fragmentView;
    }

    public final g2a d0() {
        f2a f2aVar = this.c;
        if (f2aVar != null) {
            return f2aVar;
        }
        return p9f.a(this.a);
    }

    public final void e0() {
        if (this.d) {
            return;
        }
        if (this.c != null) {
            LongSparseArray l = getUserConfig().l(this.a);
            f2a f2aVar = this.c;
            l.put(f2aVar.d, f2aVar);
            getUserConfig().z(this.a, l);
            return;
        }
        p9f.f(this.a);
    }

    public final void f0() {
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
            arrayList2.add(new d2a(9));
            arrayList2.add(new d2a(3));
        }
        arrayList2.add(new d2a(5, hi6.M0(2131745569, null)));
        this.e = arrayList2.size();
        arrayList2.add(new d2a(6));
        this.f = arrayList2.size();
        arrayList2.add(new d2a(6));
        if (this.c != null) {
            str = hi6.M0(2131745564, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = hi6.M0(2131745562, null);
            } else if (i == 4) {
                str = hi6.M0(2131745565, null);
            } else if (i == 2) {
                str = hi6.M0(2131745563, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new d2a(7, str));
        if (d0().b) {
            arrayList2.add(new d2a(5, hi6.M0(2131748386, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new d2a(8));
            this.h = arrayList2.size();
            arrayList2.add(new d2a(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new d2a(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new d2a((f2a) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new d2a(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new d2a(4));
            }
            arrayList2.add(new d2a(10));
        }
        c2a c2aVar = this.n;
        if (c2aVar != null) {
            if (arrayList != null) {
                c2aVar.E(arrayList, arrayList2);
            } else {
                c2aVar.f();
            }
        }
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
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
            f2a f2aVar = (f2a) dlc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = f2aVar;
            if (f2aVar == null) {
                this.d = true;
                this.c = new g2a();
                h2a a = p9f.a(this.a);
                f2a f2aVar2 = this.c;
                f2aVar2.a = a.a;
                f2aVar2.b = a.b;
                f2aVar2.c = a.c;
                f2aVar2.d = this.b;
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        f0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

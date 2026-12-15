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
    public g2a c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public d2a n;
    public eg9 r;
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

    public final void c0(cvb cvbVar, int i) {
        for (int i2 = 0; i2 < cvbVar.getChildCount(); i2++) {
            View childAt = cvbVar.getChildAt(i2);
            if ((childAt instanceof hb9) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                czb M = gzb.M(i);
                ayb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                gzb.j(childAt, background, M, null, resourceProvider);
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            cva cvaVar = this.simpleActionBar;
            if (z) {
                cvaVar.setTitle(ii6.M0(2131747537, null));
            } else {
                cvaVar.setTitle(ii6.M0(2131745567, null));
            }
        } else {
            int i2 = this.a;
            cva cvaVar2 = this.simpleActionBar;
            if (i2 == 1) {
                cvaVar2.setTitle(ii6.M0(2131745559, null));
            } else if (i2 == 2) {
                cvaVar2.setTitle(ii6.M0(2131745566, null));
            } else {
                cvaVar2.setTitle(ii6.M0(2131745568, null));
            }
        }
        eg9 eg9Var = new eg9(context, null);
        this.r = eg9Var;
        eg9Var.y1();
        this.r.setSectionsDrawBackground(true);
        ve3 ve3Var = new ve3();
        ve3Var.n(400L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.r.setItemAnimator(ve3Var);
        this.r.setLayoutManager(new ob6());
        eg9 eg9Var2 = this.r;
        d2a d2aVar = new d2a(this);
        this.n = d2aVar;
        eg9Var2.setAdapter(d2aVar);
        this.r.setOnItemClickListener(new c2a(this));
        this.r.setOnItemLongClickListener(new c2a(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(wxb.f(eyb.xi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745583;
            }
            textView.setText(ii6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(bm.o());
            gzb.X(textView, eyb.Bi, null);
            frameLayout2.addView(textView, j3f.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new qu8(this, (byte) 14));
            frameLayout.addView(frameLayout2, j3f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        f0();
        return this.fragmentView;
    }

    public final h2a d0() {
        g2a g2aVar = this.c;
        if (g2aVar != null) {
            return g2aVar;
        }
        return r9f.a(this.a);
    }

    public final void e0() {
        if (this.d) {
            return;
        }
        if (this.c != null) {
            LongSparseArray l = getUserConfig().l(this.a);
            g2a g2aVar = this.c;
            l.put(g2aVar.d, g2aVar);
            getUserConfig().z(this.a, l);
            return;
        }
        r9f.f(this.a);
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
            arrayList2.add(new e2a(9));
            arrayList2.add(new e2a(3));
        }
        arrayList2.add(new e2a(5, ii6.M0(2131745569, null)));
        this.e = arrayList2.size();
        arrayList2.add(new e2a(6));
        this.f = arrayList2.size();
        arrayList2.add(new e2a(6));
        if (this.c != null) {
            str = ii6.M0(2131745564, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = ii6.M0(2131745562, null);
            } else if (i == 4) {
                str = ii6.M0(2131745565, null);
            } else if (i == 2) {
                str = ii6.M0(2131745563, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new e2a(7, str));
        if (d0().b) {
            arrayList2.add(new e2a(5, ii6.M0(2131748386, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new e2a(8));
            this.h = arrayList2.size();
            arrayList2.add(new e2a(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new e2a(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new e2a((g2a) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new e2a(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new e2a(4));
            }
            arrayList2.add(new e2a(10));
        }
        d2a d2aVar = this.n;
        if (d2aVar != null) {
            if (arrayList != null) {
                d2aVar.E(arrayList, arrayList2);
            } else {
                d2aVar.f();
            }
        }
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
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
            g2a g2aVar = (g2a) glc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = g2aVar;
            if (g2aVar == null) {
                this.d = true;
                this.c = new h2a();
                i2a a = r9f.a(this.a);
                g2a g2aVar2 = this.c;
                g2aVar2.a = a.a;
                g2aVar2.b = a.b;
                g2aVar2.c = a.c;
                g2aVar2.d = this.b;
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

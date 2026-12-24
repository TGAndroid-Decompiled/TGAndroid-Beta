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
    public b4a c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public y3a n;
    public bi9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public static int Z(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        return saveToGallerySettingsActivity.currentAccount;
    }

    public static int a0(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        return saveToGallerySettingsActivity.currentAccount;
    }

    public final void b0(kxb kxbVar, int i) {
        for (int i2 = 0; i2 < kxbVar.getChildCount(); i2++) {
            View childAt = kxbVar.getChildAt(i2);
            if ((childAt instanceof fd9) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                n1c M = r1c.M(i);
                k0c resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                r1c.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final c4a c0() {
        b4a b4aVar = this.c;
        if (b4aVar != null) {
            return b4aVar;
        }
        return zcf.a(this.a);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 12));
        if (this.c != null) {
            boolean z = this.d;
            dxa dxaVar = this.simpleActionBar;
            if (z) {
                dxaVar.setTitle(wi6.M0(2131747488, null));
            } else {
                dxaVar.setTitle(wi6.M0(2131745517, null));
            }
        } else {
            int i2 = this.a;
            dxa dxaVar2 = this.simpleActionBar;
            if (i2 == 1) {
                dxaVar2.setTitle(wi6.M0(2131745509, null));
            } else if (i2 == 2) {
                dxaVar2.setTitle(wi6.M0(2131745516, null));
            } else {
                dxaVar2.setTitle(wi6.M0(2131745518, null));
            }
        }
        bi9 bi9Var = new bi9(context, null);
        this.r = bi9Var;
        bi9Var.z1();
        this.r.setSectionsDrawBackground(true);
        qe3 qe3Var = new qe3();
        qe3Var.n(400L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.r.setItemAnimator(qe3Var);
        this.r.setLayoutManager(new cc6());
        bi9 bi9Var2 = this.r;
        y3a y3aVar = new y3a(this);
        this.n = y3aVar;
        bi9Var2.setAdapter(y3aVar);
        this.r.setOnItemClickListener(new x3a(this));
        this.r.setOnItemLongClickListener(new x3a(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(g0c.f(p0c.xi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745533;
            }
            textView.setText(wi6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(bm.o());
            r1c.X(textView, p0c.Bi, null);
            frameLayout2.addView(textView, o6f.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new aw8(this, (byte) 15));
            frameLayout.addView(frameLayout2, o6f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        e0();
        return this.fragmentView;
    }

    public final void d0() {
        if (this.d) {
            return;
        }
        if (this.c != null) {
            LongSparseArray l = getUserConfig().l(this.a);
            b4a b4aVar = this.c;
            l.put(b4aVar.d, b4aVar);
            getUserConfig().z(this.a, l);
            return;
        }
        zcf.f(this.a);
    }

    public final void e0() {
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
            arrayList2.add(new z3a(9));
            arrayList2.add(new z3a(3));
        }
        arrayList2.add(new z3a(5, wi6.M0(2131745519, null)));
        this.e = arrayList2.size();
        arrayList2.add(new z3a(6));
        this.f = arrayList2.size();
        arrayList2.add(new z3a(6));
        if (this.c != null) {
            str = wi6.M0(2131745514, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = wi6.M0(2131745512, null);
            } else if (i == 4) {
                str = wi6.M0(2131745515, null);
            } else if (i == 2) {
                str = wi6.M0(2131745513, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new z3a(7, str));
        if (c0().b) {
            arrayList2.add(new z3a(5, wi6.M0(2131748337, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new z3a(8));
            this.h = arrayList2.size();
            arrayList2.add(new z3a(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new z3a(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new z3a((b4a) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new z3a(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new z3a(4));
            }
            arrayList2.add(new z3a(10));
        }
        y3a y3aVar = this.n;
        if (y3aVar != null) {
            if (arrayList != null) {
                y3aVar.E(arrayList, arrayList2);
            } else {
                y3aVar.f();
            }
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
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
            b4a b4aVar = (b4a) znc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = b4aVar;
            if (b4aVar == null) {
                this.d = true;
                this.c = new c4a();
                d4a a = zcf.a(this.a);
                b4a b4aVar2 = this.c;
                b4aVar2.a = a.a;
                b4aVar2.b = a.b;
                b4aVar2.c = a.c;
                b4aVar2.d = this.b;
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        e0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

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
    public ry9 c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public oy9 n;
    public lc9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public final void b0(tqb tqbVar, int i) {
        for (int i2 = 0; i2 < tqbVar.getChildCount(); i2++) {
            View childAt = tqbVar.getChildAt(i2);
            if ((childAt instanceof n79) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                qub M = uub.M(i);
                rtb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                uub.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final sy9 c0() {
        ry9 ry9Var = this.c;
        if (ry9Var != null) {
            return ry9Var;
        }
        return z4f.a(this.a);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new de0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            ara araVar = this.simpleActionBar;
            if (z) {
                araVar.setTitle(of6.M0(2131747609, null));
            } else {
                araVar.setTitle(of6.M0(2131745642, null));
            }
        } else {
            int i2 = this.a;
            ara araVar2 = this.simpleActionBar;
            if (i2 == 1) {
                araVar2.setTitle(of6.M0(2131745634, null));
            } else if (i2 == 2) {
                araVar2.setTitle(of6.M0(2131745641, null));
            } else {
                araVar2.setTitle(of6.M0(2131745643, null));
            }
        }
        lc9 lc9Var = new lc9(context, null);
        this.r = lc9Var;
        lc9Var.y1();
        this.r.setSectionsDrawBackground(true);
        yd3 yd3Var = new yd3();
        yd3Var.n(400L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.r.setItemAnimator(yd3Var);
        this.r.setLayoutManager(new u86());
        lc9 lc9Var2 = this.r;
        oy9 oy9Var = new oy9(this);
        this.n = oy9Var;
        lc9Var2.setAdapter(oy9Var);
        this.r.setOnItemClickListener(new ny9(this));
        this.r.setOnItemLongClickListener(new ny9(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(ntb.f(wtb.Fi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745658;
            }
            textView.setText(of6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(ol.o());
            uub.X(textView, wtb.Ji, null);
            frameLayout2.addView(textView, sye.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new ws8(this, (byte) 11));
            frameLayout.addView(frameLayout2, sye.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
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
            ry9 ry9Var = this.c;
            l.put(ry9Var.d, ry9Var);
            getUserConfig().z(this.a, l);
            return;
        }
        z4f.f(this.a);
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
            arrayList2.add(new py9(9));
            arrayList2.add(new py9(3));
        }
        arrayList2.add(new py9(5, of6.M0(2131745644, null)));
        this.e = arrayList2.size();
        arrayList2.add(new py9(6));
        this.f = arrayList2.size();
        arrayList2.add(new py9(6));
        if (this.c != null) {
            str = of6.M0(2131745639, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = of6.M0(2131745637, null);
            } else if (i == 4) {
                str = of6.M0(2131745640, null);
            } else if (i == 2) {
                str = of6.M0(2131745638, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new py9(7, str));
        if (c0().b) {
            arrayList2.add(new py9(5, of6.M0(2131748411, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new py9(8));
            this.h = arrayList2.size();
            arrayList2.add(new py9(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new py9(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new py9((ry9) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new py9(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new py9(4));
            }
            arrayList2.add(new py9(10));
        }
        oy9 oy9Var = this.n;
        if (oy9Var != null) {
            if (arrayList != null) {
                oy9Var.E(arrayList, arrayList2);
            } else {
                oy9Var.f();
            }
        }
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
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
            ry9 ry9Var = (ry9) xgc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = ry9Var;
            if (ry9Var == null) {
                this.d = true;
                this.c = new sy9();
                ty9 a = z4f.a(this.a);
                ry9 ry9Var2 = this.c;
                ry9Var2.a = a.a;
                ry9Var2.b = a.b;
                ry9Var2.c = a.c;
                ry9Var2.d = this.b;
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

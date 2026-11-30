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
    public zw9 c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public ww9 n;
    public ra9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public final void a0(tob tobVar, int i) {
        for (int i2 = 0; i2 < tobVar.getChildCount(); i2++) {
            View childAt = tobVar.getChildAt(i2);
            if ((childAt instanceof s59) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                rsb M = vsb.M(i);
                trb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                vsb.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final ax9 b0() {
        zw9 zw9Var = this.c;
        if (zw9Var != null) {
            return zw9Var;
        }
        return y2f.a(this.a);
    }

    public final void c0() {
        if (this.d) {
            return;
        }
        if (this.c != null) {
            LongSparseArray l = getUserConfig().l(this.a);
            zw9 zw9Var = this.c;
            l.put(zw9Var.d, zw9Var);
            getUserConfig().z(this.a, l);
            return;
        }
        y2f.f(this.a);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 12));
        if (this.c != null) {
            boolean z = this.d;
            cpa cpaVar = this.simpleActionBar;
            if (z) {
                cpaVar.setTitle(xd6.M0(2131747614, null));
            } else {
                cpaVar.setTitle(xd6.M0(2131745647, null));
            }
        } else {
            int i2 = this.a;
            cpa cpaVar2 = this.simpleActionBar;
            if (i2 == 1) {
                cpaVar2.setTitle(xd6.M0(2131745639, null));
            } else if (i2 == 2) {
                cpaVar2.setTitle(xd6.M0(2131745646, null));
            } else {
                cpaVar2.setTitle(xd6.M0(2131745648, null));
            }
        }
        ra9 ra9Var = new ra9(context, null);
        this.r = ra9Var;
        ra9Var.u1();
        this.r.setSectionsDrawBackground(true);
        lc3 lc3Var = new lc3();
        lc3Var.n(400L);
        lc3Var.o(v43.h);
        lc3Var.C = false;
        lc3Var.m = false;
        this.r.setItemAnimator(lc3Var);
        this.r.setLayoutManager(new e76());
        ra9 ra9Var2 = this.r;
        ww9 ww9Var = new ww9(this);
        this.n = ww9Var;
        ra9Var2.setAdapter(ww9Var);
        this.r.setOnItemClickListener(new vw9(this));
        this.r.setOnItemLongClickListener(new vw9(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(prb.f(xrb.Fi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745663;
            }
            textView.setText(xd6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(hl.o());
            vsb.X(textView, xrb.Ji, null);
            frameLayout2.addView(textView, rwe.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new cr8(this, (byte) 11));
            frameLayout.addView(frameLayout2, rwe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        d0();
        return this.fragmentView;
    }

    public final void d0() {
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
            arrayList2.add(new xw9(9));
            arrayList2.add(new xw9(3));
        }
        arrayList2.add(new xw9(5, xd6.M0(2131745649, null)));
        this.e = arrayList2.size();
        arrayList2.add(new xw9(6));
        this.f = arrayList2.size();
        arrayList2.add(new xw9(6));
        if (this.c != null) {
            str = xd6.M0(2131745644, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = xd6.M0(2131745642, null);
            } else if (i == 4) {
                str = xd6.M0(2131745645, null);
            } else if (i == 2) {
                str = xd6.M0(2131745643, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new xw9(7, str));
        if (b0().b) {
            arrayList2.add(new xw9(5, xd6.M0(2131748414, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new xw9(8));
            this.h = arrayList2.size();
            arrayList2.add(new xw9(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new xw9(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new xw9((zw9) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new xw9(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new xw9(4));
            }
            arrayList2.add(new xw9(10));
        }
        ww9 ww9Var = this.n;
        if (ww9Var != null) {
            if (arrayList != null) {
                ww9Var.E(arrayList, arrayList2);
            } else {
                ww9Var.f();
            }
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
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
            zw9 zw9Var = (zw9) wec.h(this.currentAccount).l(this.a).get(this.b);
            this.c = zw9Var;
            if (zw9Var == null) {
                this.d = true;
                this.c = new ax9();
                bx9 a = y2f.a(this.a);
                zw9 zw9Var2 = this.c;
                zw9Var2.a = a.a;
                zw9Var2.b = a.b;
                zw9Var2.c = a.c;
                zw9Var2.d = this.b;
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        d0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

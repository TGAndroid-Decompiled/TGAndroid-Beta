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
    public by9 c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public yx9 n;
    public tb9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    public final void a0(zpb zpbVar, int i) {
        for (int i2 = 0; i2 < zpbVar.getChildCount(); i2++) {
            View childAt = zpbVar.getChildAt(i2);
            if ((childAt instanceof u69) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                wtb M = aub.M(i);
                ysb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                aub.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final cy9 b0() {
        by9 by9Var = this.c;
        if (by9Var != null) {
            return by9Var;
        }
        return b4f.a(this.a);
    }

    public final void c0() {
        if (this.d) {
            return;
        }
        if (this.c != null) {
            LongSparseArray l = getUserConfig().l(this.a);
            by9 by9Var = this.c;
            l.put(by9Var.d, by9Var);
            getUserConfig().z(this.a, l);
            return;
        }
        b4f.f(this.a);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            kqa kqaVar = this.simpleActionBar;
            if (z) {
                kqaVar.setTitle(ve6.M0(2131747614, null));
            } else {
                kqaVar.setTitle(ve6.M0(2131745647, null));
            }
        } else {
            int i2 = this.a;
            kqa kqaVar2 = this.simpleActionBar;
            if (i2 == 1) {
                kqaVar2.setTitle(ve6.M0(2131745639, null));
            } else if (i2 == 2) {
                kqaVar2.setTitle(ve6.M0(2131745646, null));
            } else {
                kqaVar2.setTitle(ve6.M0(2131745648, null));
            }
        }
        tb9 tb9Var = new tb9(context, null);
        this.r = tb9Var;
        tb9Var.x1();
        this.r.setSectionsDrawBackground(true);
        fd3 fd3Var = new fd3();
        fd3Var.n(400L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        this.r.setItemAnimator(fd3Var);
        this.r.setLayoutManager(new b86());
        tb9 tb9Var2 = this.r;
        yx9 yx9Var = new yx9(this);
        this.n = yx9Var;
        tb9Var2.setAdapter(yx9Var);
        this.r.setOnItemClickListener(new xx9(this));
        this.r.setOnItemLongClickListener(new xx9(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(usb.f(ctb.Fi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745663;
            }
            textView.setText(ve6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(gl.o());
            aub.X(textView, ctb.Ji, null);
            frameLayout2.addView(textView, uxe.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new gs8(this, (byte) 11));
            frameLayout.addView(frameLayout2, uxe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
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
            arrayList2.add(new zx9(9));
            arrayList2.add(new zx9(3));
        }
        arrayList2.add(new zx9(5, ve6.M0(2131745649, null)));
        this.e = arrayList2.size();
        arrayList2.add(new zx9(6));
        this.f = arrayList2.size();
        arrayList2.add(new zx9(6));
        if (this.c != null) {
            str = ve6.M0(2131745644, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = ve6.M0(2131745642, null);
            } else if (i == 4) {
                str = ve6.M0(2131745645, null);
            } else if (i == 2) {
                str = ve6.M0(2131745643, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new zx9(7, str));
        if (b0().b) {
            arrayList2.add(new zx9(5, ve6.M0(2131748414, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new zx9(8));
            this.h = arrayList2.size();
            arrayList2.add(new zx9(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new zx9(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new zx9((by9) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new zx9(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new zx9(4));
            }
            arrayList2.add(new zx9(10));
        }
        yx9 yx9Var = this.n;
        if (yx9Var != null) {
            if (arrayList != null) {
                yx9Var.E(arrayList, arrayList2);
            } else {
                yx9Var.f();
            }
        }
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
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
            by9 by9Var = (by9) bgc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = by9Var;
            if (by9Var == null) {
                this.d = true;
                this.c = new cy9();
                dy9 a = b4f.a(this.a);
                by9 by9Var2 = this.c;
                by9Var2.a = a.a;
                by9Var2.b = a.b;
                by9Var2.c = a.c;
                by9Var2.d = this.b;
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

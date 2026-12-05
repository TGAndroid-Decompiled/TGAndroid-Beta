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
    public zz9 c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public wz9 n;
    public td9 r;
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

    public final void b0(hsb hsbVar, int i) {
        for (int i2 = 0; i2 < hsbVar.getChildCount(); i2++) {
            View childAt = hsbVar.getChildAt(i2);
            if ((childAt instanceof x89) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                fwb M = jwb.M(i);
                hvb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                jwb.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final a0a c0() {
        zz9 zz9Var = this.c;
        if (zz9Var != null) {
            return zz9Var;
        }
        return u6f.a(this.a);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            nsa nsaVar = this.simpleActionBar;
            if (z) {
                nsaVar.setTitle(ag6.M0(2131747569, null));
            } else {
                nsaVar.setTitle(ag6.M0(2131745599, null));
            }
        } else {
            int i2 = this.a;
            nsa nsaVar2 = this.simpleActionBar;
            if (i2 == 1) {
                nsaVar2.setTitle(ag6.M0(2131745591, null));
            } else if (i2 == 2) {
                nsaVar2.setTitle(ag6.M0(2131745598, null));
            } else {
                nsaVar2.setTitle(ag6.M0(2131745600, null));
            }
        }
        td9 td9Var = new td9(context, null);
        this.r = td9Var;
        td9Var.x1();
        this.r.setSectionsDrawBackground(true);
        yd3 yd3Var = new yd3();
        yd3Var.n(400L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.r.setItemAnimator(yd3Var);
        this.r.setLayoutManager(new g96());
        td9 td9Var2 = this.r;
        wz9 wz9Var = new wz9(this);
        this.n = wz9Var;
        td9Var2.setAdapter(wz9Var);
        this.r.setOnItemClickListener(new vz9(this));
        this.r.setOnItemLongClickListener(new vz9(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(dvb.f(lvb.Fi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745615;
            }
            textView.setText(ag6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(pl.o());
            jwb.X(textView, lvb.Ji, null);
            frameLayout2.addView(textView, j0f.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new au8(this, (byte) 12));
            frameLayout.addView(frameLayout2, j0f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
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
            zz9 zz9Var = this.c;
            l.put(zz9Var.d, zz9Var);
            getUserConfig().z(this.a, l);
            return;
        }
        u6f.f(this.a);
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
            arrayList2.add(new xz9(9));
            arrayList2.add(new xz9(3));
        }
        arrayList2.add(new xz9(5, ag6.M0(2131745601, null)));
        this.e = arrayList2.size();
        arrayList2.add(new xz9(6));
        this.f = arrayList2.size();
        arrayList2.add(new xz9(6));
        if (this.c != null) {
            str = ag6.M0(2131745596, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = ag6.M0(2131745594, null);
            } else if (i == 4) {
                str = ag6.M0(2131745597, null);
            } else if (i == 2) {
                str = ag6.M0(2131745595, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new xz9(7, str));
        if (c0().b) {
            arrayList2.add(new xz9(5, ag6.M0(2131748411, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new xz9(8));
            this.h = arrayList2.size();
            arrayList2.add(new xz9(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new xz9(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new xz9((zz9) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new xz9(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new xz9(4));
            }
            arrayList2.add(new xz9(10));
        }
        wz9 wz9Var = this.n;
        if (wz9Var != null) {
            if (arrayList != null) {
                wz9Var.E(arrayList, arrayList2);
            } else {
                wz9Var.f();
            }
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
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
            zz9 zz9Var = (zz9) nic.h(this.currentAccount).l(this.a).get(this.b);
            this.c = zz9Var;
            if (zz9Var == null) {
                this.d = true;
                this.c = new a0a();
                b0a a = u6f.a(this.a);
                zz9 zz9Var2 = this.c;
                zz9Var2.a = a.a;
                zz9Var2.b = a.b;
                zz9Var2.c = a.c;
                zz9Var2.d = this.b;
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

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
    public kba c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public hba n;
    public uo9 r;
    public final ArrayList s;
    public LongSparseArray w;

    public SaveToGallerySettingsActivity(Bundle bundle) {
        super(bundle);
        this.s = new ArrayList();
        this.w = new LongSparseArray();
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 12));
        if (this.c != null) {
            boolean z = this.d;
            v4b v4bVar = this.simpleActionBar;
            if (z) {
                v4bVar.setTitle(xo6.M0(2131747457, null));
            } else {
                v4bVar.setTitle(xo6.M0(2131745486, null));
            }
        } else {
            int i2 = this.a;
            v4b v4bVar2 = this.simpleActionBar;
            if (i2 == 1) {
                v4bVar2.setTitle(xo6.M0(2131745478, null));
            } else if (i2 == 2) {
                v4bVar2.setTitle(xo6.M0(2131745485, null));
            } else {
                v4bVar2.setTitle(xo6.M0(2131745487, null));
            }
        }
        uo9 uo9Var = new uo9(context, null);
        this.r = uo9Var;
        uo9Var.z1();
        this.r.setSectionsDrawBackground(true);
        th3 th3Var = new th3();
        th3Var.n(400L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        this.r.setItemAnimator(th3Var);
        this.r.setLayoutManager(new di6());
        uo9 uo9Var2 = this.r;
        hba hbaVar = new hba(this);
        this.n = hbaVar;
        uo9Var2.setAdapter(hbaVar);
        this.r.setOnItemClickListener(new gba(this));
        this.r.setOnItemLongClickListener(new gba(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(d8c.f(l8c.xi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745502;
            }
            textView.setText(xo6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(cn.o());
            n9c.X(textView, l8c.Bi, null);
            frameLayout2.addView(textView, mgf.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new h29(this, (byte) 16));
            frameLayout.addView(frameLayout2, mgf.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        l0();
        return this.fragmentView;
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.r;
    }

    public final void i0(g5c g5cVar, int i) {
        for (int i2 = 0; i2 < g5cVar.getChildCount(); i2++) {
            View childAt = g5cVar.getChildAt(i2);
            if ((childAt instanceof yj9) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                j9c M = n9c.M(i);
                h8c resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                n9c.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final lba j0() {
        kba kbaVar = this.c;
        if (kbaVar != null) {
            return kbaVar;
        }
        return xmf.a(this.a);
    }

    public final void k0() {
        if (this.d) {
            return;
        }
        if (this.c != null) {
            LongSparseArray l = getUserConfig().l(this.a);
            kba kbaVar = this.c;
            l.put(kbaVar.d, kbaVar);
            getUserConfig().z(this.a, l);
            return;
        }
        xmf.f(this.a);
    }

    public final void l0() {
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
            arrayList2.add(new iba(9));
            arrayList2.add(new iba(3));
        }
        arrayList2.add(new iba(5, xo6.M0(2131745488, null)));
        this.e = arrayList2.size();
        arrayList2.add(new iba(6));
        this.f = arrayList2.size();
        arrayList2.add(new iba(6));
        if (this.c != null) {
            str = xo6.M0(2131745483, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = xo6.M0(2131745481, null);
            } else if (i == 4) {
                str = xo6.M0(2131745484, null);
            } else if (i == 2) {
                str = xo6.M0(2131745482, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new iba(7, str));
        if (j0().b) {
            arrayList2.add(new iba(5, xo6.M0(2131748304, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new iba(8));
            this.h = arrayList2.size();
            arrayList2.add(new iba(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new iba(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new iba((kba) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new iba(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new iba(4));
            }
            arrayList2.add(new iba(10));
        }
        hba hbaVar = this.n;
        if (hbaVar != null) {
            if (arrayList != null) {
                hbaVar.E(arrayList, arrayList2);
            } else {
                hbaVar.f();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.a = getArguments().getInt("type");
        this.w = getUserConfig().l(this.a);
        long j = getArguments().getLong("dialog_id");
        this.b = j;
        if (j != 0) {
            kba kbaVar = (kba) hwc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = kbaVar;
            if (kbaVar == null) {
                this.d = true;
                this.c = new lba();
                mba a = xmf.a(this.a);
                kba kbaVar2 = this.c;
                kbaVar2.a = a.a;
                kbaVar2.b = a.b;
                kbaVar2.c = a.c;
                kbaVar2.d = this.b;
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        l0();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

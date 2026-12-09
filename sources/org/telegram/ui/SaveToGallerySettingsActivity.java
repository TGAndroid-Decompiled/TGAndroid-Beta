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
    public f1a c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public c1a n;
    public hf9 r;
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

    public final void b0(ktb ktbVar, int i) {
        for (int i2 = 0; i2 < ktbVar.getChildCount(); i2++) {
            View childAt = ktbVar.getChildAt(i2);
            if ((childAt instanceof la9) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                hxb M = lxb.M(i);
                iwb resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                lxb.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    public final g1a c0() {
        f1a f1aVar = this.c;
        if (f1aVar != null) {
            return f1aVar;
        }
        return t7f.a(this.a);
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new oe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 11));
        if (this.c != null) {
            boolean z = this.d;
            xta xtaVar = this.simpleActionBar;
            if (z) {
                xtaVar.setTitle(kh6.M0(2131747561, null));
            } else {
                xtaVar.setTitle(kh6.M0(2131745591, null));
            }
        } else {
            int i2 = this.a;
            xta xtaVar2 = this.simpleActionBar;
            if (i2 == 1) {
                xtaVar2.setTitle(kh6.M0(2131745583, null));
            } else if (i2 == 2) {
                xtaVar2.setTitle(kh6.M0(2131745590, null));
            } else {
                xtaVar2.setTitle(kh6.M0(2131745592, null));
            }
        }
        hf9 hf9Var = new hf9(context, null);
        this.r = hf9Var;
        hf9Var.y1();
        this.r.setSectionsDrawBackground(true);
        je3 je3Var = new je3();
        je3Var.n(400L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        this.r.setItemAnimator(je3Var);
        this.r.setLayoutManager(new ra6());
        hf9 hf9Var2 = this.r;
        c1a c1aVar = new c1a(this);
        this.n = c1aVar;
        hf9Var2.setAdapter(c1aVar);
        this.r.setOnItemClickListener(new b1a(this));
        this.r.setOnItemLongClickListener(new b1a(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(ewb.f(nwb.Di, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745607;
            }
            textView.setText(kh6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(bm.o());
            lxb.X(textView, nwb.Hi, null);
            frameLayout2.addView(textView, k1f.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new zt8(this, (byte) 14));
            frameLayout.addView(frameLayout2, k1f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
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
            f1a f1aVar = this.c;
            l.put(f1aVar.d, f1aVar);
            getUserConfig().z(this.a, l);
            return;
        }
        t7f.f(this.a);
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
            arrayList2.add(new d1a(9));
            arrayList2.add(new d1a(3));
        }
        arrayList2.add(new d1a(5, kh6.M0(2131745593, null)));
        this.e = arrayList2.size();
        arrayList2.add(new d1a(6));
        this.f = arrayList2.size();
        arrayList2.add(new d1a(6));
        if (this.c != null) {
            str = kh6.M0(2131745588, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = kh6.M0(2131745586, null);
            } else if (i == 4) {
                str = kh6.M0(2131745589, null);
            } else if (i == 2) {
                str = kh6.M0(2131745587, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new d1a(7, str));
        if (c0().b) {
            arrayList2.add(new d1a(5, kh6.M0(2131748403, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new d1a(8));
            this.h = arrayList2.size();
            arrayList2.add(new d1a(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new d1a(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new d1a((f1a) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new d1a(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new d1a(4));
            }
            arrayList2.add(new d1a(10));
        }
        c1a c1aVar = this.n;
        if (c1aVar != null) {
            if (arrayList != null) {
                c1aVar.E(arrayList, arrayList2);
            } else {
                c1aVar.f();
            }
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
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
            f1a f1aVar = (f1a) njc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = f1aVar;
            if (f1aVar == null) {
                this.d = true;
                this.c = new g1a();
                h1a a = t7f.a(this.a);
                f1a f1aVar2 = this.c;
                f1aVar2.a = a.a;
                f1aVar2.b = a.b;
                f1aVar2.c = a.c;
                f1aVar2.d = this.b;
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

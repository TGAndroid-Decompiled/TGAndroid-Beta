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
    public w9a c;
    public boolean d;
    public int deleteAllExceptionsRow;
    public int e;
    public int f;
    public int h;
    public int maxVideoSizeRow;
    public t9a n;
    public bn9 r;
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
        this.simpleActionBar.setBackButtonDrawable(new af0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 12));
        if (this.c != null) {
            boolean z = this.d;
            z2b z2bVar = this.simpleActionBar;
            if (z) {
                z2bVar.setTitle(on6.M0(2131747501, null));
            } else {
                z2bVar.setTitle(on6.M0(2131745531, null));
            }
        } else {
            int i2 = this.a;
            z2b z2bVar2 = this.simpleActionBar;
            if (i2 == 1) {
                z2bVar2.setTitle(on6.M0(2131745523, null));
            } else if (i2 == 2) {
                z2bVar2.setTitle(on6.M0(2131745530, null));
            } else {
                z2bVar2.setTitle(on6.M0(2131745532, null));
            }
        }
        bn9 bn9Var = new bn9(context, null);
        this.r = bn9Var;
        bn9Var.y1();
        this.r.setSectionsDrawBackground(true);
        pg3 pg3Var = new pg3();
        pg3Var.n(400L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        this.r.setItemAnimator(pg3Var);
        this.r.setLayoutManager(new ug6());
        bn9 bn9Var2 = this.r;
        t9a t9aVar = new t9a(this);
        this.n = t9aVar;
        bn9Var2.setAdapter(t9aVar);
        this.r.setOnItemClickListener(new s9a(this));
        this.r.setOnItemLongClickListener(new s9a(this));
        frameLayout.addView(this.r);
        if (this.c != null) {
            FrameLayout frameLayout2 = new FrameLayout(getParentActivity());
            frameLayout2.setBackground(b6c.f(j6c.xi, 8.0f));
            TextView textView = new TextView(getParentActivity());
            textView.setTextSize(1, 14.0f);
            if (this.d) {
                i = 2131754425;
            } else {
                i = 2131745547;
            }
            textView.setText(on6.M0(i, null));
            textView.setGravity(17);
            textView.setTypeface(cm.o());
            m7c.X(textView, j6c.Bi, null);
            frameLayout2.addView(textView, zdf.e(-2, -2, 17));
            frameLayout2.setOnClickListener(new b19(this, (byte) 15));
            frameLayout.addView(frameLayout2, zdf.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f));
        }
        l0();
        return this.fragmentView;
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.r;
    }

    public final void i0(f3c f3cVar, int i) {
        for (int i2 = 0; i2 < f3cVar.getChildCount(); i2++) {
            View childAt = f3cVar.getChildAt(i2);
            if ((childAt instanceof ei9) && childAt.getBackground() != null) {
                Drawable background = childAt.getBackground();
                i7c M = m7c.M(i);
                f6c resourceProvider = getResourceProvider();
                childAt.setBackground(background);
                m7c.j(childAt, background, M, null, resourceProvider);
                return;
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final x9a j0() {
        w9a w9aVar = this.c;
        if (w9aVar != null) {
            return w9aVar;
        }
        return kkf.a(this.a);
    }

    public final void k0() {
        if (this.d) {
            return;
        }
        if (this.c != null) {
            LongSparseArray l = getUserConfig().l(this.a);
            w9a w9aVar = this.c;
            l.put(w9aVar.d, w9aVar);
            getUserConfig().z(this.a, l);
            return;
        }
        kkf.f(this.a);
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
            arrayList2.add(new u9a(9));
            arrayList2.add(new u9a(3));
        }
        arrayList2.add(new u9a(5, on6.M0(2131745533, null)));
        this.e = arrayList2.size();
        arrayList2.add(new u9a(6));
        this.f = arrayList2.size();
        arrayList2.add(new u9a(6));
        if (this.c != null) {
            str = on6.M0(2131745528, null);
        } else {
            int i = this.a;
            if (i == 1) {
                str = on6.M0(2131745526, null);
            } else if (i == 4) {
                str = on6.M0(2131745529, null);
            } else if (i == 2) {
                str = on6.M0(2131745527, null);
            } else {
                str = null;
            }
        }
        arrayList2.add(new u9a(7, str));
        if (j0().b) {
            arrayList2.add(new u9a(5, on6.M0(2131748350, null)));
            this.maxVideoSizeRow = arrayList2.size();
            arrayList2.add(new u9a(8));
            this.h = arrayList2.size();
            arrayList2.add(new u9a(7));
        } else {
            this.h = -1;
        }
        if (this.c == null) {
            this.w = getUserConfig().l(this.a);
            this.addExceptionRow = arrayList2.size();
            arrayList2.add(new u9a(1));
            int i2 = 0;
            boolean z2 = false;
            while (i2 < this.w.size()) {
                arrayList2.add(new u9a((w9a) this.w.valueAt(i2)));
                i2++;
                z2 = true;
            }
            if (z2) {
                arrayList2.add(new u9a(3));
                this.deleteAllExceptionsRow = arrayList2.size();
                arrayList2.add(new u9a(4));
            }
            arrayList2.add(new u9a(10));
        }
        t9a t9aVar = this.n;
        if (t9aVar != null) {
            if (arrayList != null) {
                t9aVar.E(arrayList, arrayList2);
            } else {
                t9aVar.f();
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
            w9a w9aVar = (w9a) ztc.h(this.currentAccount).l(this.a).get(this.b);
            this.c = w9aVar;
            if (w9aVar == null) {
                this.d = true;
                this.c = new x9a();
                y9a a = kkf.a(this.a);
                w9a w9aVar2 = this.c;
                w9aVar2.a = a.a;
                w9aVar2.b = a.b;
                w9aVar2.c = a.c;
                w9aVar2.d = this.b;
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

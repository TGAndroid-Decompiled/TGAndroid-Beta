package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class z49 extends e implements f38 {
    public final boolean H;
    public uo9 a;
    public di6 b;
    public y49 c;
    public ca4 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public z49() {
        super(null);
        this.H = true;
        this.y = true;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.p6));
        hashSet.add(Integer.valueOf(l8c.o6));
        hashSet.add(Integer.valueOf(l8c.g6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        v4b v4bVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.H;
        if (z) {
            v4bVar.setTitle(xo6.M0(2131753635, null));
        } else if (z) {
            v4bVar.setTitle(xo6.M0(2131750652, null));
        } else {
            v4bVar.setTitle(xo6.M0(2131747921, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ca4 ca4Var = new ca4(context, null);
        this.d = ca4Var;
        if (z) {
            ca4Var.setText(xo6.M0(2131747805, null));
        } else {
            ca4Var.setText(xo6.M0(2131747789, null));
        }
        uo9 uo9Var = new uo9(context, null);
        this.a = uo9Var;
        uo9Var.z1();
        this.a.setItemSelectorColorProvider(new x49(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        uo9 uo9Var2 = this.a;
        di6 di6Var = new di6(1, false);
        this.b = di6Var;
        uo9Var2.setLayoutManager(di6Var);
        this.a.setVerticalScrollBarEnabled(false);
        uo9 uo9Var3 = this.a;
        y49 y49Var = new y49(this, context);
        this.c = y49Var;
        uo9Var3.setAdapter(y49Var);
        uo9 uo9Var4 = this.a;
        if (xo6.a0) {
            i = 1;
        }
        uo9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, mgf.c(-1.0f, -1));
        frameLayout.addView(this.d, mgf.c(-1.0f, -1));
        this.a.setOnItemClickListener(new ep4(this, (byte) 27));
        this.a.setOnItemLongClickListener(new x49(this));
        if (z) {
            this.a.setOnScrollListener(new lk7(this, (byte) 10));
            int i2 = getMessagesController().D0;
            ca4 ca4Var2 = this.d;
            if (i2 < 0) {
                ca4Var2.b();
            } else {
                ca4Var2.c();
            }
        }
        h0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uo9 uo9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = pq7.A5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (uo9Var = this.a) != null) {
                int childCount = uo9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof yw6) {
                        ((yw6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == j38.i0) {
            this.d.c();
            h0();
        }
    }

    public final void g0(Long l, View view) {
        boolean z;
        boolean z2;
        if (getParentActivity() == null) {
            return;
        }
        g76 K = g76.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(l8c.v0(null, l8c.X5, false)));
        boolean z3 = this.H;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, xo6.M0(2131743357, null), new l49(this, l, (byte) 3), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232430;
        }
        K.m(i, new hz6(this, l), xo6.M0(2131745882, null), z2, true);
        K.j0 = 190;
        K.c0();
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        je2 je2Var = new je2(this, (byte) 6);
        arrayList.add(new p9c(this.a, 16, new Class[]{yw6.class, vw6.class, xr5.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.X5));
        arrayList.add(new p9c(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.W6));
        arrayList.add(new p9c(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b6));
        arrayList.add(new p9c(this.a, 0, new Class[]{yw6.class}, new String[]{"statusColor"}, (Drawable[]) null, je2Var, l8c.s6));
        arrayList.add(new p9c(this.a, 0, new Class[]{yw6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, je2Var, l8c.h6));
        return arrayList;
    }

    public final void h0() {
        this.e = 0;
        this.f = -1;
        this.n = -1;
        this.h = -1;
        this.x = -1;
        if (!this.y || getMessagesController().D0 >= 0) {
            int i = this.e;
            int i2 = i + 1;
            this.e = i2;
            this.f = i;
            boolean z = this.H;
            if (z) {
                this.e = i + 2;
                this.h = i2;
                int size = getMessagesController().C0.size();
                if (size != 0) {
                    if (z) {
                        int i3 = this.e;
                        this.e = i3 + 1;
                        this.n = i3;
                    }
                    int i4 = this.e;
                    this.r = i4;
                    int i5 = i4 + size;
                    this.s = i5;
                    int i6 = i5 + 1;
                    this.e = i6;
                    this.w = i5;
                    if (!z) {
                        this.e = i5 + 2;
                        this.x = i6;
                    }
                } else {
                    this.n = -1;
                    this.r = -1;
                    this.s = -1;
                    this.w = -1;
                    this.x = -1;
                }
            } else {
                throw null;
            }
        }
        y49 y49Var = this.c;
        if (y49Var != null) {
            y49Var.f();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        j38.f(this.currentAccount).b(this, 2);
        if (this.H) {
            j38.f(this.currentAccount).b(this, j38.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, 2);
        if (this.H) {
            j38.f(this.currentAccount).n(this, j38.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        y49 y49Var = this.c;
        if (y49Var != null) {
            y49Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            ca4 ca4Var = this.d;
            if (ca4Var != null) {
                ca4Var.setProgressBarColor(l8c.v0(null, l8c.b6, false));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

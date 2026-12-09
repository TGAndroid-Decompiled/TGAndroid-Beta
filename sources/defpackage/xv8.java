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
public final class xv8 extends e implements zu7 {
    public final boolean E;
    public hf9 a;
    public ra6 b;
    public wv8 c;
    public n54 d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public final boolean y;

    public xv8() {
        super(null);
        this.E = true;
        this.y = true;
    }

    public final void Z(Long l, View view) {
        boolean z;
        boolean z2;
        if (getParentActivity() == null) {
            return;
        }
        wz5 K = wz5.K(this, view);
        int i = 0;
        K.Z(new ColorDrawable(nwb.x0(null, nwb.d6, false)));
        boolean z3 = this.E;
        if (z3) {
            z = true;
        } else {
            z = false;
        }
        K.l(0, kh6.M0(2131743499, null), new kk8(this, l, (byte) 16), z);
        if (!z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z3) {
            i = 2131232425;
        }
        K.m(i, new lm6(this, l), kh6.M0(2131745987, null), z2, true);
        K.j0 = 190;
        K.c0();
    }

    public final void a0() {
        this.e = 0;
        this.f = -1;
        this.n = -1;
        this.h = -1;
        this.x = -1;
        if (!this.y || getMessagesController().A0 >= 0) {
            int i = this.e;
            int i2 = i + 1;
            this.e = i2;
            this.f = i;
            boolean z = this.E;
            if (z) {
                this.e = i + 2;
                this.h = i2;
                int size = getMessagesController().z0.size();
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
        wv8 wv8Var = this.c;
        if (wv8Var != null) {
            wv8Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.v6));
        hashSet.add(Integer.valueOf(nwb.u6));
        hashSet.add(Integer.valueOf(nwb.m6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        xta xtaVar = this.simpleActionBar;
        int i = 2;
        boolean z = this.E;
        if (z) {
            xtaVar.setTitle(kh6.M0(2131753666, null));
        } else if (z) {
            xtaVar.setTitle(kh6.M0(2131750687, null));
        } else {
            xtaVar.setTitle(kh6.M0(2131748025, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n54 n54Var = new n54(context, null);
        this.d = n54Var;
        if (z) {
            n54Var.setText(kh6.M0(2131747909, null));
        } else {
            n54Var.setText(kh6.M0(2131747893, null));
        }
        hf9 hf9Var = new hf9(context, null);
        this.a = hf9Var;
        hf9Var.y1();
        this.a.setItemSelectorColorProvider(new uv8(this));
        this.a.setSectionsDrawBackground(true);
        this.a.setEmptyView(this.d);
        hf9 hf9Var2 = this.a;
        ra6 ra6Var = new ra6(1, false);
        this.b = ra6Var;
        hf9Var2.setLayoutManager(ra6Var);
        this.a.setVerticalScrollBarEnabled(false);
        hf9 hf9Var3 = this.a;
        wv8 wv8Var = new wv8(this, context);
        this.c = wv8Var;
        hf9Var3.setAdapter(wv8Var);
        hf9 hf9Var4 = this.a;
        if (kh6.a0) {
            i = 1;
        }
        hf9Var4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.a, k1f.c(-1.0f, -1));
        frameLayout.addView(this.d, k1f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new lk4(this, (byte) 26));
        this.a.setOnItemLongClickListener(new uv8(this));
        if (z) {
            this.a.setOnScrollListener(new no7(this, (byte) 9));
            int i2 = getMessagesController().A0;
            n54 n54Var2 = this.d;
            if (i2 < 0) {
                n54Var2.b();
            } else {
                n54Var2.c();
            }
        }
        a0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hf9 hf9Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = xi7.w5;
            if (((intValue & 2) != 0 || (intValue & 1) != 0) && (hf9Var = this.a) != null) {
                int childCount = hf9Var.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = this.a.getChildAt(i4);
                    if (childAt instanceof jp6) {
                        ((jp6) childAt).d(intValue);
                    }
                }
            }
        } else if (i == dv7.i0) {
            this.d.c();
            a0();
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cc2 cc2Var = new cc2(this, (byte) 6);
        arrayList.add(new nxb(this.a, 16, new Class[]{jp6.class, gp6.class, zk5.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
        arrayList.add(new nxb(this.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
        arrayList.add(new nxb(this.d, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h6));
        arrayList.add(new nxb(this.a, 0, new Class[]{jp6.class}, new String[]{"statusColor"}, (Drawable[]) null, cc2Var, nwb.y6));
        arrayList.add(new nxb(this.a, 0, new Class[]{jp6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, cc2Var, nwb.n6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        dv7.f(this.currentAccount).b(this, 2);
        if (this.E) {
            dv7.f(this.currentAccount).b(this, dv7.i0);
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, 2);
        if (this.E) {
            dv7.f(this.currentAccount).n(this, dv7.i0);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        wv8 wv8Var = this.c;
        if (wv8Var != null) {
            wv8Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            n54 n54Var = this.d;
            if (n54Var != null) {
                n54Var.setProgressBarColor(nwb.x0(null, nwb.h6, false));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

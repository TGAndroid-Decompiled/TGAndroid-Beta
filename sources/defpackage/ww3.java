package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class ww3 extends e {
    public sw3 E;
    public tw3 a;
    public mc9 b;
    public jy5 c;
    public ImageView d;
    public final ArrayList e;
    public vw3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public ww3(int i, int i2) {
        super(null);
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.x = i;
        this.y = i2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        getMessagesStorage().p0(i2, i, arrayList, arrayList2, arrayList3, true);
        getMessagesController().k4(arrayList2, true);
        getMessagesController().d4(arrayList3, true);
        e0();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.i6));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    public final void c0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        pl.f3(new cf3(this, (byte) 22), 1000L);
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        so5 so5Var = this.parentLayout;
        if (so5Var != null && ((ActionBarLayout) so5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(qf6.M0(2131742419, null));
        } else {
            aVar.setTitle(qf6.M0(2131742410, null));
        }
        this.actionBar.w().e(1, qf6.M0(2131751311, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 13));
        this.a = new tw3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        uub.h(wtb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        mc9 mc9Var = new mc9(context, null);
        this.b = mc9Var;
        mc9Var.setLayoutManager(new w86(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((zd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, sye.c(-1.0f, -1));
        jy5 jy5Var = new jy5(new uw3(this));
        this.c = jy5Var;
        jy5Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new bj2(this));
        return this.fragmentView;
    }

    public final void d0(Context context, int i) {
        hx5 hx5Var;
        int i2;
        int d;
        Object X1;
        if (i == this.h) {
            ix5 ix5Var = new ix5(context, this.currentAccount, null, 0L, this, null);
            boolean z = true;
            ix5Var.c2 = new jw3(this, (byte) 1);
            es7.f(ix5Var.a).b(ix5Var, es7.r);
            ix5Var.d2 = new ArrayList(ah7.s1(ix5Var.a).F);
            ix5Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                hx5Var = ix5Var.K1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = vh3.y(longValue);
                int i5 = ix5Var.a;
                if (y) {
                    X1 = ah7.s1(i5).M0(Long.valueOf(-longValue));
                } else {
                    X1 = ah7.s1(i5).X1(l);
                }
                vg5 vg5Var = new vg5(hx5Var.getContext(), X1);
                hx5Var.a(vg5Var, false);
                vg5Var.setOnClickListener(ix5Var.h2);
                i4++;
            }
            ix5Var.I0(false);
            int childCount = hx5Var.getChildCount();
            Point point = pl.q;
            if (point.x >= point.y) {
                z = false;
            }
            if (!pl.Q1() && !z) {
                ix5Var.i2 = pl.M(56.0f);
            } else {
                ix5Var.i2 = pl.M(144.0f);
            }
            boolean Q1 = pl.Q1();
            int i6 = point.x;
            if (Q1) {
                i2 = (int) (Math.min(i6, point.y) * 0.8f);
            } else {
                if (!z) {
                    i6 = (int) Math.max(i6 * 0.8f, Math.min(pl.M(480.0f), point.x));
                }
                i2 = i6;
            }
            int M = i2 - pl.M(26.0f);
            int M2 = pl.M(10.0f);
            int i7 = 0;
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = hx5Var.getChildAt(i8);
                if (childAt instanceof vg5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = ep9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = ep9.v(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = pl.M(42.0f) + M2;
            if (ix5Var.c2 != null) {
                if (ix5Var.W1) {
                    d = Math.min(ix5Var.i2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = a10.d(52.0f, Math.min(ix5Var.i2, M3), 0);
            }
            int i9 = ix5Var.k2;
            if (ix5Var.V1.m() > 0) {
                i3 = pl.M(56.0f);
            }
            ix5Var.k2 = i3;
            if (d != ix5Var.e2 || i9 != i3) {
                ix5Var.e2 = d;
            }
            showDialog(ix5Var);
        }
    }

    public final void e0() {
        this.w = 2;
        this.h = true;
        ArrayList arrayList = this.e;
        if (arrayList.isEmpty()) {
            this.n = -1;
            this.r = -1;
        } else {
            int i = this.w;
            this.n = i;
            int size = arrayList.size() + i;
            this.w = size;
            this.r = size;
        }
        int i2 = this.w;
        this.w = i2 + 1;
        this.s = i2;
        tw3 tw3Var = this.a;
        if (tw3Var != null) {
            tw3Var.f();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G8));
        arrayList.add(new wub(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.E8));
        arrayList.add(new wub(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.F8));
        int i = wtb.q6;
        arrayList.add(new wub(this.b, 0, new Class[]{qqb.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.b, 0, new Class[]{qqb.class}, new String[]{"imageView"}, (Drawable[]) null, (vub) null, i));
        return arrayList;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.E == null) {
            if (z) {
                c0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        sl3.x4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}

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
public final class xw3 extends e {
    public tw3 E;
    public uw3 a;
    public td9 b;
    public ty5 c;
    public ImageView d;
    public final ArrayList e;
    public ww3 f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final int x;
    public final int y;

    public xw3(int i, int i2) {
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
        hashSet.add(Integer.valueOf(lvb.B6));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.d7));
        hashSet.add(Integer.valueOf(lvb.i6));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.d6));
    }

    public final void c0() {
        if (getParentActivity() == null) {
            return;
        }
        getParentActivity().finish();
        pl.f3(new bf3(this, (byte) 22), 1000L);
    }

    @Override
    public final View createView(Context context) {
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(false);
        zo5 zo5Var = this.parentLayout;
        if (zo5Var != null && ((ActionBarLayout) zo5Var).T0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        a aVar = this.actionBar;
        if (this.x == 0) {
            aVar.setTitle(ag6.M0(2131742376, null));
        } else {
            aVar.setTitle(ag6.M0(2131742367, null));
        }
        this.actionBar.w().e(1, ag6.M0(2131751311, null).toUpperCase());
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 13));
        this.a = new uw3(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        jwb.h(lvb.a7, null, frameLayout);
        this.fragmentView = frameLayout;
        td9 td9Var = new td9(context, null);
        this.b = td9Var;
        td9Var.setLayoutManager(new g96(1, false));
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setAdapter(this.a);
        ((yd3) this.b.getItemAnimator()).C = false;
        frameLayout.addView(this.b, j0f.c(-1.0f, -1));
        ty5 ty5Var = new ty5(new vw3(this));
        this.c = ty5Var;
        ty5Var.h(this.b);
        this.b.setOnItemClickListener(new l0(this, context, (byte) 12));
        this.b.setOnItemLongClickListener(new aj2(this));
        return this.fragmentView;
    }

    public final void d0(Context context, int i) {
        px5 px5Var;
        int i2;
        int d;
        Object X1;
        if (i == this.h) {
            qx5 qx5Var = new qx5(context, this.currentAccount, null, 0L, this, null);
            boolean z = true;
            qx5Var.c2 = new kw3(this, (byte) 1);
            rt7.f(qx5Var.a).b(qx5Var, rt7.r);
            qx5Var.d2 = new ArrayList(kh7.s1(qx5Var.a).F);
            qx5Var.J0();
            ArrayList arrayList = this.e;
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                px5Var = qx5Var.K1;
                if (i4 >= size) {
                    break;
                }
                Long l = (Long) arrayList.get(i4);
                long longValue = l.longValue();
                boolean y = uh3.y(longValue);
                int i5 = qx5Var.a;
                if (y) {
                    X1 = kh7.s1(i5).M0(Long.valueOf(-longValue));
                } else {
                    X1 = kh7.s1(i5).X1(l);
                }
                ch5 ch5Var = new ch5(px5Var.getContext(), X1);
                px5Var.a(ch5Var, false);
                ch5Var.setOnClickListener(qx5Var.h2);
                i4++;
            }
            qx5Var.I0(false);
            int childCount = px5Var.getChildCount();
            Point point = pl.q;
            if (point.x >= point.y) {
                z = false;
            }
            if (!pl.Q1() && !z) {
                qx5Var.i2 = pl.M(56.0f);
            } else {
                qx5Var.i2 = pl.M(144.0f);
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
                View childAt = px5Var.getChildAt(i8);
                if (childAt instanceof ch5) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), 1073741824));
                    if (childAt.getMeasuredWidth() + i7 > M) {
                        M2 = io9.v(8.0f, childAt.getMeasuredHeight(), M2);
                        i7 = 0;
                    }
                    i7 = io9.v(9.0f, childAt.getMeasuredWidth(), i7);
                }
            }
            int M3 = pl.M(42.0f) + M2;
            if (qx5Var.c2 != null) {
                if (qx5Var.W1) {
                    d = Math.min(qx5Var.i2, M3);
                } else {
                    d = 0;
                }
            } else {
                d = a10.d(52.0f, Math.min(qx5Var.i2, M3), 0);
            }
            int i9 = qx5Var.k2;
            if (qx5Var.V1.m() > 0) {
                i3 = pl.M(56.0f);
            }
            qx5Var.k2 = i3;
            if (d != qx5Var.e2 || i9 != i3) {
                qx5Var.e2 = d;
            }
            showDialog(qx5Var);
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
        uw3 uw3Var = this.a;
        if (uw3Var != null) {
            uw3Var.f();
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.G8));
        arrayList.add(new lwb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.E8));
        arrayList.add(new lwb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.F8));
        int i = lvb.q6;
        arrayList.add(new lwb(this.b, 0, new Class[]{dsb.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.b, 0, new Class[]{dsb.class}, new String[]{"imageView"}, (Drawable[]) null, (kwb) null, i));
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
        rl3.x4(k5.a(this.currentAccount));
        getMediaDataController().P0(true);
        return super.onFragmentCreate();
    }
}

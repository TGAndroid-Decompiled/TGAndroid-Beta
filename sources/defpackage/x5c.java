package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class x5c extends e implements tw7 {
    public pmc a;
    public LinearLayout b;
    public w85 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void Z(ArrayList arrayList, jmc jmcVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        y5c b = y5c.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            jmcVar.V();
            String M0 = wi6.M0(2131743595, null);
            ykc ykcVar = new ykc(9);
            ykcVar.d = -1;
            ykcVar.m = M0;
            ykcVar.N(this.h);
            arrayList.add(ykcVar);
            jmcVar.U();
            arrayList.add(ykc.E(wi6.a0(null, null, 2131743594, b.d(this.n, true))));
        }
        jmcVar.V();
        if (!z) {
            arrayList.add(ykc.v(wi6.M0(2131743593, null)));
        }
        boolean z3 = true;
        int i = 0;
        while (true) {
            b.g();
            if (i >= arrayList2.size()) {
                break;
            }
            b.g();
            TLRPC.TL_timezone tL_timezone = (TLRPC.TL_timezone) arrayList2.get(i);
            CharSequence e = y5c.e(tL_timezone, false);
            if (z) {
                String replace = bm.M3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = bm.M3(this.e).toLowerCase();
                if (nu9.t(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = bm.y1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = y5c.f(tL_timezone);
            ykc ykcVar2 = new ykc(10);
            ykcVar2.d = i;
            ykcVar2.m = e;
            ykcVar2.o = f;
            ykcVar2.N(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            ykcVar2.g = z2;
            arrayList.add(ykcVar2);
            z3 = false;
            i++;
        }
        jmcVar.U();
        if (z3) {
            arrayList.add(ykc.m(this.b));
        } else {
            arrayList.add(ykc.E(null));
        }
    }

    public final void a0(ykc ykcVar, View view) {
        if (ykcVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                w85 w85Var = this.c;
                if (w85Var != null) {
                    w85Var.a(str);
                }
            }
            ((kxb) view).setChecked(this.h);
            this.a.g3.O(true);
        } else if (view.isEnabled()) {
            y5c b = y5c.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = ykcVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(ykcVar.d)).id;
                    this.n = str2;
                    w85 w85Var2 = this.c;
                    if (w85Var2 != null) {
                        w85Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.w(true);
                    }
                    this.a.g3.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131743591, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 21));
        kxa a = this.simpleActionBar.D().a(1, 2131232516);
        a.N();
        a.E0 = new y20(this, (byte) 23);
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        FrameLayout frameLayout = new FrameLayout(context);
        pmc pmcVar = new pmc(this, new bbb(this, (byte) 8), new ztb(this, (byte) 5), null);
        this.a = pmcVar;
        pmcVar.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, n6f.c(-1.0f, -1));
        this.a.setOnScrollListener(new kab(this, (byte) 6));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(bm.M(500.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.getImageReceiver().z1 = false;
        uz6.e0(this.currentAccount).g2(mf0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(mf0Var, n6f.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(wi6.M0(2131743592, null));
        r1c.X(textView, p0c.s6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, n6f.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pmc pmcVar;
        jmc jmcVar;
        if (i == xw7.x3 && (pmcVar = this.a) != null && (jmcVar = pmcVar.g3) != null) {
            jmcVar.O(true);
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = y5c.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, xw7.x3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.x3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

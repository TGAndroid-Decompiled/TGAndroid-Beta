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
public final class xvb extends e implements kp7 {
    public scc a;
    public LinearLayout b;
    public i45 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void Z(ArrayList arrayList, ncc nccVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        yvb b = yvb.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            nccVar.V();
            String M0 = nd6.M0(2131743741, null);
            ebc ebcVar = new ebc(9);
            ebcVar.d = -1;
            ebcVar.m = M0;
            ebcVar.L(this.h);
            arrayList.add(ebcVar);
            nccVar.U();
            arrayList.add(ebc.C(nd6.a0(null, null, 2131743740, b.d(this.n, true))));
        }
        nccVar.V();
        if (!z) {
            bq1.o(2131743739, null, arrayList);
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
            CharSequence e = yvb.e(tL_timezone, false);
            if (z) {
                String replace = hm.I3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = hm.I3(this.e).toLowerCase();
                if (mk9.t(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = hm.u1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = yvb.f(tL_timezone);
            ebc ebcVar2 = new ebc(10);
            ebcVar2.d = i;
            ebcVar2.m = e;
            ebcVar2.o = f;
            ebcVar2.L(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            ebcVar2.g = z2;
            arrayList.add(ebcVar2);
            z3 = false;
            i++;
        }
        nccVar.U();
        if (z3) {
            arrayList.add(ebc.m(this.b));
        } else {
            arrayList.add(ebc.C(null));
        }
    }

    public final void a0(ebc ebcVar, View view) {
        if (ebcVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                i45 i45Var = this.c;
                if (i45Var != null) {
                    i45Var.a(str);
                }
            }
            ((xnb) view).setChecked(this.h);
            this.a.g3.O(true);
        } else if (view.isEnabled()) {
            yvb b = yvb.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = ebcVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(ebcVar.d)).id;
                    this.n = str2;
                    i45 i45Var2 = this.c;
                    if (i45Var2 != null) {
                        i45Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.p(true);
                    }
                    this.a.g3.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setTitle(nd6.M0(2131743737, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 21));
        moa a = this.simpleActionBar.v().a(1, 2131232503);
        a.N();
        a.C0 = new q20(this, (byte) 23);
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        FrameLayout frameLayout = new FrameLayout(context);
        scc sccVar = new scc(this, new jbb(this, (byte) 6), new lrb(this, (byte) 2), null);
        this.a = sccVar;
        sccVar.t1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, dve.c(-1.0f, -1));
        this.a.setOnScrollListener(new c7b(this, (byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(hm.L(500.0f));
        df0 df0Var = new df0(context);
        df0Var.getImageReceiver().A1 = false;
        iu6.d0(this.currentAccount).f2(df0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(df0Var, dve.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131743738, null));
        asb.X(textView, brb.y6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, dve.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        scc sccVar;
        ncc nccVar;
        if (i == op7.s3 && (sccVar = this.a) != null && (nccVar = sccVar.g3) != null) {
            nccVar.O(true);
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = yvb.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, op7.s3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.s3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

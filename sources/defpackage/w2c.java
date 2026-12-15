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
public final class w2c extends e implements kv7 {
    public pjc a;
    public LinearLayout b;
    public j85 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void a0(ArrayList arrayList, kjc kjcVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        x2c b = x2c.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            kjcVar.V();
            String M0 = fi6.M0(2131743676, null);
            zhc zhcVar = new zhc(9);
            zhcVar.d = -1;
            zhcVar.m = M0;
            zhcVar.N(this.h);
            arrayList.add(zhcVar);
            kjcVar.U();
            arrayList.add(zhc.E(fi6.a0(null, null, 2131743675, b.d(this.n, true))));
        }
        kjcVar.V();
        if (!z) {
            arrayList.add(zhc.v(fi6.M0(2131743674, null)));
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
            CharSequence e = x2c.e(tL_timezone, false);
            if (z) {
                String replace = bm.L3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = bm.L3(this.e).toLowerCase();
                if (ms9.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = bm.x1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = x2c.f(tL_timezone);
            zhc zhcVar2 = new zhc(10);
            zhcVar2.d = i;
            zhcVar2.m = e;
            zhcVar2.o = f;
            zhcVar2.N(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            zhcVar2.g = z2;
            arrayList.add(zhcVar2);
            z3 = false;
            i++;
        }
        kjcVar.U();
        if (z3) {
            arrayList.add(zhc.m(this.b));
        } else {
            arrayList.add(zhc.E(null));
        }
    }

    public final void b0(zhc zhcVar, View view) {
        if (zhcVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                j85 j85Var = this.c;
                if (j85Var != null) {
                    j85Var.a(str);
                }
            }
            ((tub) view).setChecked(this.h);
            this.a.h3.O(true);
        } else if (view.isEnabled()) {
            x2c b = x2c.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = zhcVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(zhcVar.d)).id;
                    this.n = str2;
                    j85 j85Var2 = this.c;
                    if (j85Var2 != null) {
                        j85Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.x(true);
                    }
                    this.a.h3.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fi6.M0(2131743672, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 20));
        fva a = this.simpleActionBar.D().a(1, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 23);
        a.setSearchFieldHint(fi6.M0(2131745476, null));
        FrameLayout frameLayout = new FrameLayout(context);
        pjc pjcVar = new pjc(this, new c9b(this, (byte) 8), new v2c(this, (byte) 0), null);
        this.a = pjcVar;
        pjcVar.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, x2f.c(-1.0f, -1));
        this.a.setOnScrollListener(new k8b(this, (byte) 6));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(bm.M(500.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.getImageReceiver().A1 = false;
        my6.d0(this.currentAccount).f2(mf0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(mf0Var, x2f.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(fi6.M0(2131743673, null));
        xyb.X(textView, vxb.s6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, x2f.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pjc pjcVar;
        kjc kjcVar;
        if (i == ov7.u3 && (pjcVar = this.a) != null && (kjcVar = pjcVar.h3) != null) {
            kjcVar.O(true);
        }
    }

    @Override
    public final ag9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = x2c.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, ov7.u3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ov7.u3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

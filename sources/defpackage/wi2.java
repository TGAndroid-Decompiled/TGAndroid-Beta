package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class wi2 extends jhc {
    public final yic e;
    public final long f;
    public final wic h;
    public String n;
    public hta r;
    public boolean s = false;

    public wi2(yic yicVar, long j, wic wicVar) {
        this.e = yicVar;
        this.f = j;
        this.h = wicVar;
        vi2 vi2Var = new vi2(this, (byte) 0);
        if (yicVar.b) {
            vi2Var.run();
        } else {
            yicVar.e.add(vi2Var);
        }
    }

    @Override
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            yfc c = yfc.c(1, 2131232061, fg6.M0(2131751193, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(yfc.D(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(yfc.v(fg6.M0(2131751192, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (chat != null && !se2.n0(chat)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String K3 = ul.K3(lowerCase);
                    String lowerCase2 = chat.title.toLowerCase();
                    String K32 = ul.K3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !to9.t(" ", lowerCase, lowerCase2) && !K32.startsWith(K3) && !K32.contains(" ".concat(K3))) {
                    }
                }
                long j2 = chat.id;
                yfc yfcVar = new yfc(11);
                yfcVar.x = true;
                yfcVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                yfcVar.M(z);
                arrayList.add(yfcVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            yfc c2 = yfc.c(2, 2131232097, fg6.M0(2131751190, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(yfc.D(null));
        hta htaVar = this.r;
        if (htaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            htaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence a0() {
        return fg6.M0(2131751189, null);
    }

    @Override
    public final void b0(yfc yfcVar, View view) {
        int i = yfcVar.d;
        wic wicVar = this.h;
        if (i == 1) {
            wicVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences e1 = qh7.e1();
            boolean z = j21.a;
            presentFragment(new w8(0));
            e1.edit().putBoolean("channel_intro", true).apply();
        } else if (yfcVar.a == 12) {
            finishFragment();
            wicVar.a(getMessagesController().M0(Long.valueOf(-yfcVar.y)));
        }
    }

    @Override
    public final boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        gta D = this.simpleActionBar.D();
        getResourceProvider();
        hta a = D.a(0, 2131232510);
        a.N();
        a.E0 = new u20(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        this.r.setContentDescription(fg6.M0(2131745509, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.s) {
            yic yicVar = this.e;
            yicVar.b = false;
            yicVar.e.add(new vi2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

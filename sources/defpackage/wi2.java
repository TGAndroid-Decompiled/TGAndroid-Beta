package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class wi2 extends q4f {
    public final f6f e;
    public final long f;
    public final d6f h;
    public String n;
    public tta r;
    public boolean s = false;

    public wi2(f6f f6fVar, long j, d6f d6fVar) {
        this.e = f6fVar;
        this.f = j;
        this.h = d6fVar;
        vi2 vi2Var = new vi2(this, (byte) 0);
        if (f6fVar.b) {
            vi2Var.run();
        } else {
            f6fVar.e.add(vi2Var);
        }
    }

    @Override
    public final View createView(Context context) {
        sta E = this.simpleActionBar.E();
        getResourceProvider();
        tta a = E.a(0, 2131232517);
        a.N();
        a.H0 = new s30(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        this.r.setContentDescription(ki6.M0(2131745398, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            d3f c = d3f.c(1, 2131232068, ki6.M0(2131751158, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(d3f.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(d3f.v(ki6.M0(2131751157, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            tub tubVar = (tub) obj;
            if (tubVar != null && !pe2.n0(tubVar)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String N3 = nm.N3(lowerCase);
                    String lowerCase2 = tubVar.title.toLowerCase();
                    String N32 = nm.N3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !g59.s(" ", lowerCase, lowerCase2) && !N32.startsWith(N3) && !N32.contains(" ".concat(N3))) {
                    }
                }
                long j2 = tubVar.id;
                d3f d3fVar = new d3f(11);
                d3fVar.x = true;
                d3fVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                d3fVar.N(z);
                arrayList.add(d3fVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            d3f c2 = d3f.c(2, 2131232104, ki6.M0(2131751155, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(d3f.E(null));
        tta ttaVar = this.r;
        if (ttaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            ttaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence i0() {
        return ki6.M0(2131751154, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
        int i = d3fVar.d;
        d6f d6fVar = this.h;
        if (i == 1) {
            d6fVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences g1 = gj7.g1();
            boolean z = y21.a;
            presentFragment(new v8(0));
            g1.edit().putBoolean("channel_intro", true).apply();
        } else if (d3fVar.a == 12) {
            finishFragment();
            d6fVar.a(getMessagesController().O0(Long.valueOf(-d3fVar.y)));
        }
    }

    @Override
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.s) {
            f6f f6fVar = this.e;
            f6fVar.b = false;
            f6fVar.e.add(new vi2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

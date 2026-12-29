package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class xi2 extends i8f {
    public final x9f e;
    public final long f;
    public final v9f h;
    public String n;
    public nva r;
    public boolean s = false;

    public xi2(x9f x9fVar, long j, v9f v9fVar) {
        this.e = x9fVar;
        this.f = j;
        this.h = v9fVar;
        wi2 wi2Var = new wi2(this, (byte) 0);
        if (x9fVar.b) {
            wi2Var.run();
        } else {
            x9fVar.e.add(wi2Var);
        }
    }

    @Override
    public final View createView(Context context) {
        mva E = this.simpleActionBar.E();
        getResourceProvider();
        nva a = E.a(0, 2131232517);
        a.O();
        a.H0 = new s30(this, (byte) 6);
        this.r = a;
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        this.r.setContentDescription(fj6.M0(2131745365, null));
        this.r.setVisibility(8);
        setHasOwnBackground(true);
        super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        return this.fragmentView;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        int i;
        boolean z;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        long j = this.f;
        if (isEmpty && j != 0) {
            v6f c = v6f.c(1, 2131232068, fj6.M0(2131751158, null));
            c.s = true;
            arrayList.add(c);
            arrayList.add(v6f.E(null));
        }
        if (TextUtils.isEmpty(this.n)) {
            arrayList.add(v6f.v(fj6.M0(2131751157, null)));
        }
        ArrayList arrayList2 = this.e.d;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            bxb bxbVar = (bxb) obj;
            if (bxbVar != null && !qe2.n0(bxbVar)) {
                i2++;
                if (!TextUtils.isEmpty(this.n)) {
                    String lowerCase = this.n.toLowerCase();
                    String N3 = nm.N3(lowerCase);
                    String lowerCase2 = bxbVar.title.toLowerCase();
                    String N32 = nm.N3(lowerCase2);
                    if (!lowerCase2.startsWith(lowerCase) && !y69.s(" ", lowerCase, lowerCase2) && !N32.startsWith(N3) && !N32.contains(" ".concat(N3))) {
                    }
                }
                long j2 = bxbVar.id;
                v6f v6fVar = new v6f(11);
                v6fVar.x = true;
                v6fVar.y = -j2;
                if (j == j2) {
                    z = true;
                } else {
                    z = false;
                }
                v6fVar.N(z);
                arrayList.add(v6fVar);
            }
        }
        if (TextUtils.isEmpty(this.n) && i2 == 0) {
            v6f c2 = v6f.c(2, 2131232104, fj6.M0(2131751155, null));
            c2.r = true;
            arrayList.add(c2);
        }
        arrayList.add(v6f.E(null));
        nva nvaVar = this.r;
        if (nvaVar != null) {
            if (i2 > 5) {
                i = 0;
            } else {
                i = 8;
            }
            nvaVar.setVisibility(i);
        }
    }

    @Override
    public final CharSequence i0() {
        return fj6.M0(2131751154, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(v6f v6fVar, View view) {
        int i = v6fVar.d;
        v9f v9fVar = this.h;
        if (i == 1) {
            v9fVar.a(null);
            finishFragment();
        } else if (i == 2) {
            this.s = true;
            SharedPreferences g1 = mk7.g1();
            boolean z = z21.a;
            presentFragment(new v8(0));
            g1.edit().putBoolean("channel_intro", true).apply();
        } else if (v6fVar.a == 12) {
            finishFragment();
            v9fVar.a(getMessagesController().O0(Long.valueOf(-v6fVar.y)));
        }
    }

    @Override
    public final boolean k0(v6f v6fVar, View view) {
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.s) {
            x9f x9fVar = this.e;
            x9fVar.b = false;
            x9fVar.e.add(new wi2(this, (byte) 1));
            this.s = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

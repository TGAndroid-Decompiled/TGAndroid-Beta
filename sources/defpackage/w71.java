package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public class w71 extends e {
    public wa3 a;
    public ch9 b;
    public final ArrayList c;
    public ArrayList d;
    public int e;

    public w71(Bundle bundle) {
        super(bundle);
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 14));
        this.simpleActionBar.setTitle(fj6.M0(2131747444, null));
        ch9 ch9Var = new ch9(context, null);
        this.b = ch9Var;
        ch9Var.z1();
        this.b.setSectionsDrawBackground(true);
        re3 re3Var = new re3();
        re3Var.C = false;
        re3Var.m = false;
        this.b.setItemAnimator(re3Var);
        this.b.setLayoutManager(new xb6());
        ch9 ch9Var2 = this.b;
        wa3 wa3Var = new wa3(this, (byte) 2);
        this.a = wa3Var;
        ch9Var2.setAdapter(wa3Var);
        this.b.setOnItemClickListener(new ag0(this, (byte) 22));
        frameLayout.addView(this.b);
        h0();
        return this.fragmentView;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0() {
        ArrayList arrayList;
        boolean z = this.isPaused;
        ArrayList arrayList2 = this.c;
        if (!z && this.a != null) {
            arrayList = new ArrayList();
            arrayList.addAll(arrayList2);
        } else {
            arrayList = null;
        }
        arrayList2.clear();
        arrayList2.add(new v71(1, null));
        ArrayList arrayList3 = this.d;
        int size = arrayList3.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(new v71(2, (o71) obj));
            z2 = true;
        }
        if (z2) {
            arrayList2.add(new v71(3, null));
            arrayList2.add(new v71(4, null));
        }
        arrayList2.add(new v71(3, null));
        wa3 wa3Var = this.a;
        if (wa3Var != null) {
            if (arrayList != null) {
                wa3Var.E(arrayList, arrayList2);
            } else {
                wa3Var.f();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.e = getArguments().getInt("type");
        h0();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

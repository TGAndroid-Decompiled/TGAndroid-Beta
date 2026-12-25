package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class wk1 extends FrameLayout implements w6c {
    public final int a;
    public final z6c b;
    public final ArrayList c;
    public final t7c d;
    public final nt4 e;
    public boolean f;
    public final uk1 h;
    public boolean n;
    public cxc r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public wk1(int i, z6c z6cVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = z6cVar;
        nt4 nt4Var = new nt4(getContext(), z6cVar);
        this.e = nt4Var;
        nt4Var.setViewType(14);
        nt4Var.setVisibility(0);
        addView(nt4Var, eff.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        t7c t7cVar = new t7c(activity, z6cVar, (byte) 2);
        this.d = t7cVar;
        t7cVar.setClipToPadding(false);
        t7cVar.setPadding(cn.M(16.0f), cn.M(13.0f), cn.M(16.0f), cn.M(6.0f));
        getContext();
        bi6 bi6Var = new bi6();
        bi6Var.i1(0);
        t7cVar.setLayoutManager(bi6Var);
        t7cVar.setAlpha(0.0f);
        uk1 uk1Var = new uk1(this, i, z6cVar);
        this.h = uk1Var;
        t7cVar.setAdapter(uk1Var);
        addView(t7cVar, eff.c(130.0f, -1));
        t7cVar.setOnItemClickListener(new t(this, (byte) 9));
        mj2 e = mj2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new vk1(this, i), true);
        if (!this.n) {
            cn.X3(nt4Var, true, 1.0f, true, false);
        } else {
            cn.X3(nt4Var, false, 1.0f, true, false);
        }
    }

    public final void a(String str, boolean z) {
        ArrayList arrayList;
        int U;
        this.s = str;
        int i = -1;
        int i2 = 0;
        while (true) {
            arrayList = this.c;
            boolean z2 = true;
            if (i2 >= arrayList.size()) {
                break;
            }
            zi2 zi2Var = (zi2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, zi2Var.a()) && (!TextUtils.isEmpty(str) || !zi2Var.a.a)) {
                z2 = false;
            }
            zi2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        t7c t7cVar = this.d;
        if (i >= 0 && !z && (t7cVar.getLayoutManager() instanceof bi6)) {
            ((bi6) t7cVar.getLayoutManager()).g1(i, (cn.q.x - cn.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < t7cVar.getChildCount(); i3++) {
            View childAt = t7cVar.getChildAt(i3);
            if ((childAt instanceof jac) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                ((jac) childAt).h(((zi2) arrayList.get(U)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        cn.e0(this.d, new sk1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((zi2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new zi2(f64.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(cxc cxcVar) {
        this.r = cxcVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        uk1 uk1Var;
        z6c z6cVar = this.b;
        if (z6cVar != null) {
            r0 = z6cVar.a();
        } else {
            r0 = d7c.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            zi2 zi2Var = (zi2) arrayList.get(i);
            if (zi2Var.c != r0) {
                zi2Var.c = r0;
                z = true;
            }
            i++;
        }
        t7c t7cVar = this.d;
        if (t7cVar != null) {
            cn.e0(t7cVar, new sk1(this, (byte) 0));
            if (z && (uk1Var = this.h) != null) {
                uk1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

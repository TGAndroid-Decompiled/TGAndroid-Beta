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
public final class wh1 extends FrameLayout implements qrb {
    public final int a;
    public final trb b;
    public final ArrayList c;
    public final nsb d;
    public final ul4 e;
    public boolean f;
    public final uh1 h;
    public boolean n;
    public ngc r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public wh1(int i, trb trbVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = trbVar;
        ul4 ul4Var = new ul4(getContext(), trbVar);
        this.e = ul4Var;
        ul4Var.setViewType(14);
        ul4Var.setVisibility(0);
        addView(ul4Var, rwe.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        nsb nsbVar = new nsb(activity, trbVar, (byte) 2);
        this.d = nsbVar;
        nsbVar.setClipToPadding(false);
        nsbVar.setPadding(hl.M(16.0f), hl.M(13.0f), hl.M(16.0f), hl.M(6.0f));
        getContext();
        e76 e76Var = new e76();
        e76Var.i1(0);
        nsbVar.setLayoutManager(e76Var);
        nsbVar.setAlpha(0.0f);
        uh1 uh1Var = new uh1(this, i, trbVar);
        this.h = uh1Var;
        nsbVar.setAdapter(uh1Var);
        addView(nsbVar, rwe.c(130.0f, -1));
        nsbVar.setOnItemClickListener(new u(this, (byte) 8));
        kf2 e = kf2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new vh1(this, i), true);
        if (!this.n) {
            hl.U3(ul4Var, true, 1.0f, true, false);
        } else {
            hl.U3(ul4Var, false, 1.0f, true, false);
        }
    }

    public final void a(String str, boolean z) {
        ArrayList arrayList;
        int S;
        this.s = str;
        int i = -1;
        int i2 = 0;
        while (true) {
            arrayList = this.c;
            boolean z2 = true;
            if (i2 >= arrayList.size()) {
                break;
            }
            xe2 xe2Var = (xe2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, xe2Var.a()) && (!TextUtils.isEmpty(str) || !xe2Var.a.a)) {
                z2 = false;
            }
            xe2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        nsb nsbVar = this.d;
        if (i >= 0 && !z && (nsbVar.getLayoutManager() instanceof e76)) {
            ((e76) nsbVar.getLayoutManager()).g1(i, (hl.q.x - hl.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < nsbVar.getChildCount(); i3++) {
            View childAt = nsbVar.getChildAt(i3);
            if ((childAt instanceof xub) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                ((xub) childAt).h(((xe2) arrayList.get(S)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        hl.e0(this.d, new sh1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((xe2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new xe2(qz3.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(ngc ngcVar) {
        this.r = ngcVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        uh1 uh1Var;
        trb trbVar = this.b;
        if (trbVar != null) {
            r0 = trbVar.a();
        } else {
            r0 = xrb.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            xe2 xe2Var = (xe2) arrayList.get(i);
            if (xe2Var.c != r0) {
                xe2Var.c = r0;
                z = true;
            }
            i++;
        }
        nsb nsbVar = this.d;
        if (nsbVar != null) {
            hl.e0(nsbVar, new sh1(this, (byte) 0));
            if (z && (uh1Var = this.h) != null) {
                uh1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

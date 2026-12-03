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
public final class wi1 extends FrameLayout implements ptb {
    public final int a;
    public final stb b;
    public final ArrayList c;
    public final mub d;
    public final mn4 e;
    public boolean f;
    public final ui1 h;
    public boolean n;
    public qic r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public wi1(int i, stb stbVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = stbVar;
        mn4 mn4Var = new mn4(getContext(), stbVar);
        this.e = mn4Var;
        mn4Var.setViewType(14);
        mn4Var.setVisibility(0);
        addView(mn4Var, sye.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        mub mubVar = new mub(activity, stbVar, (byte) 2);
        this.d = mubVar;
        mubVar.setClipToPadding(false);
        mubVar.setPadding(pl.M(16.0f), pl.M(13.0f), pl.M(16.0f), pl.M(6.0f));
        getContext();
        w86 w86Var = new w86();
        w86Var.i1(0);
        mubVar.setLayoutManager(w86Var);
        mubVar.setAlpha(0.0f);
        ui1 ui1Var = new ui1(this, i, stbVar);
        this.h = ui1Var;
        mubVar.setAdapter(ui1Var);
        addView(mubVar, sye.c(130.0f, -1));
        mubVar.setOnItemClickListener(new u(this, (byte) 8));
        rg2 e = rg2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new vi1(this, i), true);
        if (!this.n) {
            pl.V3(mn4Var, true, 1.0f, true, false);
        } else {
            pl.V3(mn4Var, false, 1.0f, true, false);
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
            eg2 eg2Var = (eg2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, eg2Var.a()) && (!TextUtils.isEmpty(str) || !eg2Var.a.a)) {
                z2 = false;
            }
            eg2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        mub mubVar = this.d;
        if (i >= 0 && !z && (mubVar.getLayoutManager() instanceof w86)) {
            ((w86) mubVar.getLayoutManager()).g1(i, (pl.q.x - pl.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < mubVar.getChildCount(); i3++) {
            View childAt = mubVar.getChildAt(i3);
            if ((childAt instanceof wwb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                ((wwb) childAt).h(((eg2) arrayList.get(S)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        pl.e0(this.d, new si1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((eg2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new eg2(i14.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(qic qicVar) {
        this.r = qicVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        ui1 ui1Var;
        stb stbVar = this.b;
        if (stbVar != null) {
            r0 = stbVar.b();
        } else {
            r0 = wtb.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            eg2 eg2Var = (eg2) arrayList.get(i);
            if (eg2Var.c != r0) {
                eg2Var.c = r0;
                z = true;
            }
            i++;
        }
        mub mubVar = this.d;
        if (mubVar != null) {
            pl.e0(mubVar, new si1(this, (byte) 0));
            if (z && (ui1Var = this.h) != null) {
                ui1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

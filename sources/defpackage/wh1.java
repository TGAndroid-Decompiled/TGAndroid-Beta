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
public final class wh1 extends FrameLayout implements hqb {
    public final int a;
    public final kqb b;
    public final ArrayList c;
    public final frb d;
    public final pl4 e;
    public boolean f;
    public final uh1 h;
    public boolean n;
    public gfc r;
    public String s;
    public TLRPC.WallPaper w;
    public final HashMap x;
    public final HashMap y;

    public wh1(int i, kqb kqbVar, Activity activity) {
        super(activity);
        this.c = new ArrayList();
        this.x = new HashMap();
        this.y = new HashMap();
        this.a = i;
        this.b = kqbVar;
        pl4 pl4Var = new pl4(getContext(), kqbVar);
        this.e = pl4Var;
        pl4Var.setViewType(14);
        pl4Var.setVisibility(0);
        addView(pl4Var, que.d(-1, 104.0f, 8388611, 16.0f, 13.0f, 16.0f, 6.0f));
        frb frbVar = new frb(activity, kqbVar, (byte) 2);
        this.d = frbVar;
        frbVar.setClipToPadding(false);
        frbVar.setPadding(gl.M(16.0f), gl.M(13.0f), gl.M(16.0f), gl.M(6.0f));
        getContext();
        a66 a66Var = new a66();
        a66Var.i1(0);
        frbVar.setLayoutManager(a66Var);
        frbVar.setAlpha(0.0f);
        uh1 uh1Var = new uh1(this, i, kqbVar);
        this.h = uh1Var;
        frbVar.setAdapter(uh1Var);
        addView(frbVar, que.c(130.0f, -1));
        frbVar.setOnItemClickListener(new u(this, (byte) 8));
        jf2 e = jf2.e(i);
        e.k(true);
        e.k(false);
        e.j(true);
        e.j(false);
        e.o(new vh1(this, i), true);
        if (!this.n) {
            gl.U3(pl4Var, true, 1.0f, true, false);
        } else {
            gl.U3(pl4Var, false, 1.0f, true, false);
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
            we2 we2Var = (we2) arrayList.get(i2);
            if (!TextUtils.equals(this.s, we2Var.a()) && (!TextUtils.isEmpty(str) || !we2Var.a.a)) {
                z2 = false;
            }
            we2Var.d = z2;
            if (z2) {
                i = i2;
            }
            i2++;
        }
        frb frbVar = this.d;
        if (i >= 0 && !z && (frbVar.getLayoutManager() instanceof a66)) {
            ((a66) frbVar.getLayoutManager()).g1(i, (gl.q.x - gl.M(83.0f)) / 2);
        }
        for (int i3 = 0; i3 < frbVar.getChildCount(); i3++) {
            View childAt = frbVar.getChildAt(i3);
            if ((childAt instanceof ptb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                ((ptb) childAt).h(((we2) arrayList.get(S)).d, true);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setGalleryWallpaper(TLRPC.WallPaper wallPaper) {
        this.w = wallPaper;
        gl.e0(this.d, new sh1(this, (byte) 1));
        if (this.w != null) {
            ArrayList arrayList = this.c;
            if ((arrayList.isEmpty() || ((we2) arrayList.get(0)).a.a) && this.f) {
                arrayList.add(0, new we2(nz3.a(this.a)));
                this.h.f();
            }
        }
    }

    public void setOnEmoticonSelected(gfc gfcVar) {
        this.r = gfcVar;
    }

    public void setWithRemovedStub(boolean z) {
        this.f = z;
    }

    @Override
    public final void updateColors() {
        ?? r0;
        uh1 uh1Var;
        kqb kqbVar = this.b;
        if (kqbVar != null) {
            r0 = kqbVar.a();
        } else {
            r0 = pqb.I.o();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.c;
            if (i >= arrayList.size()) {
                break;
            }
            we2 we2Var = (we2) arrayList.get(i);
            if (we2Var.c != r0) {
                we2Var.c = r0;
                z = true;
            }
            i++;
        }
        frb frbVar = this.d;
        if (frbVar != null) {
            gl.e0(frbVar, new sh1(this, (byte) 0));
            if (z && (uh1Var = this.h) != null) {
                uh1Var.f();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

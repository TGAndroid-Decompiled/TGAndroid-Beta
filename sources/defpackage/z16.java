package defpackage;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class z16 extends ActionBarPopupWindow$ActionBarPopupWindowLayout implements kvb {
    public final db6 U;
    public final c8 V;
    public final c8 W;
    public final c8 a0;
    public final ArrayList b0;
    public final y16 c0;
    public int d0;
    public final a71 e0;
    public w16 f0;
    public ArrayList g0;
    public final e h0;
    public final FrameLayout i0;

    public z16(e eVar, Context context) {
        super(context, null);
        ArrayList arrayList = new ArrayList();
        this.b0 = arrayList;
        this.h0 = eVar;
        this.e0 = eVar.getMessagesController().k4;
        setFitItems(true);
        c8 c = t7.c(false, false, this, 2131232069, fg6.G(1, "Days", new Object[0]), false, null);
        c8 c2 = t7.c(false, false, this, 2131232072, fg6.G(2, "Days", new Object[0]), false, null);
        this.a0 = c2;
        c8 c3 = t7.c(false, false, this, 2131232071, fg6.G(1, "Weeks", new Object[0]), false, null);
        c8 c4 = t7.c(false, false, this, 2131232070, fg6.G(1, "Months", new Object[0]), false, null);
        this.W = c4;
        c8 c5 = t7.c(false, false, this, 2131232095, fg6.M0(2131753836, null), false, null);
        c8 c6 = t7.c(false, false, this, 2131232116, fg6.M0(2131751500, null), false, null);
        this.V = c6;
        int i = svb.p7;
        c6.d(svb.x0(null, i, false), svb.x0(null, i, false));
        arrayList.add(new x16(c, 3));
        arrayList.add(new x16(c2, 6));
        arrayList.add(new x16(c3, 0));
        arrayList.add(new x16(c4, 1));
        arrayList.add(new x16(c5, 2));
        arrayList.add(new x16(c6, 4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.i0 = frameLayout;
        qwb.h(svb.H8, null, frameLayout);
        View view = new View(context);
        qwb.Z(view, context, 2131231235, svb.b7);
        frameLayout.addView(view, n0f.c(-1.0f, -1));
        frameLayout.setTag(2131296439, 1);
        a(frameLayout, n0f.o(-1, 8));
        y16 y16Var = new y16(this, context);
        this.c0 = y16Var;
        a(y16Var, n0f.o(-1, 48));
        y16Var.setOnClickListener(new hy5(this, eVar, (byte) 2));
        for (int i2 = 0; i2 < this.b0.size(); i2++) {
            ((x16) this.b0.get(i2)).a.setOnClickListener(new kb(this, ((x16) this.b0.get(i2)).b, (byte) 3));
        }
        db6 db6Var = new db6(context, null);
        this.U = db6Var;
        db6Var.setTag(2131296439, 1);
        db6Var.setPadding(ul.M(13.0f), 0, ul.M(13.0f), ul.M(8.0f));
        db6Var.setTextSize(1, 13.0f);
        qwb.X(db6Var, svb.E8, null);
        db6Var.setMovementMethod(LinkMovementMethod.getInstance());
        qwb.G(db6Var, svb.J6, null);
        db6Var.setText(fg6.M0(2131748804, null));
        a(db6Var, n0f.q(-1, -2, 0.0f, 0, 0, 8, 0, 0));
    }

    public final void g() {
        if (this.g0 != null) {
            this.c0.b.setTranslationX((3 - Math.min(3, this.g0.size())) * ul.M(12.0f));
        }
    }

    public final void h(boolean z) {
        int i;
        this.d0 = -1;
        this.i0.setVisibility(0);
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        this.V.setVisibility(i);
        this.U.setVisibility(0);
        this.c0.setVisibility(8);
    }

    public void setCallback(w16 w16Var) {
        this.f0 = w16Var;
    }

    @Override
    public final void updateColors() {
        try {
            c8 c8Var = this.V;
            if (c8Var != null) {
                int i = svb.p7;
                c8Var.d(svb.x0(null, i, false), svb.x0(null, i, false));
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

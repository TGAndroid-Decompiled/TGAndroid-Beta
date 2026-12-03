package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class yq9 extends jk9 implements otb, xrb {
    public final rtb n;
    public final ml9 r;
    public wq9 s;
    public final ArrayList w;
    public boolean x;

    public yq9(Context context, rtb rtbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = rtbVar;
        f(ol.M(16.0f), ol.M(1.0f), ol.M(16.0f), ol.M(8.0f));
        ml9 ml9Var = new ml9(context, rtbVar);
        this.r = ml9Var;
        ml9Var.setPadding(ol.M(2.0f), ol.M(1.0f), ol.M(2.0f), ol.M(1.0f));
        ml9Var.setAllowNewlines(false);
        ml9Var.setInputType(147457);
        ml9Var.setGravity(8388659);
        ml9Var.setTextSize(1, Math.max(8, lka.R0 - 2));
        ml9Var.setTypeface(ol.o1("fonts/rmedium.ttf"));
        ml9Var.setTextColorKey(wtb.Fi);
        ml9Var.setAccentHint(true);
        ml9Var.setHint(of6.M0(2131754005, null));
        ml9Var.setListener(new xt8(this, (byte) 10));
        ml9Var.setDelegate(new ik9(this, (byte) 7));
        addView(ml9Var, sye.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Fi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yrb yrbVar;
        wq9 wq9Var = this.s;
        if (wq9Var != null) {
            yrbVar = ((en9) wq9Var).a.getTextSelectionHelper();
        } else {
            yrbVar = null;
        }
        if (yrbVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            k(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                isb isbVar = (isb) arrayList.get(i);
                canvas.save();
                canvas.translate(isbVar.getX(), isbVar.getY());
                yrbVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        jl0 jl0Var;
        wq9 wq9Var = this.s;
        if (wq9Var != null && (jl0Var = this.a) != null) {
            long j = jl0Var.t;
            TL_iv.RichText f = vr9.f(this.r.getText());
            HashMap hashMap = ((en9) wq9Var).a.u3;
            if (f != null && !(f instanceof TL_iv.textEmpty)) {
                hashMap.put(Long.valueOf(j), f);
            } else {
                hashMap.remove(Long.valueOf(j));
            }
        }
    }

    public jl0 getRow() {
        return this.a;
    }

    @Override
    public final void k(ArrayList arrayList) {
        ml9 ml9Var = this.r;
        Layout layout = ml9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new vq9(layout, ml9Var.getPaddingLeft() + ml9Var.getLeft(), ml9Var.getPaddingTop() + ml9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        ml9 ml9Var = this.r;
        ml9Var.updateColors();
        int i = wtb.Fi;
        rtb rtbVar = this.n;
        ml9Var.setTextColor(wtb.v0(i, rtbVar));
        ml9Var.setHintTextColor(wtb.p1(0.5f, wtb.v0(i, rtbVar)));
    }
}

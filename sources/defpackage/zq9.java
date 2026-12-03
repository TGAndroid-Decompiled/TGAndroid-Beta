package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class zq9 extends kk9 implements ptb, yrb {
    public final stb n;
    public final nl9 r;
    public xq9 s;
    public final ArrayList w;
    public boolean x;

    public zq9(Context context, stb stbVar) {
        super(context);
        this.w = new ArrayList();
        this.n = stbVar;
        f(pl.M(16.0f), pl.M(1.0f), pl.M(16.0f), pl.M(8.0f));
        nl9 nl9Var = new nl9(context, stbVar);
        this.r = nl9Var;
        nl9Var.setPadding(pl.M(2.0f), pl.M(1.0f), pl.M(2.0f), pl.M(1.0f));
        nl9Var.setAllowNewlines(false);
        nl9Var.setInputType(147457);
        nl9Var.setGravity(8388659);
        nl9Var.setTextSize(1, Math.max(8, mka.R0 - 2));
        nl9Var.setTypeface(pl.p1("fonts/rmedium.ttf"));
        nl9Var.setTextColorKey(wtb.Fi);
        nl9Var.setAccentHint(true);
        nl9Var.setHint(qf6.M0(2131754005, null));
        nl9Var.setListener(new yt8(this, (byte) 10));
        nl9Var.setDelegate(new jk9(this, (byte) 7));
        addView(nl9Var, sye.e(-1, -2, 51));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Fi));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        zrb zrbVar;
        xq9 xq9Var = this.s;
        if (xq9Var != null) {
            zrbVar = ((en9) xq9Var).a.getTextSelectionHelper();
        } else {
            zrbVar = null;
        }
        if (zrbVar != null) {
            ArrayList arrayList = this.w;
            arrayList.clear();
            k(arrayList);
            for (int i = 0; i < arrayList.size(); i++) {
                jsb jsbVar = (jsb) arrayList.get(i);
                canvas.save();
                canvas.translate(jsbVar.getX(), jsbVar.getY());
                zrbVar.Y(canvas, this, i);
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void g() {
        kl0 kl0Var;
        xq9 xq9Var = this.s;
        if (xq9Var != null && (kl0Var = this.a) != null) {
            long j = kl0Var.t;
            TL_iv.RichText f = wr9.f(this.r.getText());
            HashMap hashMap = ((en9) xq9Var).a.u3;
            if (f != null && !(f instanceof TL_iv.textEmpty)) {
                hashMap.put(Long.valueOf(j), f);
            } else {
                hashMap.remove(Long.valueOf(j));
            }
        }
    }

    public kl0 getRow() {
        return this.a;
    }

    @Override
    public final void k(ArrayList arrayList) {
        nl9 nl9Var = this.r;
        Layout layout = nl9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new wq9(layout, nl9Var.getPaddingLeft() + nl9Var.getLeft(), nl9Var.getPaddingTop() + nl9Var.getTop(), (byte) 0));
    }

    @Override
    public final void updateColors() {
        nl9 nl9Var = this.r;
        nl9Var.updateColors();
        int i = wtb.Fi;
        stb stbVar = this.n;
        nl9Var.setTextColor(wtb.v0(i, stbVar));
        nl9Var.setHintTextColor(wtb.p1(0.5f, wtb.v0(i, stbVar)));
    }
}

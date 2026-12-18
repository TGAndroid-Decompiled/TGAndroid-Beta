package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.transition.TransitionSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
public final class w5d extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public e4d n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        v5d v5dVar = new v5d(getContext(), this.n, i);
        v5dVar.a = str2;
        int M = cm.q.x - cm.M(120.0f);
        TextView textView = v5dVar.c;
        StaticLayout c = gib.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        v5dVar.b.setImageResource(i);
        hashMap.put(str2, v5dVar);
        if (this.e) {
            this.b.add(v5dVar);
            return;
        }
        this.f = true;
        addView(v5dVar, zdf.t(-2, -2, 1, 4, 0, 0, 4));
    }

    public final CharSequence b(String str) {
        if (str == null) {
            return "";
        }
        return TextUtils.ellipsize(str, this.r, cm.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        v5d v5dVar = (v5d) this.a.remove(str);
        this.n.m.remove(v5dVar);
        if (v5dVar != null) {
            if (this.e) {
                if (!this.b.remove(v5dVar)) {
                    this.c.add(v5dVar);
                    return;
                }
                return;
            }
            this.f = true;
            removeView(v5dVar);
        }
    }

    public int getChildsHight() {
        int i;
        int childCount = getChildCount();
        if (childCount > 0) {
            i = cm.M(16.0f);
        } else {
            i = 0;
        }
        return le9.y(32.0f, childCount, i);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}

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
public final class zsc extends LinearLayout {
    public HashMap a;
    public ArrayList b;
    public ArrayList c;
    public TransitionSet d;
    public boolean e;
    public boolean f;
    public Runnable h;
    public irc n;
    public TextPaint r;

    public final void a(int i, String str, String str2) {
        HashMap hashMap = this.a;
        if (hashMap.get(str2) != null) {
            return;
        }
        ysc yscVar = new ysc(getContext(), this.n, i);
        yscVar.a = str2;
        int M = ul.q.x - ul.M(120.0f);
        TextView textView = yscVar.c;
        StaticLayout c = d8b.c(str, textView.getPaint(), M, Layout.Alignment.ALIGN_NORMAL, 0.0f, TextUtils.TruncateAt.END, M, 10, true);
        if (c != null) {
            M = 0;
            for (int i2 = 0; i2 < c.getLineCount(); i2++) {
                M = (int) Math.max(M, Math.ceil(c.getLineWidth(i2)));
            }
        }
        textView.setMaxWidth(M);
        textView.setText(str);
        yscVar.b.setImageResource(i);
        hashMap.put(str2, yscVar);
        if (this.e) {
            this.b.add(yscVar);
            return;
        }
        this.f = true;
        addView(yscVar, n0f.t(-2, -2, 1, 4, 0, 0, 4));
    }

    public final CharSequence b(String str) {
        if (str == null) {
            return "";
        }
        return TextUtils.ellipsize(str, this.r, ul.M(300.0f), TextUtils.TruncateAt.END);
    }

    public final void c(String str) {
        ysc yscVar = (ysc) this.a.remove(str);
        this.n.m.remove(yscVar);
        if (yscVar != null) {
            if (this.e) {
                if (!this.b.remove(yscVar)) {
                    this.c.add(yscVar);
                    return;
                }
                return;
            }
            this.f = true;
            removeView(yscVar);
        }
    }

    public int getChildsHight() {
        int i;
        int childCount = getChildCount();
        if (childCount > 0) {
            i = ul.M(16.0f);
        } else {
            i = 0;
        }
        return to9.y(32.0f, childCount, i);
    }

    public void setOnViewsUpdated(Runnable runnable) {
        this.h = runnable;
    }
}

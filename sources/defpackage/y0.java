package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
public final class y0 extends FrameLayout implements rle {
    public final int a;
    public final ule b;
    public int c;
    public boolean d;
    public srb e;
    public boolean f;
    public final cg0 h;
    public final TextView n;
    public float r;

    public y0(int i, ule uleVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = uleVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, euh.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        cg0 cg0Var = new cg0(context);
        this.h = cg0Var;
        ex7.i(cg0Var);
        linearLayout.addView(cg0Var, euh.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, euh.t(-2, -2, 49, 0, 2, 0, 0));
        u0i.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        cg0 cg0Var = this.h;
        cg0Var.setColorFilter(null);
        cg0Var.setImageDrawable(oz3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (t9f.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                }
                i++;
            }
        }
        i = i2;
        if (l != null) {
            cg0Var.setAnimatedEmojiDrawable(new cn(9, i2, l.longValue()));
        } else if (!TextUtils.isEmpty(str)) {
            ?? tLObject = new TLObject();
            tLObject.short_name = "RestrictedEmoji";
            zz6.e0(i).n0(tLObject, null, false, false, new x0(this, str, (byte) 0));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.xi));
        hashSet.add(Integer.valueOf(yle.c6));
    }

    public final void b(boolean z, float f) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (!z && Math.abs(f - this.r) < 0.01f) {
            return;
        }
        this.r = f;
        int i = yle.A6;
        ule uleVar = this.b;
        int u0 = yle.u0(i, uleVar);
        int i2 = yle.xi;
        int f2 = so2.f(f, u0, yle.u0(i2, uleVar));
        int f3 = so2.f(f, yle.u0(i, uleVar), yle.u0(i2, uleVar));
        if (!this.f) {
            porterDuffColorFilter = new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN);
        } else {
            porterDuffColorFilter = null;
        }
        cg0 cg0Var = this.h;
        cg0Var.setColorFilter(porterDuffColorFilter);
        cg0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        cg0Var.invalidate();
        this.n.setTextColor(f3);
    }

    @Override
    public final void updateColors() {
        int u0;
        b(true, this.r);
        boolean z = this.d;
        ule uleVar = this.b;
        if (z) {
            u0 = yle.q1(0.1f, yle.u0(yle.xi, uleVar));
        } else {
            u0 = yle.u0(yle.c6, uleVar);
        }
        int i = this.c;
        setBackground(yle.W(u0, i, i));
    }
}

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
public final class y0 extends FrameLayout implements tie {
    public final int a;
    public final wie b;
    public int c;
    public boolean d;
    public lpb e;
    public boolean f;
    public final cg0 h;
    public final TextView n;
    public float r;

    public y0(int i, wie wieVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = wieVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        cg0 cg0Var = new cg0(context);
        this.h = cg0Var;
        yv7.i(cg0Var);
        linearLayout.addView(cg0Var, nqh.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, nqh.t(-2, -2, 49, 0, 2, 0, 0));
        cxh.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        cg0 cg0Var = this.h;
        cg0Var.setColorFilter(null);
        cg0Var.setImageDrawable(nz3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (b6f.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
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
            sy6.e0(i).n0(tLObject, null, false, false, new x0(this, str, (byte) 0));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.xi));
        hashSet.add(Integer.valueOf(aje.c6));
    }

    public final void b(boolean z, float f) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (!z && Math.abs(f - this.r) < 0.01f) {
            return;
        }
        this.r = f;
        int i = aje.A6;
        wie wieVar = this.b;
        int u0 = aje.u0(i, wieVar);
        int i2 = aje.xi;
        int f2 = ro2.f(f, u0, aje.u0(i2, wieVar));
        int f3 = ro2.f(f, aje.u0(i, wieVar), aje.u0(i2, wieVar));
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
        wie wieVar = this.b;
        if (z) {
            u0 = aje.q1(0.1f, aje.u0(aje.xi, wieVar));
        } else {
            u0 = aje.u0(aje.c6, wieVar);
        }
        int i = this.c;
        setBackground(aje.W(u0, i, i));
    }
}

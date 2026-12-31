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
public final class y0 extends FrameLayout implements tue {
    public final int a;
    public final wue b;
    public int c;
    public boolean d;
    public ikb e;
    public boolean f;
    public final wf0 h;
    public final TextView n;
    public float r;

    public y0(int i, wue wueVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = wueVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        wf0 wf0Var = new wf0(context);
        this.h = wf0Var;
        ws7.i(wf0Var);
        linearLayout.addView(wf0Var, g2i.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, g2i.t(-2, -2, 49, 0, 2, 0, 0));
        u8i.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        wf0 wf0Var = this.h;
        wf0Var.setColorFilter(null);
        wf0Var.setImageDrawable(wx3.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (zhf.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                }
                i++;
            }
        }
        i = i2;
        if (l != null) {
            wf0Var.setAnimatedEmojiDrawable(new en(9, i2, l.longValue()));
        } else if (!TextUtils.isEmpty(str)) {
            ?? tLObject = new TLObject();
            tLObject.short_name = "RestrictedEmoji";
            cw6.e0(i).n0(tLObject, null, false, false, new x0(this, str, (byte) 0));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.xi));
        hashSet.add(Integer.valueOf(ave.c6));
    }

    public final void b(boolean z, float f) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (!z && Math.abs(f - this.r) < 0.01f) {
            return;
        }
        this.r = f;
        int i = ave.A6;
        wue wueVar = this.b;
        int u0 = ave.u0(i, wueVar);
        int i2 = ave.xi;
        int f2 = en2.f(f, u0, ave.u0(i2, wueVar));
        int f3 = en2.f(f, ave.u0(i, wueVar), ave.u0(i2, wueVar));
        if (!this.f) {
            porterDuffColorFilter = new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN);
        } else {
            porterDuffColorFilter = null;
        }
        wf0 wf0Var = this.h;
        wf0Var.setColorFilter(porterDuffColorFilter);
        wf0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        wf0Var.invalidate();
        this.n.setTextColor(f3);
    }

    @Override
    public final void updateColors() {
        int u0;
        b(true, this.r);
        boolean z = this.d;
        wue wueVar = this.b;
        if (z) {
            u0 = ave.q1(0.1f, ave.u0(ave.xi, wueVar));
        } else {
            u0 = ave.u0(ave.c6, wueVar);
        }
        int i = this.c;
        setBackground(ave.W(u0, i, i));
    }
}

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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
public final class y0 extends FrameLayout implements w6c {
    public final int a;
    public final z6c b;
    public int c;
    public boolean d;
    public TL_aicompose.AiComposeTone e;
    public boolean f;
    public final yg0 h;
    public final TextView n;
    public float r;

    public y0(int i, z6c z6cVar, Context context) {
        super(context);
        this.d = true;
        this.a = i;
        this.b = z6cVar;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(1);
        addView(linearLayout, eff.d(-2, -2.0f, 17, 0.0f, 2.0f, 0.0f, 2.0f));
        yg0 yg0Var = new yg0(context);
        this.h = yg0Var;
        v28.i(yg0Var);
        linearLayout.addView(yg0Var, eff.t(24, 24, 49, 0, 4, 0, 0));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 12.0f);
        textView.setGravity(17);
        textView.setSingleLine();
        linearLayout.addView(textView, eff.t(-2, -2, 49, 0, 2, 0, 0));
        slf.b(this, 0.05f, 1.5f);
        b(true, 0.0f);
    }

    public final void a(String str, CharSequence charSequence, Long l) {
        int i;
        this.f = true;
        yg0 yg0Var = this.h;
        yg0Var.setColorFilter(null);
        yg0Var.setImageDrawable(s24.g(str));
        this.n.setText(charSequence);
        int i2 = this.a;
        if (ConnectionsManager.getInstance(i2).isTestBackend()) {
            i = 0;
            while (i < 4) {
                if (yuc.h(i).o() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    break;
                }
                i++;
            }
        }
        i = i2;
        if (l != null) {
            yg0Var.setAnimatedEmojiDrawable(new rn(9, i2, l.longValue()));
        } else if (!TextUtils.isEmpty(str)) {
            TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
            tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
            i57.e0(i).n0(tL_inputStickerSetShortName, null, false, false, new x0(this, str, (byte) 0));
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.xi));
        hashSet.add(Integer.valueOf(d7c.c6));
    }

    public final void b(boolean z, float f) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (!z && Math.abs(f - this.r) < 0.01f) {
            return;
        }
        this.r = f;
        int i = d7c.A6;
        z6c z6cVar = this.b;
        int u0 = d7c.u0(i, z6cVar);
        int i2 = d7c.xi;
        int f2 = mr2.f(f, u0, d7c.u0(i2, z6cVar));
        int f3 = mr2.f(f, d7c.u0(i, z6cVar), d7c.u0(i2, z6cVar));
        if (!this.f) {
            porterDuffColorFilter = new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN);
        } else {
            porterDuffColorFilter = null;
        }
        yg0 yg0Var = this.h;
        yg0Var.setColorFilter(porterDuffColorFilter);
        yg0Var.setEmojiColorFilter(new PorterDuffColorFilter(f2, PorterDuff.Mode.SRC_IN));
        yg0Var.invalidate();
        this.n.setTextColor(f3);
    }

    @Override
    public final void updateColors() {
        int u0;
        b(true, this.r);
        boolean z = this.d;
        z6c z6cVar = this.b;
        if (z) {
            u0 = d7c.q1(0.1f, d7c.u0(d7c.xi, z6cVar));
        } else {
            u0 = d7c.u0(d7c.c6, z6cVar);
        }
        int i = this.c;
        setBackground(d7c.W(u0, i, i));
    }
}
